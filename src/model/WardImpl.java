package model;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.stream.Collectors;


/**
 * 
 * Ward the Patient is assigned to.
 *
 */
public final class WardImpl implements Ward {
    private final String name;
    private final int numRooms;
    //private int fullRooms;
    private final Map<Integer, Optional<Patient>> rooms;

    private WardImpl(final String name, final int numRooms, final Map<Integer, Optional<Patient>> rooms) {
        super();
        this.name = name;
        this.numRooms = numRooms;
        this.rooms = rooms;
    }
    /* (non-Javadoc)
     * @see model.Ward#getOccupiedRooms()
     */
    @Override
    public Map<Integer, Patient> getOccupiedRooms() {
        return rooms.entrySet().stream()
                .filter(map -> map.getValue().isPresent())
                .collect(Collectors.toMap(map -> map.getKey(), map -> map.getValue().get()));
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
    public void assignPatient(final Patient p) throws IllegalStateException {
        if (rooms.size() == numRooms) {
            throw new IllegalStateException("Ward is full");
        }
        for (Entry<Integer, Optional<Patient>> elem : rooms.entrySet()) {
            if (!elem.getValue().isPresent()) { //se è libera inserisco
                elem.setValue(Optional.of(p));
            }
        }
    }
    @Override
    public void removePatient(final Patient p) throws IllegalArgumentException {
        if (!rooms.containsValue(p)) {
            throw new IllegalStateException("Patient isn't present");
        }
        for (Entry<Integer, Optional<Patient>> elem : rooms.entrySet()) {
            if (elem.getValue().get().equals(p)) {
                elem.setValue(Optional.empty());
            }
        }
    }

    /**
     * Builder class.
     *
     */
    public static class Builder {
        private String name;
        private int numRooms;
       //private int fullRooms = 0; //vuoto di default
        private Map<Integer, Optional<Patient>> rooms = new  HashMap<>(); ///Boo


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
            for (int i = 0; i <= numRooms; i++) {
                rooms.put(i, Optional.empty());
            }
            //qua riempio la mappa
            return new WardImpl(this.name, this.numRooms, this.rooms);
        }
    }
}
