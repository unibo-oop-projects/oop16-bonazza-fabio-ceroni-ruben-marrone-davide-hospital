package model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;


/**
 * 
 * Ward the Patient is assigned to.
 *
 */
public final class WardImpl implements Ward {
    private final String name;
    private final int numRooms;
    private final Map<Integer, Patient> rooms;

    private WardImpl(final String name, final int numRooms, final Map<Integer, Patient> rooms) {//LEVARE BUILDER
        super();
        this.name = name;
        this.numRooms = numRooms;
        this.rooms = rooms;
    }
    /**
     * Builder class.
     *
     */
    public static class Builder {
        private String name;
        private int numRooms;
        private Map<Integer, Patient> rooms = new  HashMap<>();
        /**
         * Adds the name.
         * @param n 
         * @return this
         */
        public Builder name(final String n) {
            this.name = n;
            return this;
        }
        /**
         * Sets number of rooms.
         * @param r 
         * @return this
         */
        public Builder numRooms(final int r) {
            this.numRooms = r;
            return this;
        }
        /**
         * builds the ward, fills the map of rooms with empties as there are currently no patients.
         * @return Wardimpl
         * @throws IllegalArgumentException e
         */
        public Ward build() throws IllegalArgumentException {
            if (Enums.WardTypes.isValidWard(this.name) || this.numRooms < 0) {
                throw new IllegalArgumentException("Invalid Input");
            }
            for (int i = 0; i <= numRooms; i++) { //qua riempio la mappa
                rooms.put(i, null);
            }
            return new WardImpl(this.name, this.numRooms, this.rooms);
        }
    }
    /* (non-Javadoc)
     * @see model.Ward#getOccupiedRooms()
     */
    @Override
    public Map<Integer, Patient> getOccupiedRooms() {
        return rooms.entrySet().stream()
                .filter(map -> map.getValue() != null)
                .collect(Collectors.toMap(map -> map.getKey(), map -> map.getValue()));
    }
    /* (non-Javadoc)
     * @see model.Ward#getName()
     */
    @Override
    public String getName() {
        return this.name;
    }
    /* (non-Javadoc)
     * @see model.Ward#getNumRooms()
     */
    @Override
    public int getNumRooms() {
        return this.numRooms;
    }

    @Override
    public void enterPatient(final Patient p) throws IllegalStateException {
        if (rooms.size() == numRooms) {
            throw new IllegalStateException("Ward is full");
        }
        for (Entry<Integer, Patient> elem : rooms.entrySet()) {
            if (elem.getValue() == null) { //se è libera inserisco
                elem.setValue(p);
            }
        }
    }
    @Override
    public void removePatient(final Patient p) throws IllegalArgumentException {
        if (!rooms.containsValue(p)) {
            throw new IllegalStateException("Patient isn't present");
        }
        for (Entry<Integer, Patient> elem : rooms.entrySet()) {
            if (elem.getValue().equals(p)) {
                elem.setValue(null);
            }
        }
    }
    @Override
    public List<Patient> getPatients() {
        return this.getOccupiedRooms().values().stream()
                .collect(Collectors.toList());
    }

}
