package a_verschiedenes.switches;

import global.Workable;

public class Switches extends Workable {
    public Switches(boolean active) {
        super(active);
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

    @Override
    public void doWork() {
        for (int i = 0; i <= 7; i++) {
            test2(i);
        }
    }

}
