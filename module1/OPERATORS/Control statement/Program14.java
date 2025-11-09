class Program14
{
	public static void main(String [] args)
	{
		double accBal=10000.0;
		int amt=30000;
		if (amt<=accBal)
		{
			if(amt%100==0)
			{
			System.out.println("withdrawal succesful");
			
			}
			else
			{
				System.out.println("Invalid  denomination");
				
			}
			
		}
		else
		{
			System.out.println("Insufficient balance");
			
		}
	}
}