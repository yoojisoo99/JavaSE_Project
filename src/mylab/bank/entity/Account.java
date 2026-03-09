package mylab.bank.entity;

import mylab.bank.exception.InsufficientBalanceException;

public abstract class Account {
	private String accountNumber;
	private String ownerName;
	protected double balance;
	
	public Account(String accountNumber, String ownerName, double balance) {
		this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
	}
	
	public String getAccountNumber() {
		return accountNumber;
	}
	
	public String getOwnerName() {
		return ownerName;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void deposit(double amount) {
		this.balance += amount;
		System.out.printf("%.1f원이 입금되었습니다. 현재 잔액: %.1f원\n", amount, this.balance);
	}
	
	public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("잔액이 부족합니다.");
        }
        this.balance -= amount;
        System.out.printf("%.1f원이 출금되었습니다. 현재 잔액: %.1f원\n", amount, this.balance);
    }
	
	@Override
    public String toString() {
        return String.format("[계좌번호: %s, 예금주: %s, 잔액: %.1f]", accountNumber, ownerName, balance);
    }
}
