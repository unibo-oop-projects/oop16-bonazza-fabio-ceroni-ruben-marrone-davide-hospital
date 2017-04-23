package model;

/**
 * Interface for Patient.
 */
public interface OperatingRoom {

  /**
   * Adds a patient to the operating room.
   * 
   * @param patient Patient to add.
   */
  void addPatient(Patient patient) throws IllegalStateException;
  
  /**
   * Removes the Patient from the operating room.
   * 
   * @param patient Patient to remove
   */
  void removePatient(Patient patient) throws IllegalStateException;
  
  /**
   * returns the patient in the operating room.
   */
  Patient getPatient();
  
  /**
   * returns the doctor in the operating room.
   */
  Doctor getDoctor();
  
}
