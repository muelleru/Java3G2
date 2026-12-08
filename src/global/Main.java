package global;

import a_verschiedenes.defaults.Defaults;
import a_verschiedenes.nonnull.NonNull;

import java.util.List;

public class Main {

    static void main() {
        List<Workable> workerlist = List.of(
                new Defaults(false),
                new NonNull(true)
        );
        for(Workable worker : workerlist) {
            if(worker.getActive() == true) {
                worker.doWork();
            }
        }

    }

}
