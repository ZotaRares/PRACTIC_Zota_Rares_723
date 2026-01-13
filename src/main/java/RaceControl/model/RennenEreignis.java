package RaceControl.model;

public class RennenEreignis {
    private int id;
    private int fahrerId;
    private ErerignisTyp typ;
    private int basePoints;
    private int lap;

    public RennenEreignis() {}

    public int getId() {
        return id;
    }
    public int getFahrerId() {
        return fahrerId;
    }
    public ErerignisTyp getTyp() {
        return typ;
    }
    public int getBasePoints() {
        return basePoints;
    }
    public int getLap() {
        return lap;
    }
}
