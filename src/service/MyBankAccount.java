package service;
import model.BankAccount;

public class MyBankAccount {

    public static void main(String[] args) {

        BankAccount pedro = new BankAccount("Pedro", 1500, 1);
        BankAccount john = new BankAccount("John", 500, 2);

        pedro.transfer(john, 500);

        pedro.displayAccountInfo();
        john.displayAccountInfo();

    


    }

}
