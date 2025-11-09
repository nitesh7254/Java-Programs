class Program5
{
	public static void main(String [] args)
	{
		int n=4;
		int count=0;
		int i=2;
		while(true)
		{
		if(isPrimeno(i))
		{	
	      System.out.println(i);
		  count++;
		  if(count==n)
			  break;
		  }
		  i++;
		}
	}
		public static boolean isPrimeno(int n)
		{
		 while(n<=1)
			 return false;
		for(int i=2; i<=n/2;i++)
		{
			if(n%i==0)
				return false;
			
		}
		return true;
		}
	
}