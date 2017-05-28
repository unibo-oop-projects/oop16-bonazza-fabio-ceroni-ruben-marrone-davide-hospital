package application;

import controller.Controller;
import controller.ControllerImpl;
import model.Hospital;
import model.Model;

/**
 * 
 * Application Class.
 *
 */
public final class Application {
    private Application() { }
    /**
     * 
     * @param args args
     */
    public static void main(final String[] args) {
        final Model m = new Hospital();
        final Controller c = new ControllerImpl(m);
        final GUI g = new GUI(c);
    }
}
