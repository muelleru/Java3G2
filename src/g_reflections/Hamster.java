package g_reflections;

public class Hamster {

    @CsvName(name="Nr", position = 1)
    private int id;
    @CsvName(name="Farbe", position = 3)
    private String farbe;
    @CsvName(name="Name", position = 2)
    private String name;
    @CsvName(name="Alter", position = 4)
    private int alter;
    @CsvIgnore
    private boolean dummy;

    public Hamster() {
        this(1,"grün","Waldi",1);
    }

    public Hamster(int id, String farbe, String name, int alter) {
        this.id = id;
        this.farbe = farbe;
        this.name = name;
        this.alter = alter;
    }

    public int getId() {
        return id;
    }

    public Hamster setId(int id) {
        this.id = id;
        return this;
    }

    public String getFarbe() {
        return farbe;
    }

    public Hamster setFarbe(String farbe) {
        this.farbe = farbe;
        return this;
    }

    public String getName() {
        return name;
    }

    public Hamster setName(String name) {
        this.name = name;
        return this;
    }

    public int getAlter() {
        return alter;
    }

    public Hamster setAlter(int alter) {
        this.alter = alter;
        return this;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Hamster{");
        sb.append("id=").append(id);
        sb.append(", farbe='").append(farbe).append('\'');
        sb.append(", name='").append(name).append('\'');
        sb.append(", alter=").append(alter);
        sb.append('}');
        return sb.toString();
    }
}
