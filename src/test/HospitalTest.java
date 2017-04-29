package test;

import static org.junit.Assert.*;

import java.util.List;

import javax.swing.SingleSelectionModel;

import org.junit.Before;
import org.junit.Test;

import model.Doctor;
import model.DoctorImpl;
import model.Hospital;
import model.Model;
import model.Patient;
import model.PatientImpl;
import model.Ward;
import model.WardImpl;

public class HospitalTest {

    @Before
    public void setUp() throws Exception {
       
        
    }
    Model m = new Hospital();
    Ward w = new WardImpl("Medicina",100);
    Doctor d = new DoctorImpl.Builder()
            .name("Carlo")
            .surname("Conti")
            .age(34)
            .codfis("fdfg")
            .sex("Altro")
            .specializ("Otorinolaringoiatra")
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
   
    
    @Test
    public final void testAddPatient() {
        m.addPatient(p);
    }
    @Test
    public final void testAddWard() {
        m.addWard(w);
        System.out.println(m.toString());
    }

    @Test
    public final void testRemovePatient() {
        fail("Not yet implemented"); // TODO
    }

    @Test
    public final void testAddDoctor() {
        m.addDoctor(d);
    }

    @Test
    public final void testRemoveDoctor() {
        fail("Not yet implemented"); // TODO
    }

    @Test
    public final void testTreatPatient() {
        m.treatPatient(p, d, w);
    }

    @Test
    public final void testGetAllPatients() {
        List<Patient> l = m.getAllPatients();
        l.forEach(p -> System.out.println(p.getAge()));
        //System.out.println("diocane");
    }

    @Test
    public final void testGetAllDoctors() {
        fail("Not yet implemented"); // TODO
    }

    @Test
    public final void testGetAllWards() {
        m.getAllWards().forEach(wd -> System.out.println(wd.getName()));
        
    }

    @Test
    public final void testUpdatePatientLog() {
        System.out.println(p.getLog());
        m.updatePatientLog(p, "cazzo");
        System.out.println(p.getLog());
    }

}
