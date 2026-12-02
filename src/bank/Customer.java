package bank;

import java.util.Objects;

public class Customer {

	private String Cname;
	private String BankCP;
	private int AccountNum;
	private int AccountBA;
	
	
	public Customer() {	
	}
	
	public Customer(int AccountNum) {	
		
		this.AccountNum = AccountNum;
	}

	public Customer(String BankCP , String Cname
			,int AccountNUm, int AccountBA) {
		this.Cname = Cname;
		this.BankCP = BankCP;
		this.AccountNum = AccountNUm;
		this.AccountBA = AccountBA;
	}
	
	

	public String getCname() {
		return Cname;
	}

	public void setCname(String cname) {
		Cname = cname;
	}

	public String getBankCP() {
		return BankCP;
	}

	public void setBankCP(String bankCP) {
		BankCP = bankCP;
	}

	public int getAccountNum() {
		return AccountNum;
	}

	public void setAccountNum(int accountNum) {
		AccountNum = accountNum;
	}

	public int getAccountBA() {
		return AccountBA;
	}

	public void setAccountBA(int accountBA) {
		AccountBA = accountBA;
	}

	@Override
	public String toString() {
		return "Customer [Cname=" + Cname + ", BankCP=" + BankCP + ", AccountNum=" + AccountNum + ", AccountBA="
				+ AccountBA + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(AccountNum));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Customer other = (Customer) obj;
		return AccountNum == other.AccountNum;
	}
	
	
	
	
}
