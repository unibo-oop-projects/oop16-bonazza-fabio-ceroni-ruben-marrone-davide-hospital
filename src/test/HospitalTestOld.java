package test;

import static org.junit.Assert.*;

import java.io.*;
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

public class HospitalTestOld {

    @Before
    public void setUp() throws Exception {
       
        
    }
    Model m =new Hospital();
    //setup
    
    Ward w = new WardImpl("Medicine",100);
    Doctor d = new DoctorImpl.Builder()
            .name("Carlo")
            .surname("Conti")
            .age(34)
            .codfis("fdfg")
            .sex("Other")
            .specializ("Oncologist")
            .build();
    Doctor dp = new DoctorImpl.Builder()
            .name("cazzo")
            .surname("negro")
            .age(78)
            .codfis("ffghgfhdfg")
            .sex("Other")
            .specializ("Oncologist")
            .build();
    Patient p = new PatientImpl.Builder()
            .name("a")
            .surname("c")
            .codfis("MRARSS137492789K")
            .sex("Male")
            .disease("mal di pancia")
            .age(10)
            .priority("High")
            .build();
    Patient pd = new PatientImpl.Builder()
            .name("b")
            .surname("d")
            .codfis("MsdfgsdfgS137492789K")
            .sex("Other")
            .disease("bestemmia acuta")
            .age(5453)
            .priority("Emergency")
            .build();
    Patient pss = new PatientImpl.Builder()
            .name("c")
            .surname("b")
            .codfis("MRARfSS137492789K")
            .sex("Male")
            .disease("mal di pancia")
            .age(10)
            .priority("Medium")
            .build();
    Patient ps = new PatientImpl.Builder()
            .name("d")
            .surname("a")
            .codfis("MsdfgsdfgS13f7492789K")
            .sex("Other")
            .disease("bestemmia acuta")
            .age(5453)
            .priority("Low")
            .build();
    
    @Test
    public void Test(){
        List<Patient> l = new ArrayList<>();
        List<Doctor> ds = new ArrayList<>();
        List<Ward> ws = new ArrayList<>();
        //setup
        m.addPatient(p);
        m.addPatient(pd);
        m.addPatient(ps);
        m.addPatient(pss);
        l=m.getWaitingPatients();
        l.forEach(p -> System.out.println(p.getName()+" "+p.getSurname()));
        //m.removePatient(p);
        //m.getAllWards();
        //m.getAllDoctors();
        m.addDoctor(d);
        m.addDoctor(dp);
        //m.removeDoctor(d);
        //m.removeDoctor(d);
        
        m.addWard(w);
        //m.removeWard(w);
        //m.removeWard(w);
        
        m.treatPatient(p, d, w);
        //m.addPatient(p);
        m.treatPatient(pd, dp, w);
       // m.getWaitingPatients();
        //m.getAllPatients();
        m.updatePatientLog(p, "sturata la minchia");
        m.updatePatientLog(pd, "spento il colon");
        //m.removePatient(pd);
        //l = m.getWaitingPatients();
        //System.out.println(l.size());
        
        //m.addDoctor(d);
        //ds = m.getAllDoctors();
        //System.out.println(ds.size());
        //m.removeDoctor(d);
        //ds = m.getAllDoctors();
        //ds.forEach(d -> d.getAssignedPatients().forEach(p -> System.out.println(p.getDoctor().getName()+": "+p.getName())));//ok tutto funge fino a qui

        //ws = m.getAllWards();
        //System.out.println(ws.size());  
        //l = w.getPatients();
      //  l = m.getAllPatients();
        //l.forEach(p -> System.out.println(p.getLog()));
      //  
        //l = m.getAllPatients();
        //p.updateLog("cazzo");
        //System.out.println(p.getLog());
        //l.forEach(pt -> System.out.println(pt.getName()+": "+pt.getLog()));
        //m.removePatient(pd);
       /* 
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("oks.dat"));) {
                //out.writeObject(m);
                m.serializeModel(out);
            } catch (FileNotFoundException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
                System.out.println("diocane");
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
                System.out.println("porcamaDONNA");
            }
      */
        /*
            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("oks.dat"))) {
                m = m.deserializeModel(in);
            } catch (FileNotFoundException d) {
                // TODO Auto-generated catch block
                d.printStackTrace();
                System.out.println("diocane");
            } catch (IOException d) {
                // TODO Auto-generated catch block
                d.printStackTrace();
                System.out.println("porcamaDONNA");
            } catch (ClassNotFoundException d) {
                // TODO Auto-generated catch block
                d.printStackTrace();
            }
        */


        l = m.getAllPatients();
        l.forEach(pt -> System.out.println(pt.getName() + ": " + pt.getPriorityLevel()));
    }

    //l= m.getAllPatients();
    //System.out.println(l.size());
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
