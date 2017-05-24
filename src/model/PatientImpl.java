package model;

import java.io.Serializable;

import util.Enums.Priorities;
import util.Enums.Sexes;

/**
 * 
 * A patient to be cured.
 *
 */
public final class PatientImpl implements Patient, Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = 8833036873397943289L;
    private final String name;
    private final String surname;
    private final String codfis;
    private final Sexes sex;
    private final String disease;
    private String log;
    private final int age;
    private final Priorities priority;
    private boolean isoperated;
    private Doctor doctor;
    private Ward ward;

    private PatientImpl(final String name, final String surname, final String codfis, final Sexes sex, final String disease,
            final String log, final int age, final Priorities priority, final boolean isoperated, final Doctor doctor, final Ward ward) {
        super();
        this.name = name;
        this.surname = surname;
        this.codfis = codfis;
        this.sex = sex;
        this.disease = disease;
        this.log = log;
        this.age = age;
        this.priority = priority;
        this.isoperated = isoperated;
        this.doctor = doctor;
        this.setWard(ward);
    }
    /**
     * builder class.
     */
    public static class Builder {
        private String name;
        private String surname;
        private String codfis;
        private Sexes sex;
        private String disease;
        private String log = "";
        private int age;
        private Priorities priority;
        private boolean isoperated = false; //falso a prescindere quando arriva
        private final Doctor doctor = null;
        private final Ward ward = null;
        /**
         * adds the name. 
         * @param n name
         * @return patient
         */
        public Builder name(final String n) {
            this.name = n;
            return this;
        }
        /**
         * adds the surname.
         * @param c surname
         * @return patient
         */
        public Builder surname(final String c) {
            this.surname = c;
            return this;
        }
        /**
         * adds the fiscal code. 
         * @param cf fiscal code
         * @return patient
         */
        public Builder codfis(final String cf) {
            this.codfis = cf;
            return this;
        }
        /**
         * adds the sex.
         * @param s sex
         * @return patient
         */
        public Builder sex(final String s) {
            this.sex = Sexes.getFromString(s);
            return this;
        }
        /**
         * adds the disease. 
         * @param d disease
         * @return patient
         */
        public Builder disease(final String d) {
            this.disease = d;
            return this;
        }
        /**
         * adds log, empty by default.
         * @param l log
         * @return patient
         */
        public Builder log(final String l) {
            this.log = l;
            return this;
        }
        /**
         * adds the age. 
         * @param a age
         * @return patient
         */
        public Builder age(final int a) {
            this.age = a;
            return this;
        }
        /**
         * adds the priority.
         * @param p priority
         * @return patient
         */
        public Builder priority(final String p) {
            this.priority = Priorities.getFromString(p);
            return this;
        }
        /**
         * Builds the patient.
         * @return Patient
         * @throws IllegalStateException e
         */
        public Patient build() throws IllegalArgumentException {
            if (this.name.isEmpty() || this.surname.isEmpty() || this.codfis.isEmpty() || disease.isEmpty() || age < 0) { 
                    throw new IllegalArgumentException("Invalid Input");
            }
            return new PatientImpl(this.name, this.surname, this.codfis, this.sex, this.disease, this.log, this.age, this.priority, this.isoperated, 
                    this.doctor, this.ward);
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
    public String getDisease() {
        return this.disease;
    }
    @Override
    public String getLog() {
        if (!this.log.isEmpty()) {
            return this.log;
        } else {
            return "Log assente";
        }
    }
    @Override
    public int getAge() {
        return this.age;
    }
    @Override
    public String getPriorityName() {
        return this.priority.getPrio();
    }
    @Override
    public int getPriorityLevel() {
        return this.priority.getLevel();
    }
    @Override
    public void setOperated(final boolean status) {
        this.isoperated = status;
    }
    @Override
    public boolean isBeingOperated() {
        return this.isoperated;
    }
    @Override
    public void updateLog(final String l) {
        if (log.isEmpty()) {
            this.log = l;
        } else {
            this.log = log + '\n' + l;
        }
    }
    @Override
    public Doctor getDoctor() {
        return this.doctor;
    }
    @Override
    public void setDoctor(final Doctor d) throws IllegalStateException {
        if (this.doctor != null) {
            throw new IllegalStateException("Doctor already assigned");
        }
        this.doctor = d;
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
        PatientImpl other = (PatientImpl) obj;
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
        return this.name + " " + this.surname + ", Code: " + this.codfis;
    }
    @Override
    public Ward getWard() {
        return this.ward;
    }
    @Override
    public void setWard(final Ward ward) {
        this.ward = ward;
    }
}
