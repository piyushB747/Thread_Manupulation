package net.kanth.rememberconcept;

class Fruit$ {
    private int countA = 0;

    public void incrementA() {      // no synchronized
        countA++;
    }

    public int getCountA() {
        return countA;
    }
}
public class MTOLRACE1 {
	public static void main(String[] args) throws InterruptedException {
		Fruit$ fruit = new Fruit$();   // ONE object shared by both threads

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) fruit.incrementA();
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) fruit.incrementA();
        });

        t1.start(); t2.start();
        t1.join();  t2.join();

        System.out.println(fruit.getCountA());   // expected 20000, usually less
    }
}
