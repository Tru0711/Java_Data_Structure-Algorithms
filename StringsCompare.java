public class StringsCompare {
    public static void main(String[] args) {
        String s1 = "Tony";
        String s2 = "Tony";
        String s3 = new String("Tony");
        String s4 = new String("Tony");
        if(s1 == s2){
            System.out.println("Strings are equal");
        }
        else{
            System.out.println("Strings are not equal");
        }
       // Second condition
       if(s1 == s3){
        System.out.println("Strings are equal");
    }
    else{
        System.out.println("Strings are not equal");
    }
    /*
     * Strings are not equal
     * this output is come for second condition cause
     * 
     */

     //USE equals FUNCTION

     if(s1.equals(s3)){
        System.out.println("Strings are equal");
        System.out.println(s1.equals(s3));
    }
    else{
        System.out.println("Strings are not equal");
    }
        

    }
}
