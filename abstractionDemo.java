public class abstractionDemo {
    public static void main(String argas[]){
         horse h = new horse();
         h.eat();
         h.walk();

         chicken c = new chicken();
         c.eat();
         c.walk();

    }
}

abstract class Animal{
    void eat(){
        System.out.println("Eats");
    }
    abstract void walk();
}
class horse extends Animal{
    @Override
    void walk(){
        System.out.println("walk on 4 legs");
    }
}
class chicken extends Animal{
    void walk(){
        System.out.println("walk on 2 legs");
    }
}