class Reverse
{
	public static void main(String [] args)
	{
		int n=143;
		System.out.println(reverse(n));
		
	}
	public static int reverse(int n)
	{
		int rev=0;
		while(n>0)
		{
		int res=n%10;
		 rev=rev*10+res;
		
		 n=n/10; 
		}
		return rev;
	}
}