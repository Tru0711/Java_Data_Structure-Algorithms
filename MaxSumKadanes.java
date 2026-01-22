/*
KADANES ALGORITHM GENERALLY NOT FOR THE ARRAY WHICH HAVING ALL NEGATIVE NUMBERS 
*/ 

public class MaxSumKadanes {
    public static void kadanes(int numbers[]){
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;

        for (int i=0 ; i< numbers.length ; i++)
        {
            currSum = currSum + numbers[i];

            if(currSum < 0){
                currSum = 0;

            }
            maxSum=Math.max(maxSum, currSum);
        }
        System.out.println("Maximum Sum is : "+maxSum);
    }
    public static void main(String[] args) {
        int[] numbers = {1,-2,6,-1,3}; 
        kadanes(numbers);
    }
}
