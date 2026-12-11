pacakage constructorDemo;
// publicclass DefaultConstructor {
//     public static void main(String[] args) {
//         System.ot.println("Hello");
//     }
// }

public class DefaultConstructor {
    int a=5;
    flaot f=5.0f;
    DefaultConstructorDemo(int a, float f){
        System.out.println("from user defined constructor"+this.a+" "+this.f);
        a=a1;f=f1;
    }
    void prn1(){
        System.out.println("from DefaultConstructorDemo prn() method"+this.a);
        prn2();  //this.prn() this is also correct but this is optional because compiler will automatically add this. in front of method name if there is no local variable with same name as method name.
    }          
    void prn2(){
        System.out.println("from DefaultConstructorDemo prn2() method"+f);
    }
}

