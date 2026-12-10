package j_rmi;

import java.io.Serializable;

public class Hund implements Serializable {
    private static final long serialVersionUID = 1;
    private int id;
    private String name;
    private String rasse;

    public Hund(int id, String name, String rasse) {
        this.id = id;
        this.name = name;
        this.rasse = rasse;
    }
    public Hund() {
    }

    public int getId() {
        return id;
    }

    public Hund setId(int id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public Hund setName(String name) {
        this.name = name;
        return this;
    }

    public String getRasse() {
        return rasse;
    }

    public Hund setRasse(String rasse) {
        this.rasse = rasse;
        return this;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Hund{");
        sb.append("id=").append(id);
        sb.append(", name='").append(name).append('\'');
        sb.append(", rasse='").append(rasse).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
