public class SubArrays {
    public static void subarrays(int numbers[]) {
        int total = 0;
       
        int minVal = Integer.MAX_VALUE;
        int maxVal = Integer.MIN_VALUE;
        System.out.print("Subarray: ");
        for (int i = 0; i < numbers.length; i++) {

            for (int j = i; j < numbers.length; j++) {
                // Print the subarray from start to end
                int sum = 0;
                for (int k = i; k <= j; k++) {
                    System.out.print(numbers[k] + " ");
                    sum += numbers[k];
                }
                   

                System.out.println(" | sum : " + sum);
                maxVal = Math.max(maxVal, sum);
                minVal = Math.min(minVal, sum);

                total++;
            }

                System.out.println(); // Move to the next line after each subarray
            

        }

       
        System.out.println("Total Subarrays :" + total);
        System.out.println(" Maximum : " + maxVal + " Minimum : " + minVal);
    }

    public static void main(String[] args) {
        int[] numbers = {2, 4, 5, 6, 7, 8, 9};
        subarrays(numbers);
    }
}
