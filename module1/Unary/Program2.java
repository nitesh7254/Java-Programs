class Program2
{
	public static void main(String[] args)
	{
		int x=20;
		int y=19;
		int z=31;
		
		System.out.println(x=x++ + ++y + z++);
		System.out.println(y=y++ + ++y + ++z);
		System.out.println(z=z++ + ++z + x++);
		
	}
}	