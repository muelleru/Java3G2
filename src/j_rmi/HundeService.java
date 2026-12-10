package j_rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.Collection;
import java.util.List;

public interface HundeService extends Remote {

    Hund getHund(int id) throws RemoteException;
    Collection<Hund> getHunde() throws RemoteException;
    void updateHund(int id, Hund hund) throws RemoteException;
}
