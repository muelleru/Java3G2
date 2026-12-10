package h_serializer;

import data.Person;
import data.PersonenGenerator;
import global.Workable;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SerializerTest extends Workable {

    public SerializerTest(boolean active) {
        super(active);
    }

    private <T> void serialize(T person, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(person);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        // ObjectInputStream
    }

    private <T> T deserialize(String filename) {
        //Person deserialize(String filename) {
        T p = null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            p = (T) ois.readObject();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return p;
    }

    @Override
    public void doWork() {
//         Person p = PersonenGenerator.getInstance().createPersonen(1).getFirst();
//         serialize(p, "person.bin");
//        System.out.println("Serialize OK");

        Person x = deserialize("person.bin");
        System.out.println(x);

    }

}
