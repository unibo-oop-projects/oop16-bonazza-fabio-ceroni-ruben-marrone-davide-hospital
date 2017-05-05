package controller;

import java.util.List;
import model.*;

public final class ControllerImpl implements Controller {
  
  Hospital model = new Hospital();

  @Override
  public void createPatient(String name, String surname, String codFis,
      String sex, String disease, int age, int priority) {

    Patient patient = new Patient.Builder()
        .name(name)
        .surname(surname)
        .codfis(codFis)
        .sex(sex)
        .disease(disease)
        .age(age)
        .priority(priority)
        .build();
    
    model.addPatient(patient);
    
  }

  @Override
  public void dismissPatient(Patient patient) {
    
    model.removePatient(patient);
    
  }

  @Override
  public void createDoctor(String name, String surname, String codFis,
      int age, String sex, String specialization) {
    
    Doctor doctor = new Doctor.Builder()
        .name(name)
        .surname(surname)
        .codfis(codFis)
        .sex(sex)
        .specializ(specialization)
        .age(age)
        .build();

    model.addDoctor(doctor);
    
  }

  @Override
  public void fireDoctor(Doctor doctor) {

    model.removeDoctor(doctor);
    
  }

  @Override
  public void assignPatient(Patient patient, Doctor doctor, Ward ward) {

    model.treatPatient(patient, doctor , ward);
    
  }

  @Override
  public List<Patient> getPatients() {
    
    return model.getAllPatients();
    
  }

  @Override
  public List<Doctor> getDoctors() {
    
    return model.getAllDoctors();
  }

  @Override
  public void startOperation(Patient patient, OperatingRoom room) {

    model.startSurgery(patient, room);
    
  }

  @Override
  public void endOperation(OperatingRoom room) {

    model.endtSurgery(room);
    
  }

  @Override
  public List<OperatingRoom> getOperatingRooms() {
    
    return model.getAllOperatingRoom();
    
  }

  @Override
  public void updateLog(Patient patient, String log) {

    model.updatePatientLog(patient, log);
    
  }

}
