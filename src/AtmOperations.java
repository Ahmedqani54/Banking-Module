import java.util.HashMap;
import java.util.Map;

public class AtmOperations implements AtmOperationInterf{
    ATM atm = new ATM();
    Map<Double,String> ministatement =new HashMap<>();
    @Override
    public void viewBalance() {
        System.out.println("Available Balance is: "+atm.getBalance());

    }

    @Override
    public void withdrawAmount(double withdrawAmount) {
        if(withdrawAmount<=atm.getBalance()){
            ministatement.put(withdrawAmount,"Amount Withdrawn");
            System.out.println(withdrawAmount + " collect the Amount");
            atm.setBalance(atm.getBalance()-withdrawAmount);
            viewBalance();
        }else {
            System.out.println("insufficient Balance in your account");
        }

    }

    @Override
    public void depositAmount(double depositAmount) {
        ministatement.put(depositAmount,"Amount deposited");
        System.out.println(depositAmount+ " deposited");
        atm.setBalance(atm.getBalance()+depositAmount);
        viewBalance();

    }

    @Override
    public void viewMiniStatement() {
        for(Map.Entry<Double,String> m:ministatement.entrySet()){
            System.out.println(m.getKey()+ " "+ m.getValue());
        }

    }
}
