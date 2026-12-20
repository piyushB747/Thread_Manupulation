package net.kanth.producerconsumer;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;	
import java.util.concurrent.locks.ReentrantLock;

public class ProducerConsumerRetrnatLock {
	private Queue<Integer> HOLDER = new LinkedList<>();
	private static final int CAPACITY = 5;
	private final Lock lock = new ReentrantLock();
	private final Condition capFull = lock.newCondition();
	private final Condition capEmpty = lock.newCondition();
	
	private void producer(int value) {
		lock.lock();
		try {
			while(HOLDER.size() >= CAPACITY) {
				System.out.println("Queue is full, waiting for consumer to consume");
				capFull.await();
			}
			HOLDER.offer(value);
			System.out.println("Produced Value: " + value);
			capEmpty.signal();
		}
		catch(InterruptedException e) {
			e.printStackTrace();
		}
		finally {
			lock.unlock();
		}
	}
	
	private void consumer() {
		lock.lock();
		try {
			while(HOLDER.isEmpty()) {
				System.out.println("Queue is empty, waiting for producer to produce");
				capEmpty.await();
			}
			int value = HOLDER.poll();
			System.out.println("Consumed Value: " + value);
			capFull.signal();
		}
		catch(InterruptedException e) {
			e.printStackTrace();
		}
		finally {
			lock.unlock();
		}
	}
	
	
	public static void main(String[] args) {
		ProducerConsumerRetrnatLock pc = new ProducerConsumerRetrnatLock();
		
		Thread producerThread = new Thread(() -> {
			for(int i = 1; i <= 10; i++) {
				pc.producer(i);
				try {
					Thread.sleep(100); // Simulate some delay
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		
		Thread consumerThread = new Thread(() -> {
			for(int i = 1; i <= 10; i++) {
				pc.consumer();
				try {
					Thread.sleep(150); // Simulate some delay
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		
		producerThread.start();
		consumerThread.start();
		
		
		try {
			producerThread.join();
			consumerThread.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
}
