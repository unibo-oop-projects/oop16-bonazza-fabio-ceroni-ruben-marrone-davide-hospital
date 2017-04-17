package model;

import java.util.HashMap;
import java.util.Map;


/**
 * 
 * Ward the Patient is assigned to.
 *
 */
public final class WardImpl implements Ward {
    private final String name;
    private final int numRooms;
    private int fullRooms;
    private final Map<Integer, Patient> occupiedRooms;

    private WardImpl(final String name, final int numRooms, final int fullRooms, final Map<Integer, Patient> occupiedRooms) {
        super();
        this.name = name;
        this.numRooms = numRooms;
        this.occupiedRooms = occupiedRooms;
        this.fullRooms = fullRooms;
    }
    /* (non-Javadoc)
     * @see model.Ward#getOccupiedRooms()
     */
    @Override
    public Map<Integer, Patient> getOccupiedRooms() {
        return occupiedRooms;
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
    public int getFullRooms() {
        return this.fullRooms;
    }

    @Override
    public void assignPatient(final Patient p) throws IllegalStateException {
        if (this.fullRooms >= this.numRooms) {
            throw new IllegalStateException();
        }
        this.fullRooms++;
        this.occupiedRooms.put(this.fullRooms, p);
    }
    /**
     * Builder class.
     *
     */
    public static class Builder {
        private String name;
        private int numRooms;
        private int fullRooms = 0; //vuoto di default
        private Map<Integer, Patient> occupiedRooms = new  HashMap<>(); ///Boo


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
         * builds the ward.
         * @return Wardimpl
         * @throws IllegalArgumentException e
         */
        public Ward build() throws IllegalArgumentException {
            if (Enums.WardTypes.isValidWard(this.name) || this.numRooms < 0) {
                throw new IllegalArgumentException("Invalid Input");
            }
            return new WardImpl(this.name, this.numRooms, this.fullRooms, this.occupiedRooms);
        }
       /* public Builder occupiedRooms(final Patient p){
            this.occupiedRooms.put(arg0, p);
            return this;
        }*/
    }

}
