package net.kanth.producerconsumer;


import java.util.Queue;
import java.util.LinkedList;
public class ProducerConsumerV3 {

	private static final int CAPACITY = 5;
	private Queue<Integer> HOLDER = new LinkedList<>();
	
	public synchronized void producer(int value) throws InterruptedException{
		while(HOLDER.size() == CAPACITY) {
			System.out.println("PRODUCER => Holder is full! Please wait!");
			wait();
		}
		HOLDER.add(value);
		notifyAll();
	}
	
	public synchronized void consumer() throws InterruptedException{
		while(HOLDER.isEmpty()) {
			System.out.println("CONSUMER => Holder is Empty! Please wait!");
			wait();
		}
		int value = HOLDER.poll();
		System.out.println("Poll value is "+value);
		notifyAll();
	}
	

	public static void main(String[] args) {
		ProducerConsumerV3 prodCons = new ProducerConsumerV3();
		Thread producer = new Thread(() -> {
			int value = 0;
			while(value != 20) {
				try {
					prodCons.producer(value);	
				}catch(Exception ex) {  ex.printStackTrace(); }
				value++;
			}
			
		});
		
		Thread consumer = new Thread(() -> {
			int value = 0;
			while(value != 20) {
				try {
					prodCons.consumer();	
				}catch(Exception ex) {  ex.printStackTrace(); }
				value++;
			}
			
		});
		
		producer.start();
		consumer.start();
	}

}
