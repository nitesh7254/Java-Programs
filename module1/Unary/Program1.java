class Program1
{
	public static void main(String[] args)
	{
		int a=0;
		int b=12;
		
		System.out.println(b=a++ + b++ - a++ - ++b);
		System.out.println(a=b-- + --b - b++ + --a);
		
		
	}
}