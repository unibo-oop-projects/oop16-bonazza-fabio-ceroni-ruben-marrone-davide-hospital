package test;

import static org.junit.Assert.*;

import java.util.ArrayList;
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
    public void Test(){
        List<Patient> l = new ArrayList<>();
        List<Doctor> ds = new ArrayList<>();
        List<Ward> ws = new ArrayList<>();
        m.addPatient(p);
        
        //l = m.getWaitingPatients();
        //System.out.println(l.size());
        m.addDoctor(d);
        //m.addDoctor(d);
        ds = m.getAllDoctors();
        System.out.println(ds.size());
        m.removeDoctor(d);
        ds = m.getAllDoctors();
        ds.forEach(d -> d.getAssignedPatients().forEach(p -> System.out.println(p.getName())));
        m.addWard(w);
        
        ws = m.getAllWards();
        //System.out.println(ws.size());
        m.treatPatient(p, d, w);
        //l = w.getPatients();
        l = m.getAllPatients();
        //l.forEach(p -> System.out.println(p.getLog()));
        m.updatePatientLog(p, "sturata la minchia");
        m.updatePatientLog(p, "spento il colon");
        l = m.getAllPatients();
        //p.updateLog("cazzo");
        //System.out.println(p.getLog());
        l.forEach(pt -> System.out.println(pt.getLog()));
    }
    /*
    @Test
    public final void testAddPatient() {
        m.addPatient(p);
        
    }
    @Test
    public void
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
        List<Doctor> l = m.getAllDoctors();
        l.forEach(d -> System.out.println("cz"));
    }

    @Test
    public final void testGetAllWards() {
        m.getAllWards().forEach(wd -> System.out.println(wd.getName()));
        
    }

    @Test
    public final void testUpdatePatientLog() {
        System.out.println(p.getLog());
        //m.updatePatientLog(p, "cazzo");
        System.out.println(p.getLog());
    }
    */
}
