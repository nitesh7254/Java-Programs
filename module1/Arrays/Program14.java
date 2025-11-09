class Program14
{
	public static void main (String [] args)
	{
		int[]arr={21,22,20,23,24,22,25,27};
		int element=22;
		boolean flag= false;
		for (int i=0;i<arr.length;i++)
		{
			if(arr[i]==element)
			{
				System.out.println(element+"found at index "+i);
				flag=true;
				
			}
		}
		if(flag==false)
		{
			System.out.println(element+" not found in array");
			
		}
	}
}