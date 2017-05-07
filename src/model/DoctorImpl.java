package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 
 * A Doctor.
 *
 */
public final class DoctorImpl implements Doctor, Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = 5869408709054138269L;
    private final String name;
    private final String surname;
    private final String codfis;
    private final String sex;
    private final String specialization;
    private final int age;
    private List<Patient> assignedPatients;

    private DoctorImpl(final String name, final String surname, final String codfis, final String sex, final String specialization, final int age,
            final List<Patient> assignedPatients) {
        super();
        this.name = name;
        this.surname = surname;
        this.codfis = codfis;
        this.sex = sex;
        this.specialization = specialization;
        this.age = age;
        this.assignedPatients = assignedPatients;
    }
    /**
     * 
     * builder class.
     *
     */
    public static class Builder {
        private String name;
        private String surname;
        private String codfis;
        private String sex;
        private String specialization;
        private int age;
        private List<Patient> assignedPatients = new ArrayList<>();
        /**
         * adds the name.
         * 
         * @param n name
         * @return doctor
         */
        public Builder name(final String n) {
            this.name = n;
            return this;
        }
        /**
         * adds the surname.
         * 
         * @param c surname
         * @return doctor
         */
        public Builder surname(final String c) {
            this.surname = c;
            return this;
        }
        /**
         * adds the fiscal code.
         * 
         * @param cf fiscal code
         * @return doctor
         */
        public Builder codfis(final String cf) {
            this.codfis = cf;
            return this;
        }
        /**
         * adds the sex.
         * 
         * @param s sex
         * @return doctor
         */
        public Builder sex(final String s) {
            this.sex = s;
            return this;
        }
        /**
         * adds the age.
         * 
         * @param a age
         * @return doctor
         */
        public Builder age(final int a) {
            this.age = a;
            return this;
        }
        /**
         * 
         * @param sp specialization
         * @return doctor
         */
        public Builder specializ(final String sp) {
            this.specialization = sp;
            return this;
        }
        /**
         * Builds the doctor.
         * 
         * @return doctor
         * @throws IllegalStateException e
         */
        public Doctor build() throws IllegalStateException {
            if (this.name == null || this.surname == null || this.codfis == null
                    || Enums.Sexes.isValidSex(sex) || Enums.Specializations.isValidSpec(specialization) || age < 0) {
                    throw new IllegalStateException("Invalid Input");
            }
            return new DoctorImpl(this.name, this.surname, this.codfis, this.sex, this.specialization, this.age, this.assignedPatients);
        }
    }
    /* (non-Javadoc)
     * @see model.Doctor#getName()
     */
    @Override
    public String getName() {
        return this.name;
    }
    /* (non-Javadoc)
     * @see model.Doctor#getSurname()
     */
    @Override
    public String getSurname() {
        return this.surname;
    }
    /* (non-Javadoc)
     * @see model.Doctor#getCodfis()
     */
    @Override
    public String getCodfis() {
        return this.codfis;
    }
    /* (non-Javadoc)
     * @see model.Doctor#getSex()
     */
    @Override
    public String getSex() {
        return this.sex;
    }
    /* (non-Javadoc)
     * @see model.Doctor#getSpecialization()
     */
    @Override
    public String getSpecialization() {
        return this.specialization;
    }
    /* (non-Javadoc)
     * @see model.Doctor#getAge()
     */
    @Override
    public int getAge() {
        return this.age;
    }
    @Override
    public List<Patient> getAssignedPatients() throws IllegalStateException {
        if (assignedPatients.isEmpty()) {
            throw new IllegalStateException("No assigned Patients");
        }
        return assignedPatients;
    }

    @Override
    public void assignPatient(final Patient p) throws IllegalArgumentException { //check col codfis
        this.assignedPatients.forEach(pt -> {
            if (pt.getCodfis().equals(p.getCodfis())) {
                throw new IllegalArgumentException("Patient already assigned");
            }
        });
        this.assignedPatients.add(p);
    }
    @Override
    public void dismissPatient(final Patient p) throws IllegalArgumentException {
        if (!this.assignedPatients.contains(p)) {
            throw new IllegalArgumentException("Patient not assigned");
        }
        this.assignedPatients.remove(p);
    }
    /**
     * compares codfis to see if they are equal.
     * @param d Doctor
     * @return boolean
     */
    public boolean equals(final Doctor d) {
        return d.getCodfis().equals(this.codfis);
    }

}
