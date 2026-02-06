package aplication;

import model.entities.Account;
import model.exceptions.DomainException;

import java.util.Scanner;

public class Program {
    public static void main(String[] args){
        Scanner t = new Scanner(System.in);
        try{

            System.out.println("Enter the data account: ");
            System.out.print("Number: ");
            int numberAccount = t.nextInt();
            t.nextLine();
            System.out.print("Holder: ");
            String holder = t.nextLine();
            System.out.print("Initial balance: ");
            double balance = t.nextDouble();
            System.out.print("Withdraw limit: ");
            double withdrawLimit = t.nextDouble();
            Account acc = new Account(numberAccount,holder,balance,withdrawLimit);

            System.out.print("Enter amount for withdraw: ");
            double withdraw = t.nextDouble();
            acc.withdraw(withdraw);
            System.out.printf("Balance: R$ %.2f",acc.getBalance());
        }
        catch (DomainException e){
            System.out.println(e.getMessage());
        }
        catch (RuntimeException e){
            System.out.println("Unexpected error");
        }

    }
}
