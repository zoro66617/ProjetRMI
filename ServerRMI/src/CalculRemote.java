import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CalculRemote extends UnicastRemoteObject implements IcalculRemote {
    protected CalculRemote() throws RemoteException{
        super();
    }
    @Override
    public Integer addition(Integer a, Integer b) throws RemoteException {
        return a + b;
    }
}
