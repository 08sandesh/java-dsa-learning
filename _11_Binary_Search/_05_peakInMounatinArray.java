package _11_Binary_Search;

public class _05_peakInMounatinArray {

    public static int peakInMounatinArray(int arr[]) {

        int n = arr.length, low = 1, high = n-2;

        while(low <= high) {
            int mid = (low + high) / 2;

            if(arr[mid] > arr[mid-1] && arr[mid] < arr[mid+1]) low = mid + 1;
            else if(arr[mid] < arr[mid-1] && arr[mid] > arr[mid+1]) high = mid - 1;
            else return mid;
        }

        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {-8,0,-1};

        System.out.println(peakInMounatinArray(arr));
    }
}
