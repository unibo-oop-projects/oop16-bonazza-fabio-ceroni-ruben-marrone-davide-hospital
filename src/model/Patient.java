package model;
/**
 * 
 * Interface for Patient.
 *
 */
public interface Patient {

    /**
     * name getter.
     * @return patient's name
     */
    String getName();

    /**
     * surname getter.
     * @return patient's surname
     */
    String getSurname();

    /**
     * codfis getter.
     * @return patient's fiscal code
     */
    String getCodfis();

    /**
     * sex getter.
     * @return patient's sex
     */
    String getSex();

    /**
     * disease getter.
     * @return patient's disease
     */
    String getDisease();

    /**
     * log getter.
     * @return patient's log
     */
    String getLog();

    /**
     * age getter.
     * @return patient's age
     */
    int getAge();

    /**
     * priority getter.
     * @return patient's priority
     */
    String getPriority();

    /**
     * operation getter.
     * @return patient's surgery status
     */
    boolean isOperated();
    /**
     * updates the patients log.
     * @param log l
     *
     */
    void updateLog(String log);

}