package RaceControl.controller;

import RaceControl.repository.*;
import RaceControl.model.*;

import java.util.List;

public class RaceController {

    private final FahrerRepo fahrerRepo = new FahrerRepo();
    private final StrafeRepo strafeRepo = new StrafeRepo();
    private final RennenEreignisRepo rennenEreignisRepo = new RennenEreignisRepo(); // corect

    public void run() throws Exception {

        List<Fahrer> fahrers = fahrerRepo.findAll();
        List<Strafe> strafen = strafeRepo.findAll();
        List<RennenEreignis> events = rennenEreignisRepo.findAll();
        System.out.println("Rennen Ereignis loaded: " + events.size());
        System.out.println("Fahrers loaded: " + fahrers.size());
        System.out.println("Strafen loaded: " + strafen.size());
        for (Fahrer fahrer : fahrers) {
            System.out.println(fahrer.toString());
        }


    }
}

//        /* =========================
//           Task 1 – Load data
//           ========================= */
//        List<Tribute> tributes = repository.loadTributes();
//        List<Event> events = repository.loadEvents();
//        List<Gift> gifts = repository.loadGifts();
//
//        System.out.println("Tributes loaded: " + tributes.size());
//        System.out.println("Events loaded: " + events.size());
//        System.out.println("Gifts loaded: " + gifts.size());
//        System.out.println();
//
//        for (Tribute t : tributes) {
//            System.out.println(t);
//        }
//}
