package net.kanth.rememberconcept;


//MTCL01
public class ClassLevelRemember {

	// In class-level locking, there is one monitor (the Class object’s),
	// so only one thread at a time can execute any synchronized static code guarded
	// by it. Other threads wait until it’s released.
	// It shows blocking, not a race condition. It proves that one class lock is shared by all synchronised static methods, even for unrelated variables.
	public static int countA = 0;
	public static int countB = 0;

	public synchronized static void incrementA() {
		System.out.println(
				Thread.currentThread().getName() + " ENTERED incrementA at " + System.currentTimeMillis() % 100000);
		countA++;
		sleep(2000);
		System.out.println(
				Thread.currentThread().getName() + " LEAVING incrementA at " + System.currentTimeMillis() % 100000);
	}

	public synchronized static void incrementB() {
		System.out.println(
				Thread.currentThread().getName() + " ENTERED incrementB at " + System.currentTimeMillis() % 100000);
		countB++;
		sleep(2000);
		System.out.println(
				Thread.currentThread().getName() + " LEAVING incrementB at " + System.currentTimeMillis() % 100000);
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

        t2.start();
        t1.start();

        t2.join();
        t1.join();

        System.out.println("A=" + countA + ", B=" + countB);
    }

}
