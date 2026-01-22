public class MergeStringArr {
    public static void mergeSort(String arr[],int si,int ei){
        //base 
        if(si >= ei){
            return;
        }
        
        int mid = si+(ei-si)/2;
        mergeSort(arr, si, mid);
        mergeSort(arr, mid+1, ei);
        merge(arr, si, mid, ei);
    }
    public static void merge(String arr[],int si,int mid,int ei){
           int i = si;
           int j = mid+1;
           int k = 0;
           String temp[]= new String[ei-si+1];
           while( i <= mid && j <= ei){
            if(arr[i].compareTo(arr[j]) < 0){
                temp[k]=arr[i];
                i++;
            }
            else{
                temp[k]=arr[j];
                j++;
            }
            k++;
           }
           while(i <= mid){
            temp[k++] = arr[i++];
           }
           while(j <= ei){
            temp[k++] = arr[j++];
           }
           for( k = 0 , i = si; k < temp.length;k ++,i++){
            arr[i] = temp[k];
           }
    }
    public static void printArray(String arr[]){

        for (String arr1 : arr) {
            System.out.print(arr1 + " ");
        }
        
    }
    public static void main(String[] args) {
        String arr[]={ "sun", "earth", "mars", "mercury"};
        mergeSort(arr, 0, arr.length-1);
        printArray(arr);
    }
}
