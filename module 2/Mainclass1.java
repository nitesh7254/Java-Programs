class Delta{
	int val=10;
}
class Example extends Delta{
	int num=20;
}
class Mainclass1
{
	public static void main (String [] args)
	{
		
		Delta ref=new Example();
		System.out.println(ref.val);
		
		System.out.println("-----------------");
		Example ex=(Example)ref;
		System.out.println(ex.val);
		System.out.println(ex.num);
		
		
		
		 
	}
}