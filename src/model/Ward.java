package model;

import java.util.Map;
/**
 * Ward with rooms for patients.
 * 
 *
 */
public interface Ward {

    /**
     * occupiedRooms getter.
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
     * fullRooms getter.
     * @return int fullRooms
     */
    int getFullRooms();

    /**
     * assigns a ward to a patient.
     * @param p Patient
     */
    void assignPatient(Patient p);

}