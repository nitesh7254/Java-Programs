 class Program5

{
	public static  void  main(String[] args)
	{
		String str="Developer";
		System.out.println(str.lastIndexOf('p'));
		System.out.println(str.lastIndexOf('o'));
		System.out.println(str.lastIndexOf('m'));
		int x=str.indexOf('e');
		int y=str.indexOf('e',x-1);
		int z=str.indexOf('e',y-1);
		System.out .println(x);
		System.out .println(y);
		System.out .println(z);
		
	}
}