package c_lambdas;

import global.Workable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class Lambdas extends Workable {

    @FunctionalInterface
    interface Action {
        void exec();
    }

    interface MyConsumer<T> {
        void exec(T param);
    }


    public Lambdas(boolean active) {
        super(active);
    }

    @Override
    public void doWork() {
        Action a = () -> {
            System.out.println("TEST ACTION");
        };
        a.exec(); // Ausführen

        // p1 ist String
        MyConsumer<String> b = (p1) -> System.out.println("***" + p1 + "***");
        b.exec("ABCDE");

        // p1 ist Integer
        MyConsumer<Integer> c = (p1) -> System.out.println("***" + p1 + "***");
        c.exec(42);

        Consumer<Integer> d;
        Predicate<Integer> p1 = (x) -> x == 10; //

        ArrayList<String> liste = new ArrayList<>(List.of("Anton", "Bodo", "Karl-August", "Ole"));
        sort(liste, (s1, s2) -> {
            if (s1.length() > s2.length())
                return -1;
            else if (s1.length() < s2.length())
                return 1;
            else
                return 0;
        });

        // sort(liste,new LengthComparer());

        // sort(liste,String::compareTo);

//        liste.sort((s1,s2) -> {
//            if(s1.length()>s2.length())
//                return 1;
//            else if(s1.length() < s2.length())
//                return -1;
//            else
//                return 0;});
        //System.out.println(liste);
        int ii = 42; // Vars dürfen nicht im Lambda verändert werden ...
        System.out.println("***********");

        liste.forEach((x) -> System.out.println("ELEM: " + ii + x));
        System.out.println("***********");
        liste.removeIf((x) -> x.equals("Ole"));
        liste.forEach(System.out::println);

    }

    static class LengthComparer implements MyComparator<String> {
        @Override
        public int compare(String s1, String s2) {
            if (s1.length() > s2.length())
                return -1;
            else if (s1.length() < s2.length())
                return 1;
            else
                return 0;
        }

    }

    @FunctionalInterface
    interface MyComparator<T> {
        int compare(T a, T b);
    }

    // generische Methode
    public <T> void sort(List<T> l1, MyComparator<T> comp) {
        for (int i = 0; i < l1.size() - 1; i++) {
            for (int j = i; j < l1.size(); j++) {
                // Vergleiche l1[i] mit l1[j]
                //T elem1 = l1.get(i);
                //T elem2 = l1.get(j);
                if (comp.compare(l1.get(i), l1.get(j)) == -1) {
                    // tausche ...
                    T tmp = l1.get(i);
                    l1.set(i, l1.get(j));
                    l1.set(j, tmp);
                }
            }
        }

    }


}
