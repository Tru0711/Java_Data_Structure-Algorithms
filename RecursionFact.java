public class RecursionFact{
    public static int factorial(int n){ // 5
    
        if(n == 0){ // when 0 return 1 --> 1
            return 1;
        }
        int fnm1 = factorial(n-1); //5 4 3 2 1
        int fn = n * factorial(n-1); //1*5-->5*4-->20*3-->60*2 = 120
        return fn; // 120
    }

    public static int sum(int n){ // 5 to 1
           if(n==1) {
             return 1; //1
           }
       int s = sum(n-1); // 5 4 3 2 
        int sum = n + sum(n-1); // 1+5->6+4->10+3->13+2 = 15
        return sum; //15
    }

    public static int fibonacii(int n){
        if(n==0 || n==1){ // if n=0 then 0 and if n=1 then 1
            return n;
        }

        int fnm1 = fibonacii(n-1); 
        int fnm2 = fibonacii(n-2); 
        int fn = fnm1+fnm2; 
        return fn;
    }

    public static boolean isSorted(int arr[],int i){
        
        if(i == arr.length-1){
            return true;
        }
        if(arr[i] > arr[i+1]){
            return false;
        }
        return isSorted(arr, i+1);
    }

    public static int firstOccurance(int arr[],int key,int i){
        if(arr[i]==key){
            return i;
        }
        if(i== arr.length-1){
            return -1;
        }
        return firstOccurance(arr,key,i+1);
    }

    public static int lastOccurance(int arr[],int key,int i){
        if(i == arr.length){
            return -1;
        }
        int isFound = lastOccurance(arr, key, i+1);
        if(isFound == -1 && arr[i]==key){
            return i;
        }
       
        return isFound;

    }

    public static int power(int x , int n){
        if(n == 0){
            return 1;
        }
        return x * power(x,n-1);
    }
    public static void main(String[] args) {
         // int n = 6;
        // System.out.println(factorial(n));
        // System.out.println(sum(n));
        // System.out.println(fibonacii(n));
      int arr[] = {1,2,5,4,3,2,1,5,6};
      // System.out.println(isSorted(arr, 0));
      // System.out.println(lastOccurance(arr, 5, 0));

      System.out.println(power(2, 3));      

    }
}