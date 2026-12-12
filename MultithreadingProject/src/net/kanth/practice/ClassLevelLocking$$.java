package net.kanth.practice;

public class ClassLevelLocking$$ {

	public static int countA = 0;
	public static int countB = 0;
	
	public static synchronized void incrementA() throws InterruptedException {
		System.out.println("Thread " + Thread.currentThread().getName() + " is executing incrementA()");
		countA++;
		Thread.sleep(2000);
	}
	
	public static synchronized void incrementB() throws InterruptedException {
		System.out.println("Thread " + Thread.currentThread().getName() + " is executing incrementB()");
		countB++;
		Thread.sleep(2000);
	}
	
	public static void main(String[] args) {
		
		Thread thread1 = new Thread(() -> {
			try {
				for(int i=0; i<2000; i++)
					incrementA();
				
			} catch (InterruptedException e) {e.printStackTrace();}
		}, "Thread-A");
		
		Thread thread2 = new Thread(() -> {
			try {
				for(int i=0; i<2000; i++)
					incrementB();
				
			} catch (InterruptedException e) {e.printStackTrace();}
		}, "Thread-B");
	
		
		thread1.start();
		thread2.start();
		
		try {
			thread1.join();
			thread2.join();
		} catch (InterruptedException e) {e.printStackTrace();}
		
		System.out.println("Count A: " + countA);
		System.out.println("Count B: " + countB);
		
	}
	
}
