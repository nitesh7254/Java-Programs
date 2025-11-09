class Beta
{
	char p='B';
	boolean q=true;
	void disp()
	{
		System.out .println("Executing play()..");
		
	}
	void push()
	{
		System.out .println("Executing help()..");
		
	}
}
public class Mainclass6
{
    public static void main(String []args)	
	{
		Beta ref= new Beta();
		System.out.println(ref.p);
		System.out.println(ref.q);
		 ref.disp();
		 ref.push();
	}
}
