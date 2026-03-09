package mylab.bank.entity;

import mylab.bank.exception.InsufficientBalanceException;
import mylab.bank.exception.WithdrawalLimitExceededException;

public class CheckingAccount extends Account {
	private double withdrawalLimit;
	
	public CheckingAccount(String accountNumber, String ownerName, double balance, double withdrawalLimit) {
        super(accountNumber, ownerName, balance);
        this.withdrawalLimit = withdrawalLimit;
    }
	
	public double getWithdrawalLimit() {
        return withdrawalLimit;
    }
	
	@Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > withdrawalLimit) {
            throw new WithdrawalLimitExceededException("출금 한도 초과: " + withdrawalLimit);
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("잔액이 부족합니다.");
        }
        this.balance -= amount;
        System.out.printf("%.1f원이 출금되었습니다. 현재 잔액: %.1f원\n", amount, this.balance);
    }

    @Override
    public String toString() {
    	return String.format("계좌번호: %s, 소유자: %s, 잔액: %.1f원, 출금 한도: %.1f원", 
                getAccountNumber(), getOwnerName(), getBalance(), withdrawalLimit);
    }

}
