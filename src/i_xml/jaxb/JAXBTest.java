package i_xml.jaxb;

import global.Workable;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

import java.io.File;

public class JAXBTest extends Workable {

    public JAXBTest(boolean active) {
        super(active);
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
test1();
    }
}
