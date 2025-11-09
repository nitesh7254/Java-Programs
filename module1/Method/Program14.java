class Program14
{
	static int square(int num)
	{
		int result=num*num;
		return result;
	}
	public static void main(String[] args)
	{
		for(int i=1;i<=5;i++)
		{
			System.out.println(i+" square is : "+square(i));
		}
	}
}