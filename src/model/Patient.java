package model;
/**
 * 
 * A patient to be cured.
 *
 */
public final class Patient {
    private final String name;
    private final String surname;
    private final String codfis;
    private final String sex;
    private final String disease;
    private final String log;
    private final int age;
    private final int priority;
    private final boolean isoperated;

    private Patient(String name, String surname, String codfis, String sex, String disease, String log, int age,
            int priority, boolean isoperated) {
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
    }

}
