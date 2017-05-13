package model;

import java.util.List;

/**
 *
 */
public interface Model {
    /**
     * Adds a new patient to the queue.
     * 
     * @param p Patient to add.
     */
    void addPatient(Patient p);
    /**
     * Removes a Patient from the hospital.
     * 
     * @param p Patient to remove
     */
    void removePatient(Patient p);
    /**
     * Adds a new Doctor to the hospital.
     * 
     * @param d Doctor to add.
     */
    void addDoctor(Doctor d);
    /**
     * Removes a Doctor from the hospital.
     * @throws IllegalArgumentException e
     * @param d Doctor to remove
     * 
     */
    void removeDoctor(Doctor d) throws IllegalArgumentException;
    /**
     * Adds a new OperatingRoom to the hospital.
     * 
     * @param room OperatingRoom to add.
     * @throws IllegalStateException e
     */
    void addOperatingRoom(OperatingRoom room) throws IllegalStateException;
    /**
     * Remove an OperatingRoom from the hospital.
     * 
     * @param room OperatingRoom to remove.
     * @throws IllegalStateException e
     */
    void removeOperatingRoom(OperatingRoom room) throws IllegalStateException;
    /**
     * assigns a room and a doctor to a patient.
     * @param p patient
     * @param d doctor
     * @param w ward
     */
    void treatPatient(Patient p, Doctor d, Ward w);
    /**
     * returns a list of all patients in the hospital.
     * @return list of patients
     */
    List<PatientImpl> getAllPatients();
    /**
     * returns a list of all Doctors in the hospital.
     * @return list of doctors
     */
    List<Doctor> getAllDoctors();
    /**
     * returns a list of all wards in the hospital.
     * @return list of wards
     */
    List<Ward> getAllWards();
    /**
     * assigns an operatingroom to a patient.
     * @param p patient
     * @param r operatingroom
     * @throws IllegalStateException e
     */
    void startSurgery(Patient p, OperatingRoom r) throws IllegalStateException;
    /**
     * removes a patient from and operatingroom.
     * @param r operatingroom
     * @throws IllegalStateException e
     */
    void endSurgery(OperatingRoom r) throws IllegalStateException;
    /** 
     * returns a list of all operating rooms and their status.
     * @return list of operatingrooms
     */
    List<OperatingRoom> getAllOperatingRooms();
    /**
     * updates a patient's log.
     * @param p patient
     * @param log log
     */
    void updatePatientLog(Patient p, String log);
}