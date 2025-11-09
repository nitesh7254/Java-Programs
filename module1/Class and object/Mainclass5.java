class Account
{
	long accNum;
	double accBal;
	void withdraw(double amt){
		accBal=accBal-amt;
		System.out.println("Withdrawal from account "+accNum+" sucess");
		System.out.println("Available balance "+accBal);
	}
	void deposite(double amt){
		accBal=accBal+amt;
		System.out.println("Deposite to account "+accNum+"success");
		System.out.println("Avialable balance "+accBal);
	}
}
public class Mainclass5{
	public static void main(String [] args)
	{
		Account a1=new Account();
		a1.accNum=95518304323334l;
		a1.accBal=10000.0;
		a1.withdraw(2000.0);
		a1.deposite(500.0);
		System.out.println("------------------------------------------");
		
		Account a2=new Account();
		a2.accNum=9973774323334l;
		a2.accBal=15000.0;
		a2.withdraw(3000.0);
		a2.deposite(1500.0);
	}
	
}
