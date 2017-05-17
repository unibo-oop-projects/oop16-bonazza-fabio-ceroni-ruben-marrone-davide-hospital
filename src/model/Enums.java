package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 
 * Enums used in the builders.
 *
 */
public class Enums {
    /**
     * Various types of wards.
     */
    public enum WardTypes {
        /**
         * 
         */
        MEDICINE("Medicine"),
        /**
         * 
         */
        GINECOLOGY("Ginecology"),
        /**
         * 
         */
        CARDIOLOGY("Cardiology"),
        /**
         * 
         */
        ORTOPEDICS("Ortopedics"),
        /**
         * 
         */
        PEDIATRICS("Pediatrics");

        private final String nome;

        WardTypes(final String nome) {
            this.nome = nome;
        }
        /**
         * checks if ward is valid.
         * @param ward String
         * @return boolean
         */
        public static boolean isValidWard(final String ward) {
            return Arrays.stream(WardTypes.values())
                    .map(WardTypes::name)
                    .collect(Collectors.toSet())
                    .contains(ward);
        }
        /**
         * returns all elements of the enum in string form.
         * @return array of strings
         */
        public static String[] getWardNames() {
            List<String>  arr = new ArrayList<>();
            for (WardTypes elem : WardTypes.values()) {
                arr.add(elem.nome);
            }
            return arr.toArray(new String[0]);
        }
        /**
         * name getter.
         * @return nome
         */
        public String getNome() {
            return nome;
        }
    }
    /**
     * Sexes. 
     */
    public enum Sexes {
        /**
         * 
         */
        MALE("Male"),
        /**
         * 
         */
        FEMALE("Female"),
        /**
         * 
         */
        OTHER("Other");

        private final String sex;
        Sexes(final String sex) {
            this.sex = sex;
        }
        /**
         * checks if sex is valid.
         * @param sex String
         * @return boolean
         */
        public static boolean isValidSex(final String sex) {
            return Arrays.stream(Sexes.values())
                    .map(Sexes::name)
                    .collect(Collectors.toSet())
                    .contains(sex);
        }
        /**
         * returns all elements of the enum in string form.
         * @return array of strings
         */
        public static String[] getSexNames() {
            List<String>  arr = new ArrayList<>();
            for (Sexes elem : Sexes.values()) {
                arr.add(elem.sex);
            }
            return arr.toArray(new String[0]);
        }
        /**
         * sex getter.
         * @return sex
         */
        public String getSex() {
            return sex;
        }
    }
    /**
     * Priorities.
     */
    public enum Priorities {
        /**
         * 
         */
        LOW("Low", 0),
        /**
         * 
         */
        MEDIUM("Medium", 1),
        /**
         * 
         */
        HIGH("High", 2),
        /**
         * 
         */
        EMERGENCY("Emergency", 3);

        private final String prio;
        private final int level;

        Priorities(final String prio, final int level) {
            this.prio = prio;
            this.level = level;
        }
        /**
         * returns String of priority.
         * @return String
         */
        public String toString() {
            return this.prio;
        }
        /**
         * checks if priority is valid.
         * @param prio String
         * @return boolean
         */
        public static boolean isValiPrio(final String prio) {
            return Arrays.stream(Priorities.values())
                    .map(Priorities::name)
                    .collect(Collectors.toSet())
                    .contains(prio);
        }
        /**
         * returns all elements of the enum in string form.
         * @return array of strings
         */
        public static String[] getPrioNames() {
            List<String>  arr = new ArrayList<>();
            for (Priorities elem : Priorities.values()) {
                arr.add(elem.prio);
            }
            return arr.toArray(new String[0]);
        }
        /**
         * priority getter.
         * @return priority
         */
        public String getPrio() {
            return prio;
        }
        /**
         * level getter.
         * @return level
         */
        public int getLevel() {
            return level;
        }
    }
    /**
     * doctor specializations.
     *
     */
    public enum Specializations {
        /**
         * 
         */
        HEARTSURGEON("Heart Surgeon"),
        /**
         * 
         */
        GINECOLOGYST("Ginecologyst"),
        /**
         * 
         */
        DERMATOLOGIST("Dermatologist"),
        /**
         * 
         */
        NEUROLOGIST("Neurologist"),
        /**
         * 
         */
        ONCOLOGIST("Oncologist"),
        /**
         * 
         */
        ORTHOPEDIC("Orthopedic"),
        /**
         * 
         */
        OTORHINOLARYNGOLOGIST("Otorhinolaryngologist"),
        /**
         * 
         */
        PEDIATRIACIAN("Pediatrician"),
        /**
         * 
         */
        PSYCHIATRIST("Psychiatrist");

        private final String spec;

        Specializations(final String spec) {
            this.spec = spec;
        }
        /**
         * checks if spec is valid.
         * @param spec String
         * @return boolean
         */
        public static boolean isValidSpec(final String spec) {
            return Arrays.stream(Specializations.values())
                    .map(Specializations::name)
                    .collect(Collectors.toSet())
                    .contains(spec);
        }
        /**
         * returns all elements of the enum in string form.
         * @return array of strings
         */
        public static String[] getSpecNames() {
            List<String>  arr = new ArrayList<>();
            for (Specializations elem : Specializations.values()) {
                arr.add(elem.spec);
            }
            return arr.toArray(new String[0]);
        }
        /**
         * spec getter.
         * @return spec
         */
        public String getSpec() {
            return spec;
        }
    }
}

