package a_verschiedenes.switches;

import global.Workable;

public class Switches extends Workable {
    public Switches(boolean active) {
        super(active);
    }

    // Record-Typ (Konstante (nicht veränderbare) Objekte)
    record Circle2(int id, double radius, String farbe) {}

    static class Circle {
        private int id;
        private double radius;
        private String farbe;
        public Circle(int id, double radius, String farbe) {
            this.id = id;
            this.radius = radius;
            this.farbe = farbe;
        }
    }
    void test3(Object obj) {
        switch(obj) {
            case Integer i when i > 10 -> System.out.println("INT > 10");
            case Integer i -> System.out.println(i + " IST EIN INTEGER");
            case Circle2(int id, double radius, String farbe)  -> {
                System.out.println("KREIS");
                System.out.println("Radius: " + radius);
            }
            case Circle c -> System.out.println("EIN KREIS " + c);
            default -> System.out.println("Unbekannter Typ");
        }
    }


    void test2(int zahl) {
        String ret;
        switch (zahl) {
            case 1 -> ret = "EINS";
            case 2 -> ret = "ZWEI";
            case 3 -> ret = "DREI";
            default -> ret = "";
        }
        System.out.println(ret);
        String ret2 = switch (zahl) {
            case 1 -> "EINS";
            case 2 -> "ZWEI";
            case 3 -> "DREI";
            case 4, 5 -> "VIER ODER FÜNF";
            case 6 -> {
                String r = "S";
                r+="E";
                r+="CHS";
                yield r;
            }
            default -> "";
        };
        System.out.println(ret2);
    }

    void test1(int zahl) {
        String ret;
        switch (zahl) {
            case 1:
                ret = "EINS";
                break;
            case 2:
                ret = "ZWEI";
                break;
            case 3:
            default:
                ret = "DREI";
                break;
        }
        System.out.println(ret);
    }

    Circle2 testrecord() {

        Circle2 c2 = new Circle2(1, 2.0,"grün");
        System.out.println(c2.farbe());
        // c2.radius = 3.0;
        return c2;
    }

    @Override
    public void doWork() {
        test3(20);
        test3(5);
        test3(new Circle2(1,10,"Gelb"));
        test3(new Circle(1,10,"Gelb"));
        //        for (int i = 0; i <= 7; i++) {
//            test2(i);
//        }
    }

}
