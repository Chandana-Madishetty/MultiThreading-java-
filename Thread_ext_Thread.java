class UserThread1 extends Thread {
	String tname;
//constructor
	public UserThread1(String tname) {
		super(tname); // calling super class
		this.tname = tname;
		System.out.println("child thread created: " + this);
		start(); //method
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

public class Thread_ext_Thread {
	public static void main(String[] args) {
		UserThread1 t1 = new UserThread1("A");
		UserThread1 t2 = new UserThread1("B");
		UserThread1 t3 = new UserThread1("C");

		try {

			// suspends main thread until child thread are terminated
			t1.join();
			t2.join();
			t3.join();
			// resumes main thread

		} catch (InterruptedException e) {
			System.out.println(e);
		}

		System.out.println("Main thread terminating..");

	}

}