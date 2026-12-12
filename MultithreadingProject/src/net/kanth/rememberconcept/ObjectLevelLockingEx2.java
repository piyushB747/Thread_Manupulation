package net.kanth.rememberconcept;
//MTOL02
public class ObjectLevelLockingEx2 {
//static methods have no object to lock on, so we create lockA and lockB just to use as locks.
//The methods are static, so there is no this. Without a lock object, your only choices would be:
	public static int countA = 0;
	public static int countB = 0;
	private static final Object lockA = new Object();
	private static final Object lockB = new Object();
	static long start;

	public static void incrementA() {
		synchronized (lockA) {
			log("ENTERED incrementA");
			countA++;
			sleep(2000);
			log("LEAVING incrementA");
		}
	}

	public static void incrementB() {
		synchronized (lockB) {
			log("ENTERED incrementB");
			countB++;
			sleep(2000);
			log("LEAVING incrementB");
		}
	}

	private static void log(String msg) {
		System.out.println(
				"[" + (System.currentTimeMillis() - start) + " ms] " + Thread.currentThread().getName() + " " + msg);
	}

	private static void sleep(long ms) {
		try {
			Thread.sleep(ms);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	 public static void main(String[] args) throws InterruptedException {
	        Thread t1 = new Thread(() -> incrementA(), "T1");
	        Thread t2 = new Thread(() -> incrementB(), "T2");

	        start = System.currentTimeMillis();
	        t1.start();
	        t2.start();

	        t1.join();
	        t2.join();

	        System.out.println("A=" + countA + ", B=" + countB);
	        System.out.println("Total time: " + (System.currentTimeMillis() - start) + " ms");
	    }

}
