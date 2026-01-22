public class inheritance {
    public static void main(String[] args) {
        suzuki s = new suzuki();
        s.myCar();
        s.runs();
        s.speed(40);
    

       activa act = new activa();
       act.countWheel(2);
       act.speed(60);
    }
}

class Car {
   String carName;

   void runs()
   {
    System.out.println("Car runs");
   }

   void speed(int sp){
    System.out.println("run at speed "+sp);
   }
}

class suzuki extends Car {
    void myCar(){
        System.out.println("My car is suzuki");
    }
}

// Multilevel inheritance

  class activa extends suzuki {

    void countWheel(int wheel){
        System.out.println("total wheels" + wheel);
    }
  }