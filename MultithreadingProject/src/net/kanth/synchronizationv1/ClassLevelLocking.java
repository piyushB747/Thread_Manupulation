package net.kanth.synchronizationv1;

public class ClassLevelLocking {

	public static int countA = 0;

	public static int countB = 0;

	public static synchronized void incrementA() {
		System.out.println("Incrementing A "+Thread.currentThread().getName());
		countA++;
	}

	public static synchronized void incrementB() {
		System.out.println("Incrementing B "+Thread.currentThread().getName());
		countB++;
	}

	public static void main(String[] args) {

		Runnable r1 = (()->{
			for(int i = 0; i < 10; i++) {
				incrementA();
			}
		});
		Runnable r2 = (()->{
			for(int i = 0; i < 10; i++) {
				incrementB();
			}
		});
		
		Thread t1 = new Thread(r1);
		Thread t2 = new Thread(r2);
		
		t1.start();
		t2.start();
		
		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {e.printStackTrace(); }
		System.out.println("Count A: "+countA);
		System.out.println("Count B: "+countB);
		

	}

}
