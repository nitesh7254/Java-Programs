class Test22
{
	public static void main(String [] args)
	{
		int n=1;
		 boolean res = isPrime(n);
		 if(false==true)
			 System.out.println("Prime number");
		 else 
			 System.out .println("not a prime number");
	}
	public  static boolean isPrime(int n)
	{
		int count=0;
		for(int i=1; i<=n;i++)
		{
			if(n%i==0)
				count++;
			
		}
		if(count==2)
			return false;
		else 
			return true;
	}
}