package j_rmi.server;

import j_rmi.Hund;
import j_rmi.HundeService;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.*;

public class HundeServiceImpl extends UnicastRemoteObject implements HundeService {
    private Map<Integer, Hund> hundeListe;

    public HundeServiceImpl() throws RemoteException {
        hundeListe = new HashMap<Integer, Hund>(Map.of(
                1, new Hund(1,"Waldi","Dackel"),
                2, new Hund(2,"Anton","Schäferhund"),
                3, new Hund(3,"Bello","Rottweiler")
                ));
    }

    @Override
    public Hund getHund(int id) throws RemoteException {
        if(hundeListe.containsKey(id)) {
            return hundeListe.get(id);
        } else {
            // NoSuchElement?
            throw new RemoteException("Hund " + id + " existiert nicht!");
        }
    }

    @Override
    public Collection<Hund> getHunde() throws RemoteException {
        // return new ArrayList<>(hundeListe.values());
        return  hundeListe.values();
    }

    @Override
    public void updateHund(int id, Hund hund) throws RemoteException {
        if(hundeListe.containsKey(id)) {
            hundeListe.put(id,hund);
            hund.setId(id);
        } else {
            throw new RemoteException("Hund " + id + " existiert nicht!");
        }
    }

}
