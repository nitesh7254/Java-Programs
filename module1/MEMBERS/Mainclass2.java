class sample
{
	static int x=45;
	static double y=7.3;
	static void play()
	{
	   System .out.println("Executing play()....");
		
	}
	static void help()
	{
		System .out.println("Executing help()....");
	}
	
}
public class Mainclass2
{
public static \
 void main(String[] args)
{
	System .out.println(sample.x);
	System .out.println(sample.y);
	sample.play();
	sample.help();
}
}