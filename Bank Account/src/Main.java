import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
  ATM myatm=new ATM(1000);
  Scanner sc=new Scanner(System.in);

  int Choice;
  do {
      System.out.println("Welcome to the ATM System");
      System.out.println("1. check account");
      System.out.println("2. Deposit Money");
      System.out.println("3. Withdraw Money");
      System.out.println("4. To leave");
      System.out.println("Please enter your choice :");
      Choice = sc.nextInt();
      switch(Choice) {

          case 1:
              myatm.checksole();
              break;
              case 2:
                  System.out.println("Enter amount to deposit");
                  int amount=sc.nextInt();
                  myatm.deposit(amount);
                  break;
                  case 3:

                      System.out.println("Enter amount to withdraw");
                      int amount2=sc.nextInt();
                      myatm.withdraw(amount2);
                      case 4:
                      System.out.println("thanks for using Bank Account");
                      break;
                      default:
                          System.out.println("Invalid choice");


      }

      }while (Choice != 4);




    }
}