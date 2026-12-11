package dynamic;

public class rtpb {
	public static void main(String[] args) {
		char a[]= {'a','b','c'};
		byte b[] = {97,98,99};
		String s1="Hello";  //scp
		//String s2= new String(a);  //heap
		String s3= new String(b);  //heap
		String s4= new String("hello"); //heap
		String s5="hello";             //scp
		//String s6= new String("hello");  //heap
		System.out.println(s3+" "+s4);
		System.out.println(s3.equals(s4));
		String s7=s1;
		System.out.println(s1==s7);
		System.out.println(s1.equals(s7));
		s1="helloindia";
		System.out.println(s1);
		s7="bye";
		String s8=s5+"bye";  //hello bye in the scp
		System.out.println("hello"+1+2+3);  //hello123
		System.out.println(1+2+3+"hello");  //6hello
		System.out.println(1+2+"hello"+3);  //3hello3
		System.out.println(1+"hello"+2+3);  //1hello23
		System.out.println(+1+2+3+"hello");  //6hello
		
		
		StringBuffer sb1= new StringBuffer("hello");
		StringBuffer sb2= new StringBuffer("bye");
		StringBuffer sb3=sb1.append(" india");
		StringBuffer sb4= new StringBuffer("hello");
		System.out.println(sb1.equals(sb4));
		System.out.println(sb1==sb3);
		System.out.println(sb1);
		System.out.println(sb3);
		
		System.out.println(".....................");
		
		StringBuilder sbb1=new StringBuilder("hello");
		StringBuilder sbb2==sbb1.append(" india");
		System.out.println(sbb1==sbb2);
		System.out.println(sbb1);
		System.out.println(sbb2);
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
