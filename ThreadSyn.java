class Printer{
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
class Computer implements Runnable{
	Printer pob; 	String fileName; 	Thread tob;
	public Computer(Printer pob, String fileName) {
		this.pob=  pob;
		this.fileName = fileName; 
		tob = new Thread(this,"Syn");
		tob.start();
	}
	public void run() {
			pob.print(fileName);// use resources
	}
}
public class ThreadSyn {
	public static void main(String[] args) {
		Printer pob = new Printer();
		Computer c1 = new Computer(pob, "A.java");
		Computer c2 = new Computer(pob, "B.java");
		Computer c3 = new Computer(pob, "C.java");
		//Computer c4 = new Computer(pob, "D.java");
	}
}