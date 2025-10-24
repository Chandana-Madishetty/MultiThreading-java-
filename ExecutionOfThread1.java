public class ExecutionOfThread1 {
	public static void main(String[] args) {
		System.out.println("Main Thread started...");
		// getting main thread object
		Thread t = Thread.currentThread();
		System.out.println("Main thread= " + t);
		t.setName("APEX");
		t.setPriority(9);
		System.out.println("After change main thread= " + t);
		System.out.println("Thread Life Cycles..");
		try {
			for (int i = 1; i <= 5; i++) {
				System.out.println("Running...: " + i);
				System.out.println("Suspending... ");
				Thread.sleep(2000); // throws checked excpection: InterruptedException
				System.out.println("Resumed...");
				System.out.println("-".repeat(40));
			}

		} catch (InterruptedException e) {
			System.out.println(e);
		}
		System.out.println("Main Thread terminating..");

	}

}
