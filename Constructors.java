public class Constructors {
    public static void main(String[] args) {
        types t = new types();
        types t1 = new types("trupti",23);
       
    }
}

class types {
    String name;
    int roll_no;
   types() {
    System.out.println("Constructors is called.......");
   }

    types(String name, int roll_no) {
        this.name = name;
        this.roll_no = roll_no;
        System.out.println(name);
        System.out.println(roll_no);
    }
   
}
