package model;

import java.io.Serializable;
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
public final class WardImpl implements Ward, Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = 6537322559767491122L;
    private final String name;
    private final int numRooms;
    private final Map<Integer, Patient> rooms = new  HashMap<>();
    /**
     * Constructor, creates an empty ward given name and number of rooms.
     * @param name String
     * @param numRooms int
     * @throws IllegalArgumentException e
     */
    public WardImpl(final String name, final int numRooms) throws IllegalArgumentException { //LEVARE BUILDER
        super();
        if (Enums.WardTypes.isValidWard(name) || numRooms < 0) {
            throw new IllegalArgumentException("Invalid Input");
        }
        this.name = name;
        this.numRooms = numRooms;
        for (int i = 0; i <= numRooms; i++) { //qua riempio la mappa
            rooms.put(i, null);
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
                break; //non mi convince molto
            }
        }
    }
    @Override
    public void removePatient(final Patient p) throws IllegalArgumentException {
        if (!rooms.containsValue(p)) {
            throw new IllegalStateException("Patient isn't present");
        }
        for (Entry<Integer, Patient> elem : rooms.entrySet()) {
            if (elem.getValue() != null && elem.getValue().equals(p)) {
                elem.setValue(null);
            }
        }
    }
    @Override
    public List<Patient> getPatients() {
        return this.getOccupiedRooms().values().stream()
                .collect(Collectors.toList());
    }
    /**
     * compares names.
     * @param w Ward
     * @return boolean
     */
    public boolean equals(final Ward w) {
        return w.getName().equals(this.name);
    }
}
