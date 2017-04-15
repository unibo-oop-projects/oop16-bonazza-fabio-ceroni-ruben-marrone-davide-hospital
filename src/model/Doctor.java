package model;
/**
 * 
 * Interface for Doctor.
 *
 */
public interface Doctor {

    /**
     * name getter.
     * @return doctor's name
     */
    String getName();

    /**
     * surname getter.
     * @return doctor's surname
     */
    String getSurname();

    /**
     * codfis getter.
     * @return doctor's fiscal code
     */
    String getCodfis();

    /**
     * sex getter.
     * @return doctor's sex
     */
    String getSex();

    /**
     * specialization getter.
     * @return doctor's specialization
     */
    String getSpecialization();

    /**
     * age getter.
     * @return doctor's age
     */
    int getAge();

}