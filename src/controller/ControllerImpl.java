package controller;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;
import model.*;

/**
 *  Controller implementation.
 */
public final class ControllerImpl implements Controller {
  
  Hospital hosp = new Hospital();

  @Override
  public void createPatient(final String name,final String surname,final String codFis,
      final String sex,final String disease,final int age,final String priority) {
    final Patient patient = new PatientImpl.Builder()
        .name(name)
        .surname(surname)
        .codfis(codFis)
        .sex(sex)
        .disease(disease)
        .age(age)
        .priority(priority)
        .build();
    
    hosp.addPatient(patient);
  }

  @Override
  public void dismissPatient(final Patient patient) {    
    hosp.removePatient(patient);
  }

  @Override
  public void createDoctor(final String name,final String surname,final String codFis,
      final int age,final String sex,final String specialization) {    
    final Doctor doctor = new DoctorImpl.Builder()
        .name(name)
        .surname(surname)
        .codfis(codFis)
        .sex(sex)
        .specializ(specialization)
        .age(age)
        .build();

    hosp.addDoctor(doctor);    
  }

  @Override
  public void fireDoctor(final Doctor doctor) {
    hosp.removeDoctor(doctor);    
  }

  @Override
  public void createWard(final String name, final int numRooms) {
    final Ward ward = new WardImpl(name, numRooms);
    hosp.addWard(ward);
  }

  @Override
  public void createOperatingRoom(final String name) {
    final OperatingRoom room = new OperatingRoomImpl(name);
    hosp.addOperatingRoom(room);
  }
  
  @Override
  public void deleteOperatingRoom(final OperatingRoom room) {
    hosp.removeOperatingRoom(room);
  }
  
  @Override
  public void assignPatient(final Patient patient,final Doctor doctor,final Ward ward) {
    hosp.treatPatient(patient, doctor , ward);    
  }

  @Override
  public List<Patient> getPatients() {    
    return hosp.getAllPatients();    
  }

  @Override
  public List<Doctor> getDoctors() {    
    return hosp.getAllDoctors();
  }

  @Override
  public void startOperation(final Patient patient,final OperatingRoom room) {
    hosp.startSurgery(patient, room);    
  }

  @Override
  public void endOperation(final OperatingRoom room) {
    hosp.endSurgery(room);    
  }

  @Override
  public List<OperatingRoom> getOperatingRooms() {    
    return hosp.getAllOperatingRooms();    
  }

  @Override
  public void updateLog(final Patient patient,final String log) {
    hosp.updatePatientLog(patient, log);    
  }

  @Override
  public void save(final String file) throws FileNotFoundException, IOException {
    final ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(file));
    hosp.serializeModel(output);
  }

  @Override
  public void load(final String file) 
      throws FileNotFoundException, IOException, ClassNotFoundException {
    final ObjectInputStream input = new ObjectInputStream(new FileInputStream(file));
    hosp = hosp.deserializeModel(input);
  }

@Override
public List<Patient> getWaitingPatients() {
    // TODO Auto-generated method stub
    return null;
}

}
