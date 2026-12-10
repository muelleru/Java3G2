package j_rmi.server;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RmiServer  {
    static void main() {
        try {
            Registry registry = LocateRegistry.createRegistry(4000);
            registry.bind("MyService", new HundeServiceImpl());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
