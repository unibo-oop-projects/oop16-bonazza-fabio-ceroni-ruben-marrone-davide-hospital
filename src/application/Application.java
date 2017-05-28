package application;

import java.util.stream.IntStream;

import controller.Controller;
import controller.ControllerImpl;
import model.Hospital;
import model.Model;
import util.Enums;
import view.GUI;

/**
 * 
 * Application Class.
 *
 */
public final class Application {
    private static final int WARDROOMS = 20;
    private static final int OPROOMS = 6;

    private Application() { }

    private static void initialize(final Controller c) {

        for (final String elem : Enums.WardTypes.getWardNames()) {
            c.createWard(elem, WARDROOMS);
        }
        IntStream
            .range(1, OPROOMS)
            .forEach(i -> c.createOperatingRoom("Room " + i));
    }
    /**
     * 
     * @param args args
     */
    public static void main(final String[] args) {
        final Model m = new Hospital();
        final Controller c = new ControllerImpl(m);
        initialize(c);
        final GUI g = new GUI(c);
    }
}
