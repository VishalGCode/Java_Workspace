//cosntructor overloading in java
public class Sum {
int a,b,c,d;
float f1,f2,f3,f4;
float sum;

//constructor is used to intialize the object of class and it has same name as class name and it does not have return type
//Constructor overloading in terms of number of parameterss
Sum(int a, int b){
    sum=a+b;
    this.prn1();
}
Sum(int a, int b, int c){
    this(a,b);
    sum= a+b+c;
    this.prn1();
}

Sum(int a , int b, int c, int d){
    //like Sum(a,b,c) //this() constructor
    this(a,b,c);    //comstrctor call must be the first statement in constructor
    sum=a+b+c+d;
}

//Constructor overloading in terms of data types of parameters
Sum(int a, float f1){
    sum=(long)(a+f1);
}
void prn(){
    System.out.println("sum of numebrs is"+sum);
}


}
