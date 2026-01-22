
import java.util.*;

public class StringsDemo {

    public static void printLetters(String str){
        int count=0;
        for(int i=0 ; i<str.length() ; i++){
        System.out.print(str.charAt(i)+" ");
        count++;
        }
        System.out.println(count);
    }
    public static void main(String[] args) {
        char arr[] = {'a','b','c','d'};
        String str = "abcd";
        String str1 = new String("Xyz");

        //Strings are IMMUTABLE 
        
        Scanner sc = new Scanner(System.in);
       /*  String name;
        name = sc.next();
        System.out.println(name);
        */
      /*   String Fullname ;
        Fullname=sc.nextLine();
        System.out.println(Fullname);
        System.out.println(Fullname.length());
        */
        // here for length parenthesis () are required


        // Concatination of Strings
       /*  String fName ="Trupti";
        String lName ="kandalkar";
        System.out.println(fName+" "+lName  + " is the full name");
        System.out.println(fName.charAt(0));
        */
        printLetters("trupti Kandalkar");
         
    }
}
