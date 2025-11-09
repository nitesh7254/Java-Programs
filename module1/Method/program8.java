class program8
{
	static void substraction(int x, int y )
	{
		int sub=x-y;
	   System.out.println(x+" - "+y+" = "+sub);
	}
	static void addition( int a, int b)
	{
		int sum=a+b;
		System.out .println(a+" + "+b+" = "+sum);
	}
	static void multiple(int c, int d)
	 
	{
		int mul=c*d;
		System.out .println(c+" * "+d+" = "+mul);
	}
	public static void main(String [] args)
	
	{
	   addition(12,13);
	   substraction(15,9);
	   multiple(12,2);
	}
}