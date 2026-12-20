package net.kanth.producerconsumer;

import java.util.Queue;
import java.util.LinkedList;
public class ProducerConsumerP1 {

	private static int CAPACITY = 5;
	private static Queue<Integer> QUEUE = new LinkedList<>();
	
	public synchronized void producer(int add) throws InterruptedException {
		while(QUEUE.size() == CAPACITY) {
			System.out.println("Producer is stopping the production! "+QUEUE.size());
			wait();
		}
		QUEUE.add(add);
		System.out.println("Producer is notifying all the consumer ");
		notifyAll();
	}
	
	public synchronized void consumer() throws InterruptedException {
	
		while(QUEUE.isEmpty()) {
			System.out.println("QUEUE IS EMPTY CONSUMER HAS TO WAIT "+QUEUE.size());
			wait();
		}
		
		int value = QUEUE.poll();
		System.out.println("Consumed Value "+value);
		
		notifyAll();
	}
	
	
	public static void main(String[] args) {
		ProducerConsumerP1 p1 = new ProducerConsumerP1();
		
		Thread producer = new Thread(() ->{
			int value = 0;
			while(value != 100) {
				try {
					value++;
				p1.producer(value);
				}catch(Exception ex) { ex.printStackTrace(); }
			}
		});
		
		Thread consumer = new Thread(() ->{
			int value = 0;
			while(value != 100) {
				try {
				p1.consumer();
				}catch(Exception ex) { ex.printStackTrace(); }
			}
		});
		
		
		producer.start();
		consumer.start();
		try {
			producer.join();
			consumer.join();
		}catch(Exception ex) {  ex.printStackTrace(); }
		
		
	}
}
