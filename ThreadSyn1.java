class Printer1{
	  synchronized public  void print(String fileName) {
		try {
			for(int i=1; i<=5; i++) {
			System.out.println("Printing " + fileName +" Line: " + i );
				Thread.sleep(1000);
			}
		}catch(InterruptedException e) {
			System.out.println(e);
		}
	}
}
class Computer1 implements Runnable{
	Printer pob; 	String fileName; 	Thread tob;
	public Computer1(Printer pob, String fileName) {
		this.pob=  pob;
		this.fileName = fileName; 
		tob = new Thread(this,"Syn");
		tob.start();
	}
	public void run() {
		synchronized(pob) {
			pob.print(fileName);
	    }
	}
}
public class ThreadSyn1 {
	public static void main(String[] args) {
		Printer pob = new Printer();
		Computer1 c1 = new Computer1(pob, "A.java");
		Computer1 c2 = new Computer1(pob, "B.java");
		Computer1 c3 = new Computer1(pob, "C.java");
		//Computer1 c4 = new Computer(pob, "D.java");
	}
}