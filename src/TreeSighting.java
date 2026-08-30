import java.time.LocalDate;

public class TreeSighting extends Sighting {
    private double hieghtM;

    public TreeSighting(String species, int count, LocalDate when) {
        this(species, count, when, 0.0,"");
    }

    public TreeSighting(String species, int count, LocalDate when, double hieghtM) {
        this(species, count, when, hieghtM, "");
    }


    public TreeSighting(String species, int count, LocalDate when, double heightM, String notes) {
        super(species, count, when, notes);
        this.hieghtM = heightM;
    }

    public String describe() {

        return String.format("%s, %.1fm tall, on %s", species, hieghtM, when);
    }
}
