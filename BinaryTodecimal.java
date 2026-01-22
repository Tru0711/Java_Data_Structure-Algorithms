public class BinaryTodecimal
{
      public static void binaryToDec(int num){ // 101
      int power = 0; // 0 1 2
      int dec = 0; // 0 1 1
      while(num > 0){
        int lastDigit = num % 10; //1 0 1
        dec = dec + (lastDigit * (int)Math.pow(2,power));//1+(1*4)-->5
        power++;
        num = num/10;

    }
    System.out.println("Decimal is "+dec);
 }
 public static void DecToBinary(int n){
  int pow =0;
  int bin = 0;

  while(n > 0){
    int rem = n % 2;
    bin = bin + (rem * (int)Math.pow(10, pow));
    pow++;
    n = n/2;
  }
  System.out.println("Decimal to Binary is : "+bin);
 }
public static void main(String args[]){
      DecToBinary(5);

 
}
}