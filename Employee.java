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

    void toTeach(){
        System.out.println(Ename+" is doing teaching job");
    }
}

public class Gardner extends Employee{
    
    void toWOrk(){
        System.out.println("to work");
    }
    void toplant(){
        System.out.println(Ename+" is planting trees");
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

        t1.toWOrk4();
        g1.toPlant();
    }
}

public class PhysicsTeacher extends Teacher{
    PhysicsTeacher(int PTID,StringPTname;String PTadd,long PTph;long PTsalary){
        super(524,"harry","delhi",9876543210L,50000L);
    }
    void toTeachMyPhysics(){
        System.out.println(Ename+" is teaching physics");
    }
    
}