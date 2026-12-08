package a_verschiedenes.typeinference;

import global.Workable;

import java.util.ArrayList;
import java.util.function.Consumer;

public class TypeInference extends Workable {

    public TypeInference(boolean active) {
        super(active);
    }

    @Override
    public void doWork() {
        var x = 20;
        // x = "20";
        var y = "ABCDEF";
        var l1 = new ArrayList<>();
        l1.add(10); //add(Object)
        l1.add("10");
        ArrayList<String> l2 = new ArrayList<>();
        l2.add("10"); // add(String)

        var l3 = new ArrayList<String>();
        l3.add("20");

        // Keine Typ-Ableitung bei Lambda-Ausdrücken
        // var l4 = () -> 42;
        // Consumer<String or ???>
        Consumer<String> l5 = (p)-> System.out.println(p);
        // Ableitung nach rechts

        // Typ von s1 leitet sich aus l3 her
        for(var s1 : l3) {

        }



    }
}
