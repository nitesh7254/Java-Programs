class program10
{
	static int test( )
	{
	   return 25;
	}
	
	public static void main(String [] args)
	
	{
	   int val=test();
	   System.out.println("Returned value is "+ val);
	   System.out.println("Returned value "+ test());
	}
}