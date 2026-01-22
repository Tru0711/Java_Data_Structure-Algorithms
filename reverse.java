public class reverse {
   public static void main(String[] args) {
      int num = 384702;
      while(num > 0){
        int lastDigit = num % 10;
        System.out.print(lastDigit);
        num = num / 10;
      }
   } 
}
