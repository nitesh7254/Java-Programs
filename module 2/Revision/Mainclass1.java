class Engine{
	void power(){
		System.out.println("Executing Power().....");
	}
}
class Driver{
	void drive(){
		System.out.println("Driver is Driving");
	}
}
class Car{
	Engine eng=new Engine();
	Driver dr;
	Car(Driver dr){
		this.dr=dr;
	}
}
public class Mainclass1{
	public static void main(String [] args){
         Driver dri=new Driver();
		Car c=new Car(dri);
		c.eng.power();
		c.dr.drive();
	}
}