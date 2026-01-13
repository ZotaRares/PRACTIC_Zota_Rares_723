package RaceControl;

import RaceControl.controller.RaceController;

public class Main {
    public static void main(String[] args) {
        RaceController controller = new RaceController();
        try {
            controller.run();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Eroare la rularea RaceController: " + e.getMessage());
        }
    }
}
