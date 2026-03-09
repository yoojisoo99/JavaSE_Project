package mylab.bank.entity;

import java.util.ArrayList;
import java.util.List;

import mylab.bank.exception.AccountNotFoundException;
import mylab.bank.exception.InsufficientBalanceException;

public class Bank {
	private List<Account> accounts;
    private int nextAccountNumber;
    
    public Bank() {
    	this.accounts = new ArrayList<>();
        this.nextAccountNumber = 1000;
    }
    
    public String createSavingsAccount(String owner, double balance, double rate) {
    	String accNum = "AC" + nextAccountNumber++;
        SavingsAccount sa = new SavingsAccount(accNum, owner, balance, rate);
        accounts.add(sa);
        return accNum;
    }

    public String createCheckingAccount(String owner, double balance, double limit) {
    	String accNum = "AC" + nextAccountNumber++;
        CheckingAccount ca = new CheckingAccount(accNum, owner, balance, limit);
        accounts.add(ca);
        return accNum;
    }

    public Account findAccount(String accountNumber) throws AccountNotFoundException {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) return acc;
        }
        throw new AccountNotFoundException("계좌를 찾을 수 없습니다: " + accountNumber);
    }

    public void deposit(String accountNumber, double amount) throws AccountNotFoundException {
        findAccount(accountNumber).deposit(amount);
    }

    public void withdraw(String accountNumber, double amount) throws AccountNotFoundException, InsufficientBalanceException {
        findAccount(accountNumber).withdraw(amount);
    }

    public void transfer(String fromNum, String toNum, double amount) throws AccountNotFoundException, InsufficientBalanceException {
        Account from = findAccount(fromNum);
        Account to = findAccount(toNum);
        from.withdraw(amount);
        to.deposit(amount);
    }

    public void printAllAccounts() {
        for (Account acc : accounts) {
            System.out.println(acc);
        }
    }
}
