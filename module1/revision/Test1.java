class Test1
{
	public static void main(String [] args)
	{
		for(int i=1; i<=500; i++)
		{
		long val=findFactorial(i);
		System.out.println(i+" Factorial is :"+val);
		}
	}
	
	static long findFactorial(long a)
	{
		long fact=1;
		while(a>1)
		{
		fact=fact*a;
			a--;
		}
		return fact;
	}
}