package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import util.Enums.Sexes;
import util.Enums.Specializations;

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
    private final Sexes sex;
    private final Specializations specialization;
    private final int age;
    private List<Patient> assignedPatients;

    private DoctorImpl(final String name, final String surname, final String codfis, final Sexes sex, final Specializations specialization, final int age,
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
        private Sexes sex;
        private Specializations specialization;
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
            this.sex = Sexes.getFromString(s);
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
            this.specialization = Specializations.getFromString(sp);
            return this;
        }
        /**
         * Builds the doctor.
         * 
         * @return doctor
         * @throws IllegalStateException e
         */
        public Doctor build() throws IllegalStateException {
            if (this.name.isEmpty() || this.surname.isEmpty() || this.codfis.isEmpty() || age < 0) {
                    throw new IllegalArgumentException("Invalid Input");
            }
            return new DoctorImpl(this.name, this.surname, this.codfis, this.sex, this.specialization, this.age, this.assignedPatients);
        }
    }
    @Override
    public String getName() {
        return this.name;
    }
    @Override
    public String getSurname() {
        return this.surname;
    }
    @Override
    public String getCodfis() {
        return this.codfis;
    }
    @Override
    public String getSex() {
        return this.sex.getSex();
    }
    @Override
    public String getSpecialization() {
        return this.specialization.getSpec();
    }
    @Override
    public int getAge() {
        return this.age;
    }
    @Override
    public List<Patient> getAssignedPatients() throws IllegalStateException {
        if (assignedPatients.isEmpty()) {
            return null;
        }
        return assignedPatients;
    }

    @Override
    public void assignPatient(final Patient p) throws IllegalStateException {
        this.assignedPatients.forEach(pt -> {
            if (pt.equals(p)) {
                throw new IllegalStateException("Patient already assigned");
            }
        });
        this.assignedPatients.add(p);
    }
    @Override
    public void dismissPatient(final Patient p) throws IllegalStateException {
        if (!this.assignedPatients.contains(p)) {
            throw new IllegalStateException("Patient not assigned");
        }
        this.assignedPatients.remove(p);
    }
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((codfis == null) ? 0 : codfis.hashCode());
        return result;
    }
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        DoctorImpl other = (DoctorImpl) obj;
        if (codfis == null) {
            if (other.codfis != null) {
                return false;
            }
        } else if (!codfis.equals(other.codfis)) {
            return false;
        }
        return true;
    }
    @Override
    public String toString() {
        return this.name + " " + this.surname + ": " + this.getSpecialization() + ", Code: " + this.codfis;
    }
}
