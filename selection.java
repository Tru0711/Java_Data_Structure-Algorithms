public class selection {
    public static void selectionSort(int arr[]){
        for (int i = 0 ; i<arr.length-1;i++){
            int minPos = i;
            for(int j= minPos ; j < arr.length-1 ;j++)
            {
                if(arr[minPos] > arr[j]){
                minPos = j;
                }
            }
            //swap
            int temp = arr[minPos];
            arr[minPos] = arr[i];
            arr[i]=temp;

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
        int[] arr = {6,1,8,3,0,4,2};
        selectionSort(arr);
        printArray(arr);

    }
}
