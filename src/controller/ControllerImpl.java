package controller;

import java.util.List;

import model.Patient;

public class ControllerImpl implements Controller {

  @Override
  public void createPatient(String name, String surname, String codFis, int age, String sex, String disease,
      int priority) {
    // TODO Auto-generated method stub
    
  }

  @Override
  public void dismissPatient(Patient patient) {
    // TODO Auto-generated method stub
    
  }

  @Override
  public void createDoctor(String name, String surname, String codFis, int age, String sex, String specialization) {
    // TODO Auto-generated method stub
    
  }

  @Override
  public void fireDoctor(Doctor doctor) {
    // TODO Auto-generated method stub
    
  }

  @Override
  public void assignPatient(Patient patient, Doctor doctor, Ward ward) {
    // TODO Auto-generated method stub
    
  }

  @Override
  public List<Patient> getPatients() {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public List<Doctors> getDoctors() {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public void startOperation(Patient patient, OperatingRoom room) {
    // TODO Auto-generated method stub
    
  }

  @Override
  public void endOperation(OperatingRoom room) {
    // TODO Auto-generated method stub
    
  }

  @Override
  public List<OperatingRoom> getOperatingRooms() {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public void updateLog(Patient patient, String log) {
    // TODO Auto-generated method stub
    
  }

}
