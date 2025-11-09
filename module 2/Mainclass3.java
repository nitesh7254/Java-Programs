class FacebookOld{
	void react(){
		System.out.println("Like");
	}
}
class FacebookNew extends FacebookOld{
	@Override
	void react(){
		super.react();
		System.out.println("Love");
		System.out.println("HaHa");
		System.out.println("Wow");
		
	}
}
public class Mainclass3{
	public static void main(String [] args){
		FacebookNew ref=new FacebookNew();
		ref.react();
	}
}