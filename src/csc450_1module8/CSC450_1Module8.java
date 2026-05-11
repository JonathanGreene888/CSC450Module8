package csc450_1module8;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Condition;


class Counter {
	private int counter = 0;
	private final Lock lock = new ReentrantLock();
	private final Condition gotToTen = lock.newCondition();
	private final Condition gotToZero = lock.newCondition();
	
	public void countUp() {
		lock.lock();
		try {
			while (counter < 20) {
				counter++;
				System.out.println("UP:" + counter);
			}
			// this handles larger systems so that the wrong thread doesn't get woken up and put back to sleep
			gotToTen.signalAll();
		} finally {
			// avoids deadlocks
			lock.unlock();
		}
	
	}
	
	public void countDown() {
		lock.lock();
		try {
			while (counter < 20) {
				gotToTen.await();
			}
			while (counter > 0) {
				counter--;
				System.out.println("Down:" + counter);
			}
			gotToZero.signalAll();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} 
		finally {
			lock.unlock();
		}
	
	}
}

public class CSC450_1Module8 {
	public static void main(String[] args) {
		
		// implement counter
		Counter counter = new Counter();
		
		// initialize threads
		Thread thread1 = new Thread(counter::countUp, "Thread 1");
		Thread thread2 = new Thread(counter::countDown, "Thread 2");
		
		thread1.start();
	
		 thread2.start();
	}
	
}
