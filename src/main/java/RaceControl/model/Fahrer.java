package RaceControl.model;

public class Fahrer {
    private int id;
    private String name;
    private String team;
    private FahrerStatus status;
    private int skillLevel;

    public Fahrer() {}

    public String toString() {
        return "Fahrer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", team='" + team + '\'' +
                ", Status=" + status + '\'' +
                ", skillLevel=" + skillLevel +
                '}';
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getTeam() {
        return team;
    }
    public FahrerStatus getStatus() {
        return status;
    }
    public int getSkillLevel() {
        return skillLevel;
    }
}
