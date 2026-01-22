public class MaxSumPrefix {
    public static void maxSumPre(int numbers[]){
        int maxSum = Integer.MIN_VALUE;
        int sum=0;

        int prefix[] = new int[numbers.length];

        prefix[0] = numbers[0];

        for (int i=1 ;i < numbers.length ; i++)
        {
           prefix[i] = prefix[i-1] + numbers[i];
        }

        for(int i=0 ; i< numbers.length ; i++)
        {
            for(int j = i ; j<numbers.length;j++ )
            {
               
                sum = i == 0 ? prefix[j] : prefix[j] - prefix[i-1];

                maxSum = Math.max(maxSum, sum);

              
            }

        }
        System.out.println("Maximum sum :"+ maxSum); // here print maxSum not sum ,REMEMBER THIS
    }
    public static void main(String[] args) {
        int[] numbers ={1,-2,6,-1,3};
        maxSumPre(numbers);
    }
}
