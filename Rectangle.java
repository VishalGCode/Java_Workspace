
public class Rectangle{
    double length;
    double breadth;

    public Rectangle(int length, int breadth){
        this.length = length;
        this.breadth = breadth;
    }

    public static void main(String[] args){
        Rectangle rect = new Rectangle(5, 10);
        rect.area();
    }
    public void area(){
        int area = length * breadth;
        System.out.println("Area of the rectangle is: " + area);
    }
}