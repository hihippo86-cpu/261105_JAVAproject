package bank;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankController {

	List<Customer> list = new ArrayList<>();
	List<Customer> mybank = new ArrayList<>();

// 입금메서드
	public void deposit(Scanner scan) {
		System.out.println("===== 입금 =====");
		System.out.println("1. 우리은행");
		System.out.println("2. 신한은행");
		System.out.println("은행 선택 > ");
		int choice = scan.nextInt();

		String bank;

		if (choice == 1) {
			bank = "우리은행";
		} else if (choice == 2) {
			bank = "신한은행";
		} else {
			System.out.println("잘못된 선택입니다.");
			return;
		}

		System.out.println("입금 금액 > ");
		int money = scan.nextInt();

		if (money <= 0) {
			System.out.println("입금액은 0원보다 커야 합니다.");
			return;
		}

		for (Customer c : mybank) {
			if (c.getBankName().equals(bank)) {
				c.setBalance(c.getBalance() + money);
				break;
			}
		}

	}

// 출금메서드
	public void withdraw(Scanner scan) {
		System.out.println("===== 출금 =====");
		System.out.println("1. 우리은행");
		System.out.println("2. 신한은행");
		System.out.println("은행 선택 > ");
		int choice1 = scan.nextInt();

		String bank;

		if (choice1 == 1) {
			bank = "우리은행";
		} else if (choice1 == 2) {
			bank = "신한은행";
		} else {
			System.out.println("잘못된 선택입니다.");
			return;
		}

		System.out.println("출금 금액 > ");
		int money1 = scan.nextInt();

		if (money1 <= 0) {
			System.out.println("출금액은 0원보다 커야 합니다.");
			return;
		}

		for (Customer c : mybank) {

			if (c.getBankName().equals(bank)) {
				c.setBalance(c.getBalance() - money1);
				break;
			}
		}

	}

// 송금메서드
	public void transfer(Scanner scan) {
		System.out.println("===== 송금 =====");
		System.out.println("1. 우리은행");
		System.out.println("2. 신한은행");
		System.out.println("은행 선택 > ");
		int choice1 = scan.nextInt();

		String bank;

		if (choice1 == 1) {
			bank = "우리은행";
		} else if (choice1 == 2) {
			bank = "신한은행";
		} else {
			System.out.println("잘못된 선택입니다.");
			return;
		}

		System.out.println("송금 금액 > ");
		int money1 = scan.nextInt();

		if (money1 <= 0) {
			System.out.println("송금액은 0원보다 커야 합니다.");
			return;
		}

		for (Customer c : mybank) {
			if (c.getBankName().equals(bank)) {
				c.setBalance(c.getBalance() - money1);
				break;
			}
		}

	}

// 내역보는 프린트 메서드
	public void printAccount() {

		System.out.println("========계좌 목록========");
		for (Customer c : mybank) {
			System.out.println("은행명>" + c.getBankName());
			System.out.println("계좌번호>" + c.accountNumber);
			System.out.println("잔액>" + c.balance);
			System.out.println("=======================");

		}

	}

// 내역내보내는 저장 메서드
	public void saveFile() {

	}

	public void mybank() {

		// 우리은행
		list.add(new Customer("우리은행", "홍길동", "1001", 100000));
		list.add(new Customer("우리은행", "김미선", "1002", 200000));
		list.add(new Customer("우리은행", "이순신", "1003", 100000));

		// 신한은행
		list.add(new Customer("신한은행", "홍길동", "2001", 50000));
		list.add(new Customer("신한은행", "김미선", "2002", 100000));
		list.add(new Customer("신한은행", "이순신", "2003", 5000));

	}

	public void myname(Scanner scan) {

		System.out.println("이름을 입력하세요 > ");
		String name = scan.next();
		for (Customer c : list) {

			if (c.name.equals(name)) {
				mybank.add(c);
			}

		}

	}

}
