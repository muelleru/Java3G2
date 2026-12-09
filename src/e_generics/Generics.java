package e_generics;

import global.Workable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Generics extends Workable {
    public Generics(boolean active) {
        super(active);
    }

    // Generische Methode
    public <T> void printList(String header, List<T> list) {
        System.out.println("*** " + header + " ***");
        for (T elem : list) {
            if (elem instanceof String) {
                System.out.println("\"" + elem + "\"");
            } else {
                System.out.println(elem);
            }
        }
        System.out.println("**************");
    }

    void test1() {
        List<String> l1 = new ArrayList<>(List.of("A", "B", "C"));
        List<Integer> l2 = new ArrayList<>(List.of(1, 2, 3, 4));
        List<Object> l3 = new ArrayList<>(List.of(1, "1", 2, "2"));

        printList("Strings", l1);
        printList("Integers", l2);
        printList("Objects", l3);

    }

    void test2() {
        Optional<Integer> x = Optional.empty();
        x = Optional.of(10);
        if (x.isPresent()) {
            System.out.println(x.get());
        }
        MyOptional<Integer> y = MyOptional.empty();
        y = MyOptional.of(10);
        if (y.isPresent()) {
            System.out.println(y.get());
        }
    }

    @Override
    public void doWork() {
        test1();
        test2();

    }

}
