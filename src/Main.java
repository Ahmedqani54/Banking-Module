import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AtmOperationInterf op =new AtmOperations();
        int atmNumber=2022;
        int atmPin=2202;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to CNBC BANK: KASARANI");
        System.out.println("enter your atm number : ");
        int number =scanner.nextInt();
        System.out.println("enter pin : ");
        int pin=scanner.nextInt();
        if((atmNumber==number)&&(atmPin==pin)){
            while(true){
                System.out.println("1.View Available Balance\n2.Withdraw\n3.Deposit\n4.Ministatement\n5.Exit");
                System.out.println("enter option");
                int ch = scanner.nextInt();
                if(ch==1){
                    op.viewBalance();

                }else if(ch==2){
                    System.out.println("Enter withdraw amount");
                    double withdrawAmount=scanner.nextDouble();
                    op.withdrawAmount(withdrawAmount);
                } else if (ch==3) {
                    System.out.println("Enter deposit amount");
                    double depositAmount = scanner.nextDouble();
                    op.depositAmount(depositAmount);
                } else if (ch==4) {
                    op.viewMiniStatement();
                    
                } else if (ch==5) {
                    System.out.println("collect the ATM card from the slot");

                }else {
                    System.out.println("Please enter a valid Choice");
                }
            }
        }else {
            System.out.println("Incorrect Atm Number or pin");
        }


    }
}