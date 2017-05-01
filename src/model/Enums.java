package model;

import java.util.Arrays;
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
        MEDICINA("Medicina"),
        GINECOLOGIA("Ginecologia"),
        CARDIOLOGIA("Cardiologia"),
        ORTOPEDIA("Ortopedia"),
        PEDIATRIA("Pediatria");
        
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
    }
    /**
     * Sexes. 
     */
    public enum Sexes {
        MASCHIO("Maschio"),
        FEMMINA("Femmina"),
        ALTRO("Altro");

        private final String sesso;
        Sexes(final String sesso) {
            this.sesso = sesso;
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
    }
    /**
     * Priorities.
     */
    public enum Priorities {
        BASSA("Bassa", 0),
        MEDIA("Media", 1),
        ALTA("Alta", 2),
        MOLTALTA("Emergenza", 3);

        private final String prio;
        private final int livello;

        Priorities(final String prio, final int livello) {
            this.prio = prio;
            this.livello = livello;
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
    }
    /**
     * doctor specializations.
     *
     */
    public enum Specializations {
        CARDIOCHIRURGO("Cardiochirurgo"),
        GINECOLOGO("Ginecologo"),
        DERMATOLOGO("Dermatologo"),
        NEUROLOGO("Neurologo"),
        ONCOLOGO("Oncologo"),
        ORTOPEDICO("Ortopedico"),
        OTORINOLARINGOIATRA("Otorinolaringoiatra"),
        PEDIATRA("Pediatra"),
        PSICHIATRA("Psichiatra");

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
    }
}

