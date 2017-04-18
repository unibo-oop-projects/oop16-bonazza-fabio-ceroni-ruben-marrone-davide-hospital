package model;

import java.util.Map;
/**
 * Ward with rooms for patients.
 * 
 *
 */
public interface Ward {

    /**
     * occupiedRooms getter, filters out the rooms where the value (a patient) is empty.
     * @return Map<Integer, Patient> occupiedRooms
     */
    Map<Integer, Patient> getOccupiedRooms();

    /**
     * Name getter.
     * @return String name
     */
    String getName();

    /**
     * numRooms getter.
     * @return int numRooms
     */
    int getNumRooms();


    /**
     * assigns a ward to a patient.
     * @throws IllegalStateException e
     * @param p Patient
     */
    void assignPatient(Patient p) throws IllegalStateException;

    /**
     * removes a patient from its ward and from the hospital.
     * 
     * @param p Patient
     * @throws IllegalArgumentException 
     */

    void removePatient(Patient p) throws IllegalArgumentException;

}