package global;

import a_verschiedenes.defaults.Defaults;

import java.util.List;

public class Main {

    static void main() {
        List<Workable> workerlist = List.of(
                new Defaults(true)
        );
        for(Workable worker : workerlist) {
            if(worker.getActive() == true) {
                worker.doWork();
            }
        }

    }

}
