package j_rmi.client;

import j_rmi.Hund;
import j_rmi.HundeService;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RmiClient {
    static void main() {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 4000);
            // service ist ein Remote-Object => identisch mit dem Server-Objekt
            HundeService  service = (HundeService) registry.lookup("MyService");

            Hund a = service.getHund(1); // Objekt-Clone abrufen
            System.out.println(a);

        } catch ( Exception e) {
            e.printStackTrace();
        }
    }

}
