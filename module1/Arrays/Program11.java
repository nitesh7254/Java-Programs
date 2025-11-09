class Program11
{
	public static void main(String [] args)
	{
		double[] nums={5.9,5.8,5.8,5.9,5.7,5.5,5.6};
		double sum=0.0;
		for(int i=0; i<nums.length;i++)
		{
			
			sum=sum+nums[i];
		}
			double average=sum/nums.length;	
			System.out.println(" Average height : "+average);
			

	}
}