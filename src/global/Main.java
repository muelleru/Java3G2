package global;

import a_verschiedenes.defaults.Defaults;
import a_verschiedenes.initlist.InitList;
import a_verschiedenes.nonnull.NonNull;
import a_verschiedenes.optionaltest.OptionalTest;

import java.util.List;

public class Main {

    static void main() {
        List<Workable> workerlist = List.of(
                new Defaults(false),
                new NonNull(false),
                new OptionalTest(false),
                new InitList(true)
        );
        for(Workable worker : workerlist) {
            if(worker.getActive() == true) {
                worker.doWork();
            }
        }

    }

}
