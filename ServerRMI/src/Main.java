import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    try {

        LocateRegistry.createRegistry(1099);
        CalculRemote cr = new CalculRemote();
        System.out.println(cr.toString());

        Naming.rebind("rmi://localhost:1099/CPLX", cr);


    }catch (Exception e){

        e.printStackTrace();

    }
}
