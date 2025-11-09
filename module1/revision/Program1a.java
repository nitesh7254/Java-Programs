class Program1a
{
	public static void main(String[] args )
	{
		int n=5;
       int num=1;
		//char ch='A';
		for(int i=1; i<=n; i++)
		{
			for(int j=1;j<=i;j++)
			{

				System.out.print(num+" ");
				 num++;
				//ch++;
			}
			System.out.println();
			//num++;
			//ch='A';
		}
	}
}