package net.kanth.rememberconcept;


class Govind{
	public int count = 0;

	public int getCount() {
		return count;
	}

	public synchronized void setCount(int count) {
		this.count ++;
	}
	
}
public class ObjectLevelLockingEx4 {
	public static void main(String[] args) {
		Govind g1 = new Govind();
		Govind g2 = new Govind();
		
		Thread t1 = new Thread(new Runnable() {
			@Override
			public void run() {
				for(int i=0;i<1000;i++) {
					g1.setCount(i);
					g2.setCount(i);
				}
			}
		});
		

		Thread t2 = new Thread(new Runnable() {
			@Override
			public void run() {
				for(int i=0;i<1000;i++) {
					g1.setCount(i);
					g2.setCount(i);
				}
			}
		});
		
		t1.start();
		t2.start();
		
		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {e.printStackTrace();}
		
		System.out.println("Count of g1: "+g1.getCount());
		System.out.println("Count of g2: "+g2.getCount());
		
		
		
	}
}
