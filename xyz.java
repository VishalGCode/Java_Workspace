public class Employee {
    int Eid;
    String Ename;
    String Eadd;
    long Eph;
    long Esalary;
    void toWOrk(){
        System.out.println("to work");
    }
}

public class Teacher extends Employee{
    
    void toWOrk(){
        System.out.println("to work");
    }
}

public class Gardner extends Employee{
    
    void toWOrk(){
        System.out.println("to work");
    }
}

public class Starter{
    public static void main(String[] args){
        Employee e=new Employee();
        System.out.println(e.Ename);
        e.toWork();

        Teacher t1=new Teacher();
        System.out.println(t1.Ename);

        Gardner g1=new Gardner();
        System.out.println(g1.Ename);
    }
}