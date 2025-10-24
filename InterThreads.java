class Shop {
	int pno = 0;
	boolean productExist = false;

	synchronized public void put(int pno) {
		try {
			if (productExist == true) { // Product is present in shop
				System.out.println("Producer wait()...");
				wait();
			}
			System.out.println("Producer resumed....");
		} catch (InterruptedException e) {
			System.out.println(e);
		}

		this.pno = pno;
		System.out.println("Produced : " + this.pno);
		productExist = true;
		System.out.println("consumer notify()...");
		notify(); // resumes Consumer
	}

	synchronized public void get() {
		try {
			if (productExist == false) { // Product is not present in shop
				System.out.println("Consumer wait()...");
				wait();
			}
			System.out.println("Consumer resumed....");
		} catch (InterruptedException e) {
			System.out.println(e);
		}

		System.out.println("Consumed : " + this.pno);
		this.pno = 0;
		productExist = false;
		System.out.println("producer notify()...");
		notify(); // resumes Producer
	}
}

class Producer implements Runnable {
	Thread tob;
	Shop sob;

	public Producer(Shop sob) {
		this.sob = sob;
		tob = new Thread(this, "Producer");
		tob.start();
	}

	public void run() {
		try {

			for (int pno = 1; pno <= 5; pno++) {
				sob.put(pno);
				Thread.sleep(2000);
			}

		} catch (InterruptedException e) {
			System.out.println(e);
		}
	}
}

class Consumer implements Runnable {
	Thread tob;
	Shop sob;

	public Consumer(Shop sob) {
		this.sob = sob;
		tob = new Thread(this, "Consumer");
		tob.start();
	}

	public void run() {
		try {

			for (int i = 1; i <= 5; i++) {
				sob.get();
				Thread.sleep(1000);
			}

		} catch (InterruptedException e) {
			System.out.println(e);
		}
	}
}

public class InterThreads {
	public static void main(String[] args) {
		Shop sob = new Shop();
		Producer p = new Producer(sob);
		Consumer c = new Consumer(sob);
	}
}