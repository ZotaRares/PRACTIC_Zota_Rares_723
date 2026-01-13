package RaceControl.controller;

import RaceControl.repository.*;
import RaceControl.model.*;

import java.util.List;

public class RaceController {

    private final FahrerRepo fahrerRepo = new FahrerRepo();
    private final StrafeRepo strafeRepo = new StrafeRepo();
    private final RennenEreignisRepo rennenEreignisRepo = new RennenEreignisRepo();

    public void run() {
        try {
            List<Fahrer> fahrers = fahrerRepo.findAll();
            List<Strafe> strafen = strafeRepo.findAll();
            List<RennenEreignis> events = rennenEreignisRepo.findAll();

            System.out.println("Rennen Ereignis loaded: " + events.size());
            System.out.println("Fahrers loaded: " + fahrers.size());
            System.out.println("Strafen loaded: " + strafen.size());

            for (Fahrer fahrer : fahrers) {
                System.out.println(fahrer);
            }

        } catch (Exception e) {
            System.out.println("Error while loading race data!");
            e.printStackTrace();
        }
    }
}
