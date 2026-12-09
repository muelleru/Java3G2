package g_reflections;

import data.Person;
import global.Workable;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectionsTest extends Workable {

    public ReflectionsTest(boolean active) {
        super(active);
    }

    void test1() {
        Hamster waldi = new Hamster();
        Class meta = waldi.getClass(); // Meta-Klasse zum Hamster
        Class meta2 = Hamster.class; // Meta-Klasse zum Hamster
        System.out.println("Name: " + meta.getName());
        System.out.println("Methoden: ");
        for (Method m : meta.getDeclaredMethods()) {
            System.out.println(m.getName() + " : " + m.getReturnType().getName());
        }
        for (Field f : meta.getDeclaredFields()) {
            f.setAccessible(true);
            System.out.println(f.getName() + " : " + f.getType().getName());
            try {
                if (f.getType() == int.class) {
                    f.set(waldi, 42);
                } else if (f.getType() == String.class) {
                    f.set(waldi, "ABCDE");
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        System.out.println(waldi);
        // int.class
        // Integer.class
    }

    void test2() {
        Hamster waldi = new Hamster();
        waldi.setAlter(12);
        String header = CsvSerializer.createHeader(Hamster.class);
        System.out.println(header);
        String csv = CsvSerializer.serialize(waldi);
        System.out.println(csv);

        System.out.println(CsvSerializer.createHeader(Person.class));

        String csvIn = "3;Horst;blau;5";
        Hamster horsti = CsvSerializer.deserialize(Hamster.class,csvIn);
        System.out.println(csvIn);
        System.out.println(horsti);
    }
    @Override
    public void doWork() {
        test2();
    }
}
