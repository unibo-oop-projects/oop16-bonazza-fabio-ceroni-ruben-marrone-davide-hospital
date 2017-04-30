package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
/**
 * Hospital Implementation.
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
    //metttere le varie eccezioni, i metodi in se vanno tutti
    @Override
    public void addPatient(final Patient p) throws IllegalStateException {
        waitingRoom.forEach(pt -> {
            if (pt.equals(p)) {
                throw new IllegalStateException("Patient already exists");
            }
        });
        waitingRoom.add(p);
    }

    @Override
    public void removePatient(final Patient p) { // GESTIRE ECCEZIONE COME?? CAMBIARE IL WARD??
        doctors.forEach(d -> d.dismissPatient(p));
        wards.forEach(w -> {
            if (w.getPatients().contains(p)) {
                w.removePatient(p);
            }
        });
    }

    @Override
    public void addDoctor(final Doctor d) {
        doctors.forEach(dc -> {
            if (dc.equals(d)) {
                throw new IllegalStateException("Doctor already exists");
            }
        });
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
        if (!wards.contains(w)) {
            throw new IllegalArgumentException("Illegal Ward"); //boh
        }
        p.setDoctor(d);

        wards.forEach(wd -> {
            if (wd.equals(w)) {
                wd.enterPatient(p);
            }
        });
        doctors.forEach(dc -> {
            if (dc.equals(d)) {
                dc.assignPatient(p);
            }

        });
    }

    @Override
    public List<Patient> getAllPatients() { //eccezione se vuota?
        List<Patient> l = new ArrayList<>();
        wards.forEach(wd -> l.addAll(wd.getPatients()));
        return l;
    }

    @Override
    public List<Doctor> getAllDoctors() { //eccezione se vuota?
        return doctors;
    }

    @Override
    public List<Ward> getAllWards() { //eccezione se vuota?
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
        wards.forEach(w -> {
            if (!w.getPatients().contains(p)) {
                throw new IllegalArgumentException("Patient does not exist");
            } 
        });
        wards.stream() //prima cerco il paziente
             .filter(wd -> wd.getOccupiedRooms().containsValue(p))
             .findAny().get().getOccupiedRooms().values()
             .forEach(pt -> {
                 if (pt.equals(p)) {
                     pt.updateLog(log);
                 }
             });
    }

    @Override
    public void addWard(final Ward w) throws IllegalStateException {
        if (wards.contains(w)) {
            throw new IllegalStateException("Ward already exists");
        }
        wards.add(w);
    }

    @Override
    public List<Patient> getWaitingPatients() {
        // aggiungere controllo se vuota?
        return waitingRoom;
    }


}
