class LoginPage
{
	String username;
	String password;
	void login(){
		System.out.println("login with user name and password");
		
	}
	void createAccount()
	{
		System.out.println("Redirect to a sign up page");
	}
	void forgetPassword()
	{
		System.out.println("Password Recovery Option");
		
	}
}
public class Mainclass6{
	public static void main(String [] args)
	{
		Loginpage 11=new Loginpage();
		11.username="Kumar";
		11.username="Kumar123";
		11.login();
		System.out.println("------------------------------------------------");
		Loginpage 12=new Loginpage();
		12.username="Raja";
		12.forgetPassword();
		System.out.println("------------------------------------------------");
	    Loginpage 13=new Loginpage();
		13.createAccount();
		
	}
}