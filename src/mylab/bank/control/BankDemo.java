package mylab.bank.control;

import mylab.bank.entity.Account;
import mylab.bank.entity.Bank;
import mylab.bank.entity.SavingsAccount;

public class BankDemo {

	public static void main(String[] args) {
		Bank bank = new Bank();
		
		System.out.println("=== 계좌 생성 ===");
		String ac1000 = bank.createSavingsAccount("홍길동", 10000.0, 0.03);
        try { System.out.println("Saving(저축) 계좌가 생성되었습니다: " + bank.findAccount(ac1000)); } catch(Exception e){}
        
        String ac1001 = bank.createCheckingAccount("김철수", 20000.0, 5000.0);
        try { System.out.println("체킹 계좌가 생성되었습니다: " + bank.findAccount(ac1001)); } catch(Exception e){}
        
        String ac1002 = bank.createSavingsAccount("이영희", 30000.0, 0.02);
        try { System.out.println("저축 계좌가 생성되었습니다: " + bank.findAccount(ac1002)); } catch(Exception e){}
        
        System.out.println("\n=== 모든 계좌 목록 ===");
        bank.printAllAccounts();
        System.out.println("===================\n");
        
        System.out.println("=== 입금/출금 테스트 ===");
        try {
            bank.findAccount(ac1000).deposit(5000.0);
            bank.findAccount(ac1001).withdraw(3000.0);
        } catch (Exception e) { System.out.println(e.getMessage()); }

        System.out.println("\n=== 이자 적용 테스트 ===");
        try {
            Account acc = bank.findAccount(ac1000);
            if (acc instanceof SavingsAccount) ((SavingsAccount) acc).applyInterest();
        } catch (Exception e) { System.out.println(e.getMessage()); }

        System.out.println("\n=== 계좌 이체 테스트 ===");
        try {
            bank.transfer(ac1002, ac1001, 5000.0);
        } catch (Exception e) { System.out.println(e.getMessage()); }

        System.out.println("\n=== 모든 계좌 목록 ===");
        bank.printAllAccounts();
        System.out.println("===================\n");
        
        // 예외 테스트
        try {
            bank.findAccount(ac1001).withdraw(6000.0); // 한도 초과
        } catch (Exception e) { System.out.println("예외 발생: " + e.getMessage()); }

        try {
            bank.findAccount(ac1001).withdraw(6000.0); // 중복 테스트
        } catch (Exception e) { System.out.println("예외 발생: " + e.getMessage()); }

        try {
            bank.findAccount("AC9999"); // 존재하지 않는 계좌
        } catch (Exception e) { System.out.println("예외 발생: " + e.getMessage()); }
    
	}

}
