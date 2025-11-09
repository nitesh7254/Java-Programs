class Laptop{
	String wallpaper="Alia.jpg";
}
public class Mainclass101
{
	public static void main(String [] args)
	{
		Laptop l1=new Laptop();
		Laptop l2=l1;
		System.out.println(l1.wallpaper);
		System.out.println(l2.wallpaper);
		System.out.println("----------------");
		
		l1.wallpaper="Kiara.jpg";
		System.out.println(l1.wallpaper);
		System.out.println(l2.wallpaper);
		
		
		
	}
}