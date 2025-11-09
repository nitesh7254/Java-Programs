class Bike
{
	int cc;
	double mileage;
	void drive()
	{
		System.out.println("Driving bike its cc "+cc);
		
	}
	void travel()
	{
		System.out.println("Travel in bike with mileage "+mileage);
		
	}
	
}
public class Mainclass4
{
	public static void main(String [] args)
	{
		Bike b1=new Bike();
		b1.cc=150;
		b1.mileage=45.0;
		b1.drive();
		b1.travel();
		System.out.println("---------------------------------------------");
		Bike b2=new Bike();
		b2.cc=350;
		b2.mileage=25.0;
		b2.drive();
		b2.travel();
		
	}
}