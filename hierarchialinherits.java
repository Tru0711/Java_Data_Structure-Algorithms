class hierarchialinherits {
    public static void main(String[] args) {
         Bird a = new Bird();
        a.eat();
        a.breathe();
        a.fly();
    
    }

}

class animal {
    void eat(){
        System.out.println("eats");
    }
    void breathe(){
        System.out.println("breathes");
    }
}

class Fish extends animal{
     
    void swim(){
        System.out.println("can swim");
    }

}

class Bird extends animal {

    void fly(){
        System.out.println("can Fly");
    }

}

class Mammal extends animal {

    void walk(){
        System.out.println("can walk");
    }
}