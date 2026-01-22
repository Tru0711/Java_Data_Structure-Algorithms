public class Bubble {
    public static void bubblesort(int arr[])
    {
        
        for(int i = 0 ; i < arr.length ; i++)
        {
            
            for(int j = 0 ; j< arr.length - 1 - i;j++)
            {
                if(arr[j] > arr[j+1])
                {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp; 

                }
            }
    
       }
    }
    public static void printArray(int arr[])
    {
        for(int i= 0 ; i<arr.length ; i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
    

    public static void main(String[] args) {
        int[] arr = {1,2,3,10,11,6,7,8,9};
        bubblesort(arr);
        printArray(arr);
      
    }
}
