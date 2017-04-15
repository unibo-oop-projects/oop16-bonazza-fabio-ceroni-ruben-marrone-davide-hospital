package model;

import java.util.Optional;

import model.PatientImpl.Builder;

/**
 * 
 * A Doctor.
 *
 */
public final class DoctorImpl implements Doctor {
    private final String name;
    private final String surname;
    private final String codfis;
    private final String sex;
    private final String specialization;
    private final int age;

    private DoctorImpl(String name, String surname, String codfis, String sex, String specialization, int age) {
        super();
        this.name = name;
        this.surname = surname;
        this.codfis = codfis;
        this.sex = sex;
        this.specialization = specialization;
        this.age = age;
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
         * @throws IllegalStateException
         */
        public Doctor build() throws IllegalStateException {
            if (this.name == null || this.surname == null || this.codfis == null || this.sex == null || specialization == null || age < 0) { //mettere enum per sessi e priorità?
                    throw new IllegalStateException("Invalid Input");
            }
            return new DoctorImpl(this.name, this.surname, this.codfis, this.sex, this.specialization, this.age);
        }
    }
}
