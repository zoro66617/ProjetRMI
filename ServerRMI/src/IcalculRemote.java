import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IcalculRemote extends Remote {
    public Integer addition(Integer a, Integer b) throws RemoteException;
}
