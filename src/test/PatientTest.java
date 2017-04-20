package test;

import static org.junit.Assert.*;

import java.util.Arrays;

import org.junit.Test;

import model.Enums;
import model.Patient;
import model.PatientImpl;

public class PatientTest {

    @Test
    public void test() {
        Patient p = new PatientImpl.Builder()
                    .name("mario")
                    .surname("rossi")
                    .codfis("MRARSS137492789K")
                    .sex("Maschio")
                    .disease("mal di pancia")
                    .age(10)
                    .priority("Alta")
                    .build();
        assertEquals("mario", p.getName());
        assertEquals("rossi", p.getSurname());
        assertEquals("MRARSS137492789K", p.getCodfis());
        //assertEquals("Cczzo", p.getSex());
        
        //
      // Arrays.stream(Enums.Sexes.values()).anyMatch((t) -> t.name().equals("DAILY1"));
      // Arrays.stream(Enums.Sexes.values()).forEach(t -> t.name());
       
    }

}
