class UserThread implements Runnable {
	String tname;
	Thread t;

//constructor
	public UserThread(String tname) {
		t = new Thread(this, tname);
		this.tname = tname;
		System.out.println("child thread created: " + t);
		t.start(); // method
	}

//method
	@Override
	public void run() {
		try {
			for (int i = 1; i <= 5; i++) {
				System.out.println(this + " :" + i);
				Thread.sleep(2000);
			}
		} catch (InterruptedException e) {
			System.out.println(e);
		}
		System.out.println(this + " : TERMINATING!!!");
	}
}

public class Threads_imple_Thread {
	public static void main(String[] args) {
		UserThread t1 = new UserThread("A");
		UserThread t2 = new UserThread("B");
		UserThread t3 = new UserThread("C");

		try {

			// suspends main thread until child thread are terminated
			t1.t.join();
			t2.t.join();
			t3.t.join();
			// resumes main thread

		} catch (InterruptedException e) {
			System.out.println(e);
		}

		System.out.println("Main thread terminating..");

	}

}
