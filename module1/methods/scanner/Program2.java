import java.util.Scanner;
class Program2
{
	public static void main(String args)
	{
	   Scanner read=new Scanner(System.in);
	   System.out.println("Enter number :");
	   int num=read.nextInt();
	   if (num%2==0)
	   {
		   System.out.println("Even number");
		   
	   }
	   else
	   {
		   System.out.println("odd number");
	   }
	}
}