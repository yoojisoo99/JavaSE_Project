package mylab.bank.entity;

import mylab.bank.exception.InsufficientBalanceException;

public class SavingsAccount extends Account {
	private double interestRate;
	
	public SavingsAccount(String accountNumber, String ownerName, double balance, double interestRate) {
        super(accountNumber, ownerName, balance);
        this.interestRate = interestRate;
    }
	
	public double getInterestRate() {
        return interestRate;
    }
	
	public void applyInterest() {
		double interestAmount = this.balance * interestRate;
		this.balance += interestAmount;
        System.out.printf("%.1f원이 입금되었습니다. 현재 잔액: %.1f원\n", interestAmount, this.balance);
        System.out.printf("이자 %.1f원이 적용되었습니다. 현재 잔액: %.1f원\n", interestAmount, this.balance);
    }

    @Override
    public String toString() {
    	return String.format("계좌번호: %s, 소유자: %s, 잔액: %.1f원, 이자율: %.1f%%", 
                getAccountNumber(), getOwnerName(), getBalance(), interestRate * 100);
    }

}
