package i_xml.jaxb;

import global.Workable;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

import java.io.File;
import java.util.List;

public class JAXBTest extends Workable {

    public JAXBTest(boolean active) {
        super(active);
    }

    void test4() {
        try {
            JAXBContext context = JAXBContext.newInstance(PersonenListe.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();
            File file = new File("jaxbpersonen.xml");
            PersonenListe personen = (PersonenListe) unmarshaller.unmarshal(file); // Deserialisieren
            personen.forEach(System.out::println);
        } catch (JAXBException e) {
            e.printStackTrace();
        }
    }


    void test3() {
        try {
            JAXBContext context = JAXBContext.newInstance(PersonenListe.class);
            PersonenListe liste = new PersonenListe();
            liste.add(PersonenGenerator.getInstance().createPersonen(100000));
            Marshaller marshaller = context.createMarshaller();
            File file = new File("jaxbpersonen.xml");
            marshaller.marshal(liste, file); // Serialisieren
            System.out.println("OK");
        } catch (JAXBException e) {
            e.printStackTrace();
        }
    }

    void test2() {
        try {
            JAXBContext context = JAXBContext.newInstance(Person.class);
            Person person;
            Unmarshaller unmarshaller = context.createUnmarshaller();
            File file = new File("jaxbperson.xml");
            person = (Person) unmarshaller.unmarshal(file); // Deserialisieren
            System.out.println(person);

        } catch (JAXBException e) {
            e.printStackTrace();
        }
    }

    void test1() {
        try {
            JAXBContext context = JAXBContext.newInstance(Person.class);
            Person person = PersonenGenerator.getInstance().createPersonen(1).getFirst();
            Marshaller marshaller = context.createMarshaller();
            File file = new File("jaxbperson.xml");
            marshaller.marshal(person, file); // Serialisieren
            System.out.println("OK");
        } catch (JAXBException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void doWork() {
        test3();
        test4();
    }
}
