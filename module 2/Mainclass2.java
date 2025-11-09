class Pattern{
	int a=100;
	
}
class child extends Pattern{
	int a=20;
	void display(){
		int a=30;
		System.out.println(a);
		System.out.println(this.a);
		System.out.println(super.a);
		
		
	}
}
public class Mainclass2{
	public static void main(String [] args){
		child c=new child();
		c.display();
	}
}