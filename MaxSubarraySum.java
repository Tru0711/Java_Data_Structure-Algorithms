public class MaxSubarraySum {
    public static void maxSum(int numbers[])
    { 
        int maxVal = Integer.MIN_VALUE;
        for(int i=0 ; i< numbers.length ; i++)
        {
            
          for(int j = i ; j < numbers.length ; j++)
          {
            int sum = 0 ;
            for(int k = i ; k<= j ; k++)
            {
                System.out.print(numbers[k] + " ");
                sum +=numbers[k];
            }
            System.out.println();
            maxVal = Math.max(maxVal, sum);
            System.out.println("  -->  sum :" + sum);
          }
          System.out.println();
      
        
        }
        System.out.println("Max :"+maxVal);
    }
    public static void main(String[] args)
   {
    int[] numbers ={1,-2,6,-1,3};
    maxSum(numbers);
    
        
    }
}
