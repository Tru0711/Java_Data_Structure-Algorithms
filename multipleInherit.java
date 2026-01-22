public class multipleInherit {
    public static void main(String[] args) {
        Human h = new Human();
        h.vegetable();
        h.meat();
    }
}
interface veg{
    void vegetable();
}
interface Nonveg{
    void meat();
}
class Human implements veg,Nonveg {
    public void vegetable(){
       System.out.println("Eats vegetable and other fruits ");
    }
    public void meat(){
        System.out.println("eats meat and other fishes , eggs ");
    }
}