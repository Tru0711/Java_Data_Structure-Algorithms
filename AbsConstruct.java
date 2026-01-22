public class AbsConstruct {
    public static void main(String[] args) {
        suzuki s = new suzuki();
        s.color();
        s.CountWheel();
    }
    
}

abstract class vehicle {
    vehicle() {
        System.out.println("vehicle constructor called");
    }
    void color(){
        System.out.println("Default color is red");
    }
    abstract void CountWheel();
}

class car extends vehicle{

    car(){
        System.out.println("Car constructor is called");
    }
    void CountWheel(){
        System.out.println("4 wheels");
    }
}
class suzuki extends car {
    suzuki(){
        System.out.println("Suzuki constructor is called");
    }  
}