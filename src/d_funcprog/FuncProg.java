package d_funcprog;

import data.Geschlecht;
import data.Person;
import data.PersonenGenerator;
import global.Workable;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;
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
                filter(p -> p.getNachname().equals("Müller")).
                map(p -> p.getNachname() + ", " + p.getVorname()).toList();
        namensliste.forEach(System.out::println);

        System.out.println("*** Person mit höchstem Gehalt");
        // Comparator<T>   compare(T,T) => int
        Optional<Person> p = pliste.stream().max((p1, p2) -> Double.compare(p1.getGehalt(), p2.getGehalt()));
        if (p.isPresent()) {
            System.out.println(p.get());
            //Person{id=361, vorname='David', nachname='Helbach', geburt=2002-12-05, gehalt=9998.0, geschlecht=Männlich}
        }

        double maxG = Collections.max(pliste.stream().map(p1 -> p1.getGehalt()).toList());
        System.out.println("MaxGehalt: " + maxG);

        Optional<Double> maxGehalt = pliste.stream().map(p1 -> p1.getGehalt()).max(Double::compare);
        if (maxGehalt.isPresent()) {
            System.out.println("MaxGehalt: " + maxGehalt.get());
        }

        // Optional[Person{id=62, vorname='Dirk', nachname='Wiese', geburt=1937-01-08, gehalt=9995.0, geschlecht=Männlich}]
        // java.util.Optional

        //System.out.println(p);
        //System.out.println(p.getClass().getName());

    }

    void test4() {
        List<Person> pliste = PersonenGenerator.getInstance().createPersonen(100);

        boolean b1 = pliste.stream().allMatch(p -> p.getGehalt() > 2800);  // Wahr für alle
        System.out.println("Alle haben ein Gehalt > 2800: " + b1);
        System.out.println("MinGehalt: " + pliste.stream().map(p->p.getGehalt()).min(Double::compareTo).get());

        boolean b2 = pliste.stream().anyMatch(p -> p.getGeschlecht() == Geschlecht.Divers);  // Wahr für ein Objekt
        System.out.println("Es gibt eine Person mit Geschlecht Divers: " + b2);

        System.out.println("SORTIERT NACH NACHNAME");
        var sortedplist = pliste.stream().sorted( (p1,p2) -> p1.getNachname().compareTo(p2.getNachname())).toList();
        sortedplist.forEach(System.out::println);

        System.out.println("*** SUMME GEHALT *** ");
        // x => SUMME y => Ein Element der Liste
        var reduced = pliste.stream().map( p->p.getGehalt()).reduce( (x,y)-> x+=y );
        if(reduced.isPresent()) {
            System.out.println("SUMME GEHALT: " + reduced.get());
        }

        double sum = 0;
        for(var gehalt : pliste.stream().map( p->p.getGehalt()).toList()) {
            sum +=gehalt;
        }
        System.out.println("SUMME GEHALT: " + sum);

//        var reduced2 = pliste.stream().map( p->p.getNachname()).reduce( (x,y)->  x += y +", " );
//        if(reduced2.isPresent()) {
//            System.out.println("Namen: " + reduced2.get());
//        }
    }

    void test5() {

        List<Person> pliste = PersonenGenerator.getInstance().createPersonen(1000);

        // Anzahl Personen pro Nachname
        var groupNachnamen = pliste.stream().collect(Collectors.groupingBy( p->p.getNachname()));
        // Map<String,List<Person>>


        Map<String,Integer> counter = new HashMap<>();
        for(Person x : pliste) {
            if(!counter.containsKey(x.getNachname())) {
                counter.put(x.getNachname(),1);
            } else {
                counter.replace(x.getNachname(),1+counter.get(x.getNachname()));
            }
        }

        for(var kw : groupNachnamen.entrySet()) {
            System.out.println(kw.getKey() + " : " + kw.getValue().size() + " <-> " + counter.get(kw.getKey()));
            //  System.out.println("Personen: " +kw.getValue());
        }


    }

    void test6() {
        record Data(String vn, String nn, int geb) {};
        List<Person> pliste = PersonenGenerator.getInstance().createPersonen(20);
        var newlist = pliste.stream().map( p-> new Data(p.getVorname(),p.getNachname(),p.getGeburt().getYear()));
        newlist.forEach(System.out::println);
        /*
        Data[vn=Hildegard, nn=Hahn, geb=1946]
        Data[vn=Konrad, nn=Seidel, geb=2000]
        Data[vn=Emil, nn=Koch, geb=1938]
        Data[vn=Marco, nn=Vogt, geb=1967]
        Data[vn=Irene, nn=Müller, geb=1968]
        Data[vn=Carolin, nn=Dipfele, geb=1944]
         */

        var nocheineliste = pliste.stream().map( p-> new Object() {
            String vorname = p.getVorname();
            String nachname = p.getNachname();
            int geburtsjahr = p.getGeburt().getYear();
        }  ).toList();
        nocheineliste.forEach( x -> System.out.println(x.vorname +" " + x.nachname + " (" + x.geburtsjahr + ")"));
        //_funcprog.FuncProg$2@816f27d
        /*
        Lydia König (1950)
        Kurt Ludwig (1979)
        Marie Wolf (1957)
        Fabian Seidel (1967)
        Lilli Peters (1955)
        Edgar Beck (1933)
         */

    }

    @Override
    public void doWork() {
        // test2_map();
        test6();
    }
}
