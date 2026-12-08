package a_verschiedenes.defaults;

import global.Workable;
import java.util.List;

public class Defaults extends Workable {
    public Defaults(boolean active) {
        super(active);
    }
    @Override
    public void doWork() {
          Tier.test();
          Tier t = new Hund();
          t.info();
          // List.of(1,2,3);
    }

}
