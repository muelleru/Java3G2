package a_verschiedenes.instanceoftest;

import global.Workable;

public class InstanceOfTest extends Workable {
    interface ITier {
        void schreien();
    }

    static class Tier implements ITier {
        @Override
        public void schreien() {
            System.out.println("Blubbbb");
        }
    }

    static class Hund extends Tier {
        @Override
        public void schreien() {
            System.out.println("WUFFFF");
        }

        public void fressen() {
            System.out.println("MAMPFFFFF");
        }
    }

    public InstanceOfTest(boolean active) {
        super(active);
    }

    @Override
    public void doWork() {

        ITier t1 = new Tier();
        ITier t2 = new Hund();

        //t2.fressen();
        if( t2 instanceof Hund) {
            ((Hund)t2).fressen();
        }
        if( t2 instanceof Hund) {
            Hund tmp = ((Hund)t2); // Zwei Zeiger auf ein Objekt
            tmp.fressen();
            tmp.fressen();
        }
        // Neue Variante
        if(t2 instanceof Hund tmp) {
            tmp.fressen();
        }
        // IF TIME == 12:10 THEN
        //      PAUSE BIS 13:00
        // END IF

    }


}
