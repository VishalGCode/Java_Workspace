package Inter;

public class Test {
	public void m2(int i) {
		System.out.println("From Method Reference: "+i);
	}
	public static void main(String[] args) {
		Inter f= I->System.out.println("From Lambda Expreseioin: "+I);
		f.m1(10);
		Test t=new Test();
		Inter i1=t::m2;
		i1.m1(20);
	}
}
