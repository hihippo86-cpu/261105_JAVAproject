package bank;

import java.util.ArrayList;
import java.util.List;

public class Customer {

    String bankName;
    String name;
    String accountNumber;
    int balance;

    public Customer(String bankName, String name, String accountNumber, int balance) {
        this.bankName = bankName;
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;

}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}

	@Override
	public String toString() {
		return "Customer [bankName=" + bankName + ", name=" + name + ", accountNumber=" + accountNumber + ", balance="
				+ balance + "]";
	}
    
}
