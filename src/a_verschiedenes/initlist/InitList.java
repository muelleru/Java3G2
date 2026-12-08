package a_verschiedenes.initlist;

import global.Workable;

import java.util.*;

public class InitList extends Workable {

    public InitList(boolean active) {
        super(active);
    }
    void list01() {
        List<String> namen = List.of("Anton","Berta","Clara");
        // namen.add("Dora"); // Fehler namen ist immutable!!!
        List<String> namen2 = new ArrayList<>(List.of("Anton","Berta","Clara"));
        Vector<String> namen3 = new Vector<>(List.of("Anton","Berta","Clara"));
        // Collections.
        namen2.add("Dora"); // ArrayList
        System.out.println(namen2);
    }
    void set01() {
        // Keine doppelten Elemente
        Set<String> set1 = Set.of("A","B", "C", "D");
        Set<String> set2 = new HashSet<>(Set.of("A","B", "C", "D"));
        set2.add("A");
        Set<String> set3 = new HashSet<>(List.of("A","B","A","C","A","D"));
        System.out.println(set1);
        System.out.println(set2);
        System.out.println(set3);
    }
    void map01() {
        Map<Integer,String> m1 = new HashMap<>(Map.of(
                //K1,V1, K2,V2, K3,V3 ...
                1,"EINS",2,"ZWEI",3,"DREI",4,"VIER"
        ));
        System.out.println(m1.get(1));
        System.out.println(m1.get(3));
        System.out.println(m1);

        Map<Integer,String> m2 = new HashMap<>(
                Map.ofEntries(
                        Map.entry(1,"EINS"), // Key-Value-Pair
                        Map.entry(2,"ZWEI"),
                        Map.entry(3,"DREI"),
                        Map.entry(4,"VIER")
                )
        );
        m2.put(5,"FÜNF");
        System.out.println(m2);
        System.out.println(m2.getClass().getName());
        Map<Integer,String> m3 = Map.of(1,"1");      // java.util.HashMap
        System.out.println(m3.getClass().getName()); // java.util.ImmutableCollections$Map1

        Map<Long,String> m4 = Map.of(Long.valueOf(2),"2");      // java.util.HashMap
        System.out.println(m4.getClass().getName()); // java.util.ImmutableCollections$Map1

    }
    @Override
    public void doWork() {
        list01();
        set01();
        map01();
    }
}
