public class staticDemo {
    public static void main(String[] args) {
        student s1 = new student();
         s1.setName("Riya");
         s1.getName();

        student s2 = new student();

        String schoolName="RJV";
        String s = s2.schoolName;
         
         System.out.println(s);
         s1.scID();
    }
}


class student {

    static String schoolName = "MVM";
    String name;
    int roll;
    
    void setName(String name){
        this.name = name;
    }
    void getName(){
        System.out.println(name);
    }
    static void scID(){
        System.out.println("sfgsgr12156");
    }
}