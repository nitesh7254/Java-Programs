class Armstrong
{
  public static void main(String [] args)	
  {
	  int n=153;
	  if(isArmStrong(n))
	   System.out .println(n+" is ArmStrong number");
   else
	   System.out .println(n+"  not ArmStrong number");
	   
  }
  public static boolean isArmStrong(int n)
  {
      int sum=0; int temp=n;
	  int cd=countDigit(n);
	  while(n>0)
	  {
		  int rem=n%10;
		 int pow= power(rem,cd);
		 sum=sum+pow;
		 n=n/10;
		  
	  }
	  return sum==temp;
		  
  }
  public static int power(int n, int p)
  {
	  int pow=1;
	  for(int i=1; i<=p;i++)
	  {
		  pow=pow*n;
		  
	  }
	  return pow;
  }
  public static int countDigit(int n)
  {
   
	  int count=0;
	  int rem=0;
	  while(n>0)
	  {
		  rem=n%10;
	     count++;
		  n=n/10;
      }
      return count;
  }
}