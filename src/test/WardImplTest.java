package test;

import static org.junit.Assert.*;

import java.util.Collection;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import model.Patient;
import model.PatientImpl;
import model.Ward;
import model.WardImpl;
import model.WardImpl.Builder;

public class WardImplTest {

    

    @Test
    public void test() {
        Ward w = new WardImpl.Builder()
                .name("Medicina")
                .numRooms(100)
                .build();
        Patient p = new PatientImpl.Builder()
                .name("mario")
                .surname("rossi")
                .codfis("MRARSS137492789K")
                .sex("Maschio")
                .disease("mal di pancia")
                .age(10)
                .priority("Alta")
                .build();
        
        
        w.enterPatient(p);
        Collection<Patient> pazzi = w.getOccupiedRooms().values();
        assertEquals(true, pazzi.contains(p));
        w.removePatient(p);
        pazzi = w.getOccupiedRooms().values();
    
        assertEquals(false, pazzi.contains(p));
        //System.out.println("cazzo");
    }

}
