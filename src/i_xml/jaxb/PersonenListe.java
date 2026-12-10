package i_xml.jaxb;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

@XmlRootElement(name="Personen")
public class PersonenListe implements Iterable<Person> {

    @XmlElement(name="Person")
    private ArrayList<Person> pliste;

    public PersonenListe() {
        pliste = new ArrayList<>();
    }

    public Person remove(int index) {
        return pliste.remove(index);
    }

    public Person get(int index) {
        return pliste.get(index);
    }

    public void add(Person p) {
        pliste.add(p);
    }

    public void add(Collection<Person> liste) {
        pliste.addAll(liste);
    }

    @Override
    public Iterator<Person> iterator() {
        return pliste.iterator();
    }
}
