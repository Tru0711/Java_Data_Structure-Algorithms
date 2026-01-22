public class inheritancePractice {
    public static void main(String[] args) {
        vehicle v = new Car();
        v.print1();
        
        vehicle v1 = new vehicle();
        v1.print();
        v1.print1();
    }
}

class vehicle{
    void print(){
        System.out.println("Parent class print method called");
    }
   // if in parent class supoose x attributes then in child class its mandatory to having x + y attributes
   // for -->>>>    vehicle v = new Car();
    //    v.print1();
    void print1(){
        System.out.println("print1 fuction of parent class print method called");
    }
}
class Car extends vehicle{
    void print1(){
        System.out.println("child class print method called");
    }
}
