package f_enums;

import global.Workable;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class EnumsTest extends Workable {

    enum Farbe { Gruen, Rot, Blau, Gelb, Schwarz, Weiss}
    enum Color { Gruen(0,255,0), Rot(255,0,0), Blau(0,0,255),
        Gelb(0,255,255), Hellblau(128,128,255),
        Schwarz(0,0,0), Weiss(255,255,255);
        private int red;
        private int green;
        private int blue;
        Color(int r, int g, int b) {
         red = r;
         green=g;
         blue=b;
        }
        @Override
        public String toString() {
            return "%s (%02x %02x %02x)".formatted(super.toString(),red,green,blue) ;
        }
    }
    public void test1() {
        Farbe f1 = Farbe.Blau;
        System.out.println(f1);
        Color c1 = Color.Blau;
        System.out.println(c1);
        Class meta = Color.class;
        System.out.println("SUPER von Color: " + meta.getSuperclass().getName());
        System.out.println("SUPER von Super von Color: " + meta.getSuperclass().getSuperclass().getName());

        Color c2 = Enum.valueOf(Color.class,"Weiss");
        Color c3 = Color.valueOf("Gruen");

        System.out.println(c2);

        System.out.println("**** ITERATION ****");
        for(Color c : Color.values()) {
            System.out.println(c);
            System.out.println(c.ordinal() + " : " + c.name());
            switch (c) {
                case Blau -> System.out.println("B");
                case Gruen -> {
                }
                case Rot -> System.out.println("R");
                case Gelb -> {
                }
                case Schwarz -> {
                }
                case Weiss -> {
                }
                default -> System.out.println("Blubbbb");
            }
        }


    }
    void test2() {
        Map<Color, String> maps = new HashMap<>();
        maps.put(Color.Blau,"Wasser");
        maps.put(Color.Weiss,"Schnee");
        maps.put(Color.Rot,"Feuer");

        EnumMap<Color,String> enumMap2 = new EnumMap<>(Color.class);
        EnumMap<Color,String> enumMap = new EnumMap<>(maps);
        for(Color c : enumMap.keySet()) {
            System.out.println(c + " => " +enumMap.get(c));
        }
    }

    public EnumsTest(boolean active) {
        super(active);
    }

    @Override
    public void doWork() {
        test2();
    }

}
