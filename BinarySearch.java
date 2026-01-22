
public class BinarySearch {
    public static int binary(int arr[], int key) {
        int low=0,high=arr.length-1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == key) {
                return mid;
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else if (arr[mid] > key) {
                high = mid - 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr ={21,34,65,85,93,95,99}; 
        int key = 93;
        System.out.println("Index Found At : "+ binary(arr, key));
    }
}
