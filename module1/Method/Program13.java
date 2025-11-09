class Program13
{	
	static double addition (double n1, double n2)
	{
		double sum=n1+n2;
		return sum;
	}
	
	public static void main(String [] args)
	{
		double res=addition(12,13);
		System.out.println("result : "+res);
		
		System.out.println("result: "+addition(2.3,3.2));
		
		System.out.println("result : "+addition(2.3,10));
		System.out.println("result : "+addition(12, 4.5));
	}
}