class Program11
{
	public static void main(String [] args)
	{
		int age=20;
		
		if (age<=3)
		{
			System.out.println("Free");
			
		}
		else if(age>3 && age<=10)
		{
			System.out.println("half ticket");
		}
		else if(age>10 && age<=60)
		{
			System.out.println("full ticket");
			
		}
		else{
			System.out.println("consesion ticket");
			
		}
		
	}
}