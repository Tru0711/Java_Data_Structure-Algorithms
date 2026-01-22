public class palindrome {
    public static void isPalindrome(int num){
        int original = num;
        int remainder = 0;
        int rev = 0;
        while(num > 0){
           remainder = num % 10;
           rev = rev * 10 + remainder;
           num = num / 10;
        }
        //  System.out.println(rev);
        if( original == rev ){
            System.out.println("palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }
    }
    public static void main(String[] args) {
        isPalindrome(1221);
    }
}
