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



    }


}
