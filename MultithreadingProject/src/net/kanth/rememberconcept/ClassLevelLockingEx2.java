package net.kanth.rememberconcept;


//MTCL02
public class ClassLevelLockingEx2 {
	
	public static int countA = 0;
	
	public synchronized static void incrementA() {
			System.out.println("Incrementing A "+Thread.currentThread().getName());
			countA++;
	}

	
	
	public static void main(String[] args) {
		
		Thread t1 = new Thread(()->{
				for(int i = 0; i < 10; i++) {
					incrementA();
				}
		});
		

		Thread t2 = new Thread(()->{
				for(int i = 0; i < 10; i++) {
					incrementA();
				}
		});
		
		
		t1.start();
		t2.start();
		
		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {e.printStackTrace(); }
		
		System.out.println("Count A: "+countA);
		
		
	}

}
