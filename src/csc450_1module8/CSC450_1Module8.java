package csc450_1module8;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Counter {
	private int counter = 0;
	private final Lock lock = new ReentrantLock();
	
	public void countUp() {
		lock.lock();
		try {
			while (counter < 20) {
				counter++;
				System.out.println("UP:" + counter);
			}
		} finally {
			// avoids deadlocks
			lock.unlock();
		}
	
	}
	
	public void countDown() {
		lock.lock();
		try {
			while (counter > 0) {
				counter--;
				System.out.println("Down:" + counter);
			}
		} finally {
			lock.unlock();
		}
	
	}
}

public class CSC450_1Module8 {
	public static void main(String[] args) {
		Counter counter = new Counter(); // implement counter
		
		// initialize threads
		Thread thread1 = new Thread(counter::countUp, "Thread 1");
		Thread thread2 = new Thread(counter::countDown, "Thread 2");
		
		thread1.start();
		try {
			thread1.join();
		} catch  (InterruptedException e) {
			e.printStackTrace();
		}
		 thread2.start();
	}
	
}
