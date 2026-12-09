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

    interface ITier {}

    class Tier implements ITier{
        @Override
        public String toString() {
            return "Tier";
        }
    }
    class Hund extends Tier {
        @Override
        public String toString() {
            return "Hund";
        }
    }
    class Katze extends Tier {
        public String toString() {
            return "Katze";
        }
    }

    void addTier(List<? extends Tier>tierliste, Tier t) {
        // tierliste könnte Liste von Hund oder Liste von Katze sein
        // t könnte Hund oder Katze sein

        // tierliste.add(t);
    }

    // Kontravarianz
    void addHund(List<? super Hund> tierliste, Hund t) {
        // tierliste : List<Hund> oder List<Tier>
        // t : Hund
        tierliste.add(t);
    }

    // Kovarianz
    void printTiere(List<? extends Tier> tierliste) {
        System.out.println("**** TIERE ****");
        for (Tier t : tierliste) {
            System.out.println("Tier: " + t);
        }
    }

    void test3() {
        List<Hund> hundeliste = new ArrayList<>(List.of(new Hund()));
        hundeliste.add(new Hund());
        hundeliste.add(new Hund());
        // hundeliste.add(new Tier());
        // hundeliste.add(new Katze());
        printTiere(hundeliste);
        addHund(hundeliste, new Hund());

        List<Tier> tierliste = new ArrayList<>();
        tierliste.add(new Hund());
        tierliste.add(new Tier());
        tierliste.add(new Katze());
        printTiere(tierliste);
        addHund(tierliste,new Hund());
    }
    @Override
    public void doWork() {
        test3();
    }

}
