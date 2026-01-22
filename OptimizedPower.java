public class OptimizedPower {
    public static int power(int x , int n){
        if (n == 0){
            return 1;
        }
        int pow = power(x, n/2);
        int halfPower = pow * pow ;

        if(n % 2 == 0){
            return halfPower;
        }
        
         return x * halfPower;
        
    }

    public static void main(String[] args) {
         int x = 3;
         int n = 2;
         System.out.println(power(x,n));
    }
}
