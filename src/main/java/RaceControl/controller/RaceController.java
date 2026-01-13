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

            System.out.println("Fahrers loaded: " + fahrers.size());
            System.out.println();

            System.out.println("=== ALL FAHRERS ===");
            fahrers.forEach(System.out::println);

            filterFahrerByTeam(fahrers, "Red Bull");
            filterFahrerByStatus(fahrers, FahrerStatus.ACTIVE);
            filterFahrerByStatus(fahrers, FahrerStatus.DNF);

        } catch (Exception e) {
            System.out.println("Error while running RaceController!");
            e.printStackTrace();
        }
    }

    // =========================
    // Filter Fahrer by Team
    // =========================
    private void filterFahrerByTeam(List<Fahrer> fahrers, String team) {
        System.out.println("\n=== FAHRER FROM TEAM: " + team + " ===");
        fahrers.stream()
                .filter(f -> f.getTeam().equalsIgnoreCase(team))
                .forEach(System.out::println);
    }

    // =========================
    // Filter Fahrer by Status
    // =========================
    private void filterFahrerByStatus(List<Fahrer> fahrers, FahrerStatus status) {
        System.out.println("\n=== FAHRER WITH STATUS: " + status + " ===");
        fahrers.stream()
                .filter(f -> f.getStatus() == status)
                .forEach(System.out::println);
    }
}
