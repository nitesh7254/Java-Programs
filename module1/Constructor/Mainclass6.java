class Employee
{
	int eid;
	int ctc;
	Employee(int arg1, int arg2)
	{
		eid=arg1;
		ctc=arg2;
	}
}
public class Mainclass6
{
	public static void main(String [] args)
	{
		Employee e1=new Employee(101,5.7);
		System.out.println("EID :"+e1.eid+"CTC : "+e1.ctc);
		Employee e2=new Employee(102,6.5);
		System.out.println("EID :"+e2.eid+"CTC : "+e2.ctc);
		
	}
}