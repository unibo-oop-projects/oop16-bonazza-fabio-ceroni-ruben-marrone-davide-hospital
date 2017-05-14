package controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import model.*;

/**
 * Controller interface.
 * 
 * @author Davide Marrone
 *
 */

public interface Controller {

  /**
   * creates a Patient using the input info and
   * uses the Model method to add him to the queue.
   *
   * @param name
   *          name of the Patient
   * @param surname
   *          surname of the Patient
   * @param codFis
   *          fiscal code of the Patient
   * @param age
   *          age of the Patient
   * @param sex
   *          sex of the Patient
   * @param disease
   *          disease of the Patient
   * @param priority
   *          priority of the Patient
   */
  void createPatient(String name, String surname, String codFis,
      String sex, String disease, int age, String priority);

  /**
   * uses the Model method to dismiss a Patient.
   * 
   * @param patient
   *          the Patient to dismiss
   */
  void dismissPatient(Patient patient);

  /**
   * creates a Doctor using the input info and
   * uses the Model method to add him to the queue.
   * 
   * @param name
   *          name of the Doctor
   * @param surname
   *          surname of the Doctor
   * @param codFis
   *          fiscal code of the Doctor
   * @param age
   *          age of the Doctor
   * @param sex
   *          sex of the Doctor
   * @param specialization
   *          specialization of the Doctor
   */
  void createDoctor(String name, String surname, String codFis, int age, 
      String sex, String specialization);

  /**
   * uses the Model method to fire a Patient.
   * 
   * @param doctor
   *          the Doctor to fire
   */
  void fireDoctor(Doctor doctor);
  
  /**
   * creates a Ward using the input info and
   * uses the Model method to add it to the hospital.
   * 
   * @param name
   *          name of the Ward
   * @param numRooms
   *          number of rooms in the Ward
   */
  void createWard(String name, int numRooms);
  
  /**
   * creates a OperatingRoom using the input info and
   * uses the Model method to add it to the hospital.
   * 
   * @param name
   *          name of the OperatingRoom
   */
  void createOperatingRoom(String name);
  
  /**
   * uses the Model method to cancel an OperatingRoom.
   * 
   * @param room
   *          the OperatingRoom to cancel
   */
  void deleteOperatingRoom(OperatingRoom room);

  /**
   * uses the Model method to assign a Patient to a Doctor.
   * 
   * @param patient
   *    the Patient to assign
   * @param doctor
   *    the Doctor to whom the Patient is assigned
   * @param ward
   *    the Ward in which the Patient will be placed
   */
  void assignPatient(Patient patient, Doctor doctor, Ward ward);

  /**
   * uses the Model method to return the List of Patients in the Wards.
   */
  List<Patient> getPatients();
  
  /**
   * uses the Model method to return the List of Patients in the waiting room.
   */
  List<Patient> getWaitingPatients();

  /**
   * uses the Model method to return the List of all Doctors.
   */
  List<Doctor> getDoctors();

  /**
   * uses the Model method to start a surgery operation.
   * 
   * @param patient
   *    the Patient to operate
   * @param room
   *    the room in which the Patient will be operated
   */
  void startOperation(Patient patient, OperatingRoom room);
  
  /**
   * uses the Model method to end a surgery operation.
   * 
   * @param room
   *    the room in which the operation will be ended
   */
  void endOperation(OperatingRoom room);

  /**
   * uses the Model method to return the List of all Operating Rooms.
   */
  List<OperatingRoom> getOperatingRooms();
  
  /**
   * uses the Model method to update a Patient's log.
   * 
   * @param patient
   *    the Patient whose log will be updated
   * @param log
   *    the message to add to the log
   */
  void updateLog(Patient patient, String log);
  
  /**
   * Save the current hospital.
   * 
   * @param file
   *    the file on which to save the hospital
   * @throws IOException 
   * @throws FileNotFoundException 
   */
  void save(String file) throws FileNotFoundException, IOException;
  
  /**
   * load a hospital.
   * 
   * @param file
   *    the file from which to load the hospital
   * @throws IOException 
   * @throws FileNotFoundException 
   * @throws ClassNotFoundException 
   */
  void load(String file) throws FileNotFoundException, IOException, ClassNotFoundException;

}