package d_funcprog;

import data.Person;
import data.PersonenGenerator;
import global.Workable;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class FuncProg extends Workable {

    public FuncProg(boolean active) {
        super(active);
    }

    void test1() {
        List<Integer> li1 = new ArrayList<>(List.of(10, 20, 15, 5));
        Stream<Integer> stream1 = li1.stream();
        // filter(Predicate<T> pred)
        // Predicate:  f(T) => boolean
        // Stream<Integer> stream2 = stream1.filter( (x) -> x >= 10);
        Stream<Integer> stream2 = li1.stream().filter((x) -> x >= 10).limit(3);
        Stream<Integer> stream3 = li1.stream().filter(new Predicate<Integer>() {
            @Override
            public boolean test(Integer integer) {
                return integer <= 15;
            }
        });

        li1.add(12);
        li1.add(0, 11);
        li1.add(4, 29);

        // Verzögerte Ausführung:
        for (Integer elem : stream2.toList()) {
            System.out.println(elem);
        }
        System.out.println("*********************");
        stream3.forEach(System.out::println);

        // stream1.forEach( (x) -> System.out.println("stream1: " +x));

    }

    void test2_map() {
        record StadtInfo(String name, Character kuerzel, int laenge) {
        }
        ;

        List<String> li1 = new ArrayList<>(List.of("Hamburg", "Stuttgart", "München", "Berlin", "Karlsruhe"));

        var li2 = li1.stream().map((x) -> x.charAt(0)).toList();

        var li3 = li1.stream().map((x) -> Map.entry(x.charAt(0), x)).toList();
        Map<Character, String> m = new HashMap<>();
        li3.forEach(x -> m.put(x.getKey(), x.getValue()));

        System.out.println(li2); // [H, S, M, B, K]

        System.out.println(m); // Map mit Keys und Values
        System.out.println(m.get('S')); // Auf Value zugreifen

        var li4 = li1.stream().map(x -> new StadtInfo(x, x.charAt(0), x.length())).toList();
        System.out.println(li4);
        // Select  => map()
        // From    => stream()
        // Where   => filter()

    }

    void test3() {
        List<Person> pliste = PersonenGenerator.getInstance().createPersonen(1000000);
        // pliste.forEach(System.out::println);
        System.out.println("*** Geburt 2000 ***");
        pliste.stream().filter((p) -> p.getGeburt().getYear() == 2000).forEach(System.out::println);

        long count = pliste.stream().filter((p) -> p.getGeburt().getYear() == 2000).count();
        System.out.println("#Person [geburt=2000]" + count);

        System.out.println("*** Namensliste Müller ***");
        List<String> namensliste = pliste.stream().
                filter( p-> p.getNachname().equals("Müller")).
                map( p-> p.getNachname() + ", " + p.getVorname() ).toList();
        namensliste.forEach(System.out::println);

        System.out.println("*** Person mit höchstem Gehalt");
        // Comparator<T>   compare(T,T) => int
        Optional<Person> p = pliste.stream().max( (p1, p2) ->Double.compare(p1.getGehalt(),p2.getGehalt()) );
        if(p.isPresent()) {
            System.out.println(p.get());
            //Person{id=361, vorname='David', nachname='Helbach', geburt=2002-12-05, gehalt=9998.0, geschlecht=Männlich}
        }

        double maxG =  Collections.max(pliste.stream().map( p1 -> p1.getGehalt()).toList());
        System.out.println("MaxGehalt: " + maxG);

        Optional<Double> maxGehalt = pliste.stream().map( p1 -> p1.getGehalt()).max(Double::compare);
        if(maxGehalt.isPresent()) {
            System.out.println("MaxGehalt: " + maxGehalt.get());
        }

        // Optional[Person{id=62, vorname='Dirk', nachname='Wiese', geburt=1937-01-08, gehalt=9995.0, geschlecht=Männlich}]
        // java.util.Optional

        //System.out.println(p);
        //System.out.println(p.getClass().getName());

    }

    @Override
    public void doWork() {
        // test2_map();
        test3();
    }
}
