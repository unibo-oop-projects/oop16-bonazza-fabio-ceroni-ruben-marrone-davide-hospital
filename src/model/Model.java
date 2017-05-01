package model;

import java.util.List;

/**
 *
 */
public interface Model {
    /**
     * Adds a new patient to the queue.
     * 
     * @throws IllegalStateException e
     * @param p Patient to add.
     */
    void addPatient(Patient p) throws IllegalStateException;
    /**
     * Removes a Patient from the hospital.
     * @param p Patient to remove
     */
    void removePatient(Patient p);
    /**
     * Adds a new Doctor to the hospital.
     * @throws IllegalStateException e
     * @param d Doctor to add.
     */
    void addDoctor(Doctor d) throws IllegalStateException;
    /**
     * Removes a Doctor from the hospital.
     * @throws IllegalArgumentException e
     * @param d Doctor to remove
     * 
     */
    void removeDoctor(Doctor d) throws IllegalArgumentException;
    /**
     * adds a ward to the list.
     * @throws IllegalStateException e
     * @param w Ward
     */
    void addWard(Ward w) throws IllegalStateException;
    /**
     * assigns a room and a doctor to a patient.
     * @throws IllegalArgumentException
     * @param p patient
     * @param d doctor
     * @param w ward
     */
    void treatPatient(Patient p, Doctor d, Ward w) throws IllegalArgumentException;
    /**
     * returns a list of all patients in the hospital.
     * @throws IllegalStateException e
     * @return list of patients
     */
    List<Patient> getAllPatients() throws IllegalStateException;
    /**
     * returns a list of all Doctors in the hospital.
     * @throws IllegalStateException e
     * @return list of doctors
     */
    List<Doctor> getAllDoctors() throws IllegalStateException;
    /**
     * returns a list of all wards in the hospital.
     * @throws IllegalStateException e
     * @return list of wards
     */
    List<Ward> getAllWards() throws IllegalStateException;
    /**
     * assigns an operatingroom to a patient.
     * @param p patient
     * @param r operatingroom
     */
    void startSurgery(Patient p, OperatingRoom r);
    /**
     * removes a patient from and operatingroom.
     * @param r operatingroom
     */
    void endSurgery(OperatingRoom r);
    /** 
     * returns a list of all operating rooms and their status.
     * @return list of operatingrooms
     */
    List<OperatingRoom> getAllOperatingRooms();
    /**
     * updates a patient's log.
     * @throws IllegalArgumentException e
     * @param p patient
     * @param log log
     */
    void updatePatientLog(Patient p, String log) throws IllegalArgumentException;
    /**
     * waitingroom getter.
     * @throws IllegalStateException e
     * @return list of patients in waitingroom
     */
    List<Patient> getWaitingPatients() throws IllegalStateException;
}