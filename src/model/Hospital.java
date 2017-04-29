package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
/**
 * Hospital Implementation.
 * 
 *
 */
public class Hospital implements Model, Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -7863786660617651848L;
    private List<Patient> waitingRoom = new ArrayList<>();
    private List<Doctor> doctors = new ArrayList<>();
    private List<Ward> wards = new ArrayList<>();
    //aggiungere le operatingroom

    @Override
    public void addPatient(final Patient p) throws IllegalStateException {
        waitingRoom.forEach(pt -> {
            if (pt.getCodfis().equals(p.getCodfis())) {
                throw new IllegalStateException("Patient already exists");
            }
        });
        waitingRoom.add(p);
    }

    @Override
    public void removePatient(final Patient p) { // GESTIRE ECCEZIONE COME?? CAMBIARE IL WARD??
        doctors.forEach(d -> d.dismissPatient(p));
        wards.forEach(w -> w.removePatient(p));
    }

    @Override
    public void addDoctor(final Doctor d) {
        doctors.add(d);
    }

    @Override
    public void removeDoctor(final Doctor d) throws IllegalArgumentException {
        if (!doctors.contains(d)) {
            throw new IllegalArgumentException("Doctor does not exist");
        }
        doctors.remove(d); //DEVO LEVARE I DOTTORI DAI PAZIENTI? si/ no??

    }

    @Override
    public void treatPatient(final Patient p, final Doctor d, final Ward w) {
        p.setDoctor(d);

        wards.stream()
             .filter(wd -> wd.equals(w))
             .forEach(wd -> wd.enterPatient(p)); //FORSE IL FOREACH SI PUò LEVARE E SOSTITUIRE CON UNA ROBA PIù BELLA
        doctors.stream()
               .filter(dc -> dc.equals(d))
               .forEach(dc -> dc.assignPatient(p));
    }

    @Override
    public List<Patient> getAllPatients() {
        List<Patient> l = new ArrayList<>();
        wards.forEach(wd -> l.addAll(wd.getPatients()));
        return l;
    }

    @Override
    public List<Doctor> getAllDoctors() {
        return doctors;
    }

    @Override
    public List<Ward> getAllWards() {
        return wards;
    }

    @Override
    public void startSurgery(final Patient p, OperatingRoom r) {
        // TODO Auto-generated method stub
        
    }
    
    @Override
    public void endSurgery(OperatingRoom r) {
        // TODO Auto-generated method stub
        
    }


    @Override
    public List<OperatingRoom> getAllOperatingRooms() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void updatePatientLog(final Patient p, final String log) {
        wards.stream() //prima cerco il paziente
             .filter(wd -> wd.getOccupiedRooms()
             .values().contains(p))
             .findAny().get().getOccupiedRooms()
                     .values().forEach(pt -> pt.updateLog(log));
    }


}
