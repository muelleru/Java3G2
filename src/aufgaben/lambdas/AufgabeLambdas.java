package aufgaben.lambdas;

import global.Workable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AufgabeLambdas extends Workable {

    public AufgabeLambdas(boolean active) {
        super(active);
    }

    /*Legen Sie ein neues Consolen-Projekt an, definieren Sie ein Feld von
    Delegates, initialisieren Sie es mit den Funktionen sin, cos, tan und
    geben Sie eine Wertetabelle von 0 .. 2*Pi in der Form
    x sin(x) cos(x) tan(x)
    in 0.1 Schritten aus (rufen Sie dazu die Funktionen im Feld auf)*/

    interface DoubleFunc {
        double exec(double p);
    }

    interface IntOperator {
        int f(int am, int b);
    }

    public void afg1() {
        IntOperator add = (a, b) -> a + b;
        IntOperator sub = (a, b) -> a - b;
        Map<String, IntOperator> ops = new HashMap<>(Map.of(
                "+", add,
                "-", sub,
                "*", (a, b) -> a * b,
                "/", (a, b) -> a / b
        ));

        System.out.println();
        System.out.println(ops.get("+").f(10, 20));
        System.out.println(add.f(20,30));

    }

    public void afg2() {
        DoubleFunc array[] = new DoubleFunc[4];
        array[0] = (x) -> x; // Ident-Funktion
        array[1] = (x) -> Math.sin(x);
        array[2] = Math::cos;
        array[3] = Math::tan;

        Map<String, DoubleFunc> funcMap = new HashMap<>(Map.of(
                "sin", Math::sin,
                "cos", Math::cos,
                "quad", x -> x * x,
                "add1", x -> x + 1
        ));
        double res = funcMap.get("add1").exec(10);

        ArrayList<DoubleFunc> list = new ArrayList<>();
        list.add((x) -> x);
        list.add(Math::sin);
        DoubleFunc mysinus = (x) -> Math.sin(x);
        System.out.println("Sin(0): " + array[1].exec(0));
        System.out.println("Cos(0): " + array[2].exec(0));
        System.out.println("************************");
        double x = 0.0;
        while (x <= 2 * Math.PI) {
            for (int i = 0; i < array.length; i++) {
                System.out.printf("| %10.2f ", array[i].exec(x));
            }
            System.out.println("|");
            x += 0.1;
        }

    }

    interface Double3 {
        double f(double a, double b, double c);
    }
    interface Tester {
        boolean test(int a, int val, int b);
    }
    public void afg3() {
        Double3 f1 = (x,y,z) -> x*y+z;
        Double res = f1.f(3,4,5);

        Tester t1 = (a,v,b) -> a <= v && v <= b;
        boolean ok = t1.test(10,20,30);
    }

    @Override
    public void doWork() {
        afg2();
    }

}
