package model;

import java.io.Serializable;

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
    private final String sex;
    private final String disease;
    private String log;
    private final int age;
    private final String priority;
    private boolean isoperated;
    private Doctor doctor;

    private PatientImpl(final String name, final String surname, final String codfis, final String sex, final String disease,
            final String log, final int age, final String priority, final boolean isoperated, final Doctor doctor) {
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
    }
    /**
     * builder class.
     */
    public static class Builder {
        private String name;
        private String surname;
        private String codfis;
        private String sex;
        private String disease;
        private String log = "";
        private int age;
        private String priority;
        private boolean isoperated = false; //falso a prescindere quando arriva
        private final Doctor doctor = null;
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
            this.sex = s;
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
        public Builder priority(final String p) { //decidere i livelli di priorit�
            this.priority = p;
            return this;
        }
        /**
         * Builds the patient.
         * @return Patient
         * @throws IllegalStateException e
         */
        public Patient build() throws IllegalStateException {
            if (this.name == null || this.surname == null || this.codfis == null
                    || Enums.Sexes.isValidSex(sex) || Enums.Priorities.isValiPrio(priority) || disease == null || age < 0) { 
                    throw new IllegalArgumentException("Invalid Input");
            }
            return new PatientImpl(this.name, this.surname, this.codfis, this.sex, this.disease, this.log, this.age, this.priority, this.isoperated, 
                    this.doctor);
        }
    }
    /* (non-Javadoc)
     * @see model.Patient#getName()
     */
    @Override
    public String getName() {
        return this.name;
    }
    /* (non-Javadoc)
     * @see model.Patient#getSurname()
     */
    @Override
    public String getSurname() {
        return this.surname;
    }
    /* (non-Javadoc)
     * @see model.Patient#getCodfis()
     */
    @Override
    public String getCodfis() {
        return this.codfis;
    }
    /* (non-Javadoc)
     * @see model.Patient#getSex()
     */
    @Override
    public String getSex() {
        return this.sex;
    }
    /* (non-Javadoc)
     * @see model.Patient#getDisease()
     */
    @Override
    public String getDisease() {
        return this.disease;
    }
    /* (non-Javadoc)
     * @see model.Patient#getLog()
     */
    @Override
    public String getLog() {
        if (!this.log.isEmpty()) {
            return this.log;
        } else {
            return "Log assente";
        }
    }
    /* (non-Javadoc)
     * @see model.Patient#getAge()
     */
    @Override
    public int getAge() {
        return this.age;
    }
    /* (non-Javadoc)
     * @see model.Patient#getPriority()
     */
    @Override
    public String getPriority() {
        return this.priority;
    }
    /* (non-Javadoc)
     * @see model.Patient#getOperated()
     */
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
}
