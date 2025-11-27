import java.util.*;
import accounts.BankAccount;
import accounts.impl.SBIAccount;
import accounts.impl.HDFCAccount;


public class Main{
    public static void main(String[] args){


        SBIAccount.rateOfInterest = 7;

        HDFCAccount.rateOfInterest = 8;

        BankAccount account = new SBIAccount(1000, "1234", "prasad");

        System.out.println(account.accountNumber());


        System.out.println("balance is : " + account.checkBalance("12354"));

        System.out.println(account.changePassword("1234", "12345"));

        System.out.println("balance is : " + account.addMoney(100000));

        System.out.println(("The Avaliable Balance is : " + account.withdrawMoney(5000, "12345")));

        System.out.println(("The Avaliable Balance is : " + account.withdrawMoney(5000, "1245")));

    }
}