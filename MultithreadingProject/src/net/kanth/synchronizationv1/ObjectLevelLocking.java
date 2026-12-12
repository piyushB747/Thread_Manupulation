package net.kanth.synchronizationv1;

public class ObjectLevelLocking {

	public int countA = 0;
	
	public synchronized void incrementA() {
		System.out.println("Incrementing  "+Thread.currentThread().getName());
		countA++;
	}

	
	public static void main(String[] args) {
		ObjectLevelLocking objA = new ObjectLevelLocking();
		ObjectLevelLocking objB = new ObjectLevelLocking();
		Thread t1 = new Thread(()->{
			for(int i = 0; i < 10; i++) {
				objA.incrementA();
			}
		});
		
		Thread t2 = new Thread(()->{
			for(int i = 0; i < 10; i++) {
				objB.incrementA();
			}
		});
		t1.start();
		t2.start();
		
		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {e.printStackTrace(); }
		System.out.println("Count A: "+objA.countA);
		System.out.println("Count B: "+objB.countA);
		
		
	}

}
