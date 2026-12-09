package d_funcprog;

import global.Workable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class FuncProg extends Workable {

    public FuncProg(boolean active) {
        super(active);
    }
    void test1() {
        List<Integer> li1 = new ArrayList<>(List.of(10,20,15,5));
        Stream<Integer> stream1 = li1.stream();
        // filter(Predicate<T> pred)
        // Predicate:  f(T) => boolean
        // Stream<Integer> stream2 = stream1.filter( (x) -> x >= 10);
        Stream<Integer> stream2 = li1.stream().filter( (x) -> x >= 10).limit(3);
        Stream<Integer> stream3 = li1.stream().filter(new Predicate<Integer>() {
            @Override
            public boolean test(Integer integer) {
                return integer<=15;
            }
        });

        li1.add(12);
        li1.add(0,11);
        li1.add(4,29);

        // Verzögerte Ausführung:
        for(Integer elem : stream2.toList()) {
            System.out.println(elem);
        }
        System.out.println("*********************");
        stream3.forEach(System.out::println);

       // stream1.forEach( (x) -> System.out.println("stream1: " +x));

    }
    void test2_map() {
        record StadtInfo(String name, Character kuerzel, int laenge) {};

        List<String> li1 = new ArrayList<>(List.of("Hamburg","Stuttgart","München","Berlin","Karlsruhe"));

        var li2 = li1.stream().map( (x) -> x.charAt(0) ).toList();

        var li3 = li1.stream().map( (x) -> Map.entry(x.charAt(0),x) ).toList();
        Map<Character, String > m = new HashMap<>();
        li3.forEach( x -> m.put(x.getKey(),x.getValue()));

        System.out.println(li2); // [H, S, M, B, K]

        System.out.println(m); // Map mit Keys und Values
        System.out.println(m.get('S')); // Auf Value zugreifen

        var li4 = li1.stream().map( x -> new StadtInfo(x,x.charAt(0),x.length()) ).toList();
        System.out.println(li4);
        // Select  => map()
        // From    => stream()
        // Where   => filter()

    }

    @Override
    public void doWork() {
        test2_map();
    }
}
