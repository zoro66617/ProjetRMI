import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    try {
        IcalculRemote stub= (IcalculRemote) Naming.lookup("rmi://127.0.0.1:1099/CPLX");

        System.out.println(stub.addition(20, 20));


    } catch (MalformedURLException e) {
        e.printStackTrace();
    }catch (RemoteException e) {

        e.printStackTrace();
    }catch (NotBoundException e) {

        e.printStackTrace();

    }


}
