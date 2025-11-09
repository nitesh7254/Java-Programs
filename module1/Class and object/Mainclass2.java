class Employe
{
	String name;
	double ctc;
	void work(){
		System.out.println(" Employe is the working the name is "+name);
	}
	void meeting()
	{
		System.out.println("Employe in meeting the ctc is "+ctc);
	}
	
}
public class Mainclass2
{
	public static void main(String[] args)
	{
		Employe e1=new Employe();
		e1.name="Rama";
		e1.ctc=7.5;
		e1.work();
		e1.meeting();
		System.out.println("------------------------");
		Employe e2=new Employe();
		e2.name="Krishna";
		e2.ctc=8.4;
		e2.work();
		e2.meeting();
	}
}
		