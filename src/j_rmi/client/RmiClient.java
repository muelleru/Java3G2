package j_rmi.client;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RmiClient {
    static void main() {
        try {
            Registry registry = LocateRegistry.getRegistry();

        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

}
