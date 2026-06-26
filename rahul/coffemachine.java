

class BoilWater extends Thread{
	public void run() {
		System.out.println("Boiling water");
	}
}
class HeatMilk extends Thread{
	public void run() {
		System.out.println("Heating Milk");
	}
}
class GrindCoffee extends Thread {
	public void run() {
		
   System.out.println("Grinding Coffee");
	}
}
public class CoffeeMachine {

	public static void main(String[] args) throws InterruptedException{
	System.out.println("Boiling water....");
	Thread.sleep(3000);
	System.out.println("Heating Milk....");
	Thread.sleep(3000);
	System.out.println("Grinding Coffee Beans....");
	Thread.sleep(3000);
	System.out.println("Coffee is Ready");
	Thread.sleep(3000);
	

	}

}