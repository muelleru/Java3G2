package a_verschiedenes.optionaltest;

import global.Workable;

import java.util.Optional;

public class OptionalTest extends Workable {

    public OptionalTest(boolean active) {
        super(active);
    }
    void test1() {
        Optional<Integer> zahl = Optional.empty();
        // System.out.println(zahl.get());
        if(zahl.isPresent()) {
            System.out.println("Zahl: " + zahl.get());
        } else {
            System.out.println("Zahl: LEER");
        }

        zahl = Optional.of(20);
        if(! zahl.isEmpty()) {
            System.out.println(zahl);
            System.out.println(zahl.get());
        }

    }
    @Override
    public void doWork() {
    test1();
    }
}
