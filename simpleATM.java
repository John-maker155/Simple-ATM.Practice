import java.util.Scanner;

public class simpleATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int correctPin = 91550; 
        int enteredPin;
        int attempts = 0;
        int maxAttempts = 3;
        boolean authenticated = false; // Added missing variable
        double balance = 0.0; // Broke ass fucker!! LOL
        int choice = 0;

        // PIN LOGIN LOOP
        while (attempts < maxAttempts) {
            System.out.print("Enter PIN for user [HELMUXT] (Attempt " + attempts + "/3):");
            enteredPin = sc.nextInt();
            attempts++;

            if (enteredPin == correctPin) {
                System.out.println("Successful Login!\n");
                authenticated = true;
                break; 
            } else {
                if (attempts < maxAttempts) {
                    System.out.println("Invalid pin. Please try again.");
                } else {
                    System.out.println("Invalid pin. Account locked.");
                }
            }
        }

        // ATM MENU (Only runs if authenticated is true)
        if (authenticated) {
            do {
                System.out.println("\n=== ATM MENU ===");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Transfer");
                System.out.println("5. Exit");
                System.out.print("Choose: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("Your Balance is: " + balance);
                        break;
                    case 2:
                        System.out.print("Enter Amount to Deposit: ");
                        double deposit = sc.nextDouble();
                    if (deposit >= 1000001) {
                            System.out.println("The deposit is to big, Please 1000000 or less");
                        }else if (deposit >= 0){
                            balance += deposit;
                            System.out.println("Deposit Successful!");
                        }else{
                            System.out.println("Invalid Amount!");
                        }
                        break;
                    case 3:
                        System.out.print("Enter Amount to Withdraw: ");
                        double withdraw = sc.nextDouble();
                        if (withdraw > balance) {
                            System.out.println("Not enough Balance!");
                        } else if (withdraw > 0) {
                            balance -= withdraw;
                            System.out.println("Withdrawal Successful!");
                        } else {
                            System.out.println("Invalid Amount!");
                        }
                        break;
                    case 4:
                        System.out.println("1. Gcash 2. Landbank");
                        int transferOption = sc.nextInt();
                        if (transferOption == 1){
            System.out.println("[Via Gcash]Add an existing Account number");
            int gcashnum = sc.nextInt();
            System.out.print("Enter amount to Transfer:");
            double gcashtrans = sc.nextDouble();
            if (gcashtrans > balance){
              System.out.println("Not enough Balance, Please use Deposit!");
            }else if (balance >= gcashtrans){
              balance -= gcashtrans;
              System.out.println("Successful Transfer!");
            }else{
              System.out.println("Invalid Amount");
            }
          }else if (transferOption == 2){
             System.out.println("[Via Landbank]Add an existing Account number");
            int Landbanknum = sc.nextInt();
            System.out.print("Enter amount to Transfer:");
            double landbanktrans = sc.nextDouble();
            if (landbanktrans > balance){
              System.out.println("Not enough Balance, Please use Deposit!");
            }else if (balance >= landbanktrans){
              balance -= landbanktrans;
              System.out.println("Successful Transfer!");
            }else{
              System.out.println("Invalid Amount");
            }

          }
         break; 
                    case 5:
                        System.out.println("Thank you for using the ATM!");
                        break;
                    default:
                        System.out.println("Invalid Choice. Please try again.");
                }
            } while (choice != 5); // The loop continues until the user chooses 5
        }

        sc.close();
    }
}

