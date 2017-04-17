package model;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * 
 * Ward the Patient is assigned to.
 *
 */
public final class WardImpl {
    private final String name;
    private final int numRooms;
    private final Map<Integer, Patient> occupiedRooms;

    private WardImpl(final String name, final int numRooms, final Map<Integer, Patient> occupiedRooms) {
        super();
        this.name = name;
        this.numRooms = numRooms;
        this.occupiedRooms = occupiedRooms;
    }
    /**
     * occupiedRooms getter.
     * @return Map<Integer, Patient> occupiedRooms
     */
    public Map<Integer, Patient> getOccupiedRooms() {
        return occupiedRooms;
    }
    /**
     * Name getter.
     * @return String name
     */
    public String getName() {
        return name;
    }
    /**
     * numRooms getter.
     * @return int numRooms
     */
    public int getNumRooms() {
        return numRooms;
    }
    /**
     * Builder class.
     *
     */
    public static class Builder {
        private String name;
        private int numRooms;
        private Map<Integer, Optional<Patient>> occupiedRooms = new  HashMap<>(); ///Boo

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
        public Ward build() throws IllegalArgumentException {
            if (Enums.WardTypes.isValidWard(this.name) || this.numRooms < 0) {
                throw new IllegalArgumentException("Invalid Input");
            }
            return new WardImpl(this.name, this.numRooms, /*aggiunegere*/ null);
        }
       /* public Builder occupiedRooms(final Patient p){
            this.occupiedRooms.put(arg0, p);
            return this;
        }*/
    }


}
