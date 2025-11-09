class Mobile
{
	String model;
	double price;
	void call(){
		System.out.println("call in "+model);
	}
	void massage(){
		System.out. println("massage in  "+model+" is price is "+price);
		
	}
	
}
public class Mainclass3
{
	public static void main(String [] args)
	{
		Mobile m1=new Mobile();
		m1.model="Iphone17";
		m1.price=1.5;
		m1.call();
		m1.massage();
		System.out.println("---------------");
		Mobile m2=new Mobile();
		m2.model="Samsung s25 ultra";
		m2.price=1.4;
		m2.call();
		m2.massage();
		
	}
}