package net.kanth.rememberconcept;

//MTOL01
class Fruit{
	
	private int countA = 0;
	
	
	public synchronized void incrementA() {
		countA++;
	}


	public int getCountA() {
		return countA;
	}


	public void setCountA(int countA) {
		this.countA = countA;
	}
	
	
}
public class ObjectLevelLockingEx3 {
	public static void main(String[] args) throws InterruptedException {
		Fruit fruit = new Fruit();
		Fruit fruit2 = new Fruit();
		
		Thread t1 = new Thread(() -> {
			for (int i = 0; i < 10000; i++) {
				fruit.incrementA();
			}
		}, "T1");
		
		Thread t2 = new Thread(() -> {
			for (int i = 0; i < 10000; i++) {
				fruit2.incrementA();
			}
		}, "T2");
		
		 t1.start();
	        t2.start();

	        t1.join();
	        t2.join();

	        
	    System.out.println(fruit.getCountA());
	    System.out.println(fruit2.getCountA());
	}
	

}
