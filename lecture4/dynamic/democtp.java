package dynamic;

public class democtp {
	void toPrint() {
		System.out.println("from print1");
	}
	void toPrint(int a, int b) {
		System.out.println("from print2 "+a+" "+b );
	}
	void toPrint(String a, int b) {
		System.out.println("from print3 "+a+" "+b );
	}
	public static void main(String[] args) {
		democtp d1= new democtp();
		d1.toPrint(); //this will be binded with print 1
		d1.toPrint(5,9);
		
	}
}
