class Program17
{
	static boolean findPerfectNumber(int num)
	{
		int a=1;
		int count=0;
		while(a<=num/2)
		{
			if(num%a==0)
			{
				count++;
				
			}
			a++;
		}
		if(count==1)
		{
			return true;
		}
		else{
			return false;
		}
	}
	public static void main(String [] args)
	{
		for(int x=1;x<100;x++)
		{
			boolean status= findPerfectNumber(x);
			if(status==true)
			{
				System.out.println(x);
			}
		}
	}
}