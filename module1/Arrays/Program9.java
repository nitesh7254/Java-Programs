class Program9
{
	public static void main(String [] args)
	{
		int[] arr={15,16,14,12,17,13};
		int sum=0;
		for(int i=0; i<arr.length;i++)
		{
			if(arr[i]%2==0)
			sum=sum+arr[i];
		}
					
			System.out.println("Array sum is : "+sum);
			

	}
}