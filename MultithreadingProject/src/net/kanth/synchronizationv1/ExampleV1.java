package net.kanth.synchronizationv1;

class Subject{
	
	private int count = 0;
	
	public synchronized void doStudy(int count){
		this.count ++;
		
	}
	
	public int getCount() {
		return count;
	}
	
}


public class ExampleV1 {
	
	public static void main(String[] args) {
		
		Subject subject = new Subject();
		Thread thread1 = new Thread(new Runnable() {
			@Override
			public void run() {
				for(int i=1; i<=10000; i++) {
					subject.doStudy(i);	
				}
				
			}
		});
		
		Thread thread2 = new Thread(new Runnable() {
			@Override
			public void run() {
				for(int i=0; i<10000; i++) {
					subject.doStudy(i);	
				}
			}
		});
		
		
		thread1.start();
		thread2.start();
		try {
			thread1.join();
			thread2.join();
		} catch (InterruptedException e) { e.printStackTrace();   }
		
		System.out.println("Count: " + subject.getCount());
		
	}
	

}
