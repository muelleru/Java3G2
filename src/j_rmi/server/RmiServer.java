package j_rmi.server;

import java.io.IOException;
import java.net.Socket;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.RMIClientSocketFactory;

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
