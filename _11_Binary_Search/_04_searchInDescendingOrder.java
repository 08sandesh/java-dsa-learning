package _11_Binary_Search;

public class _04_searchInDescendingOrder {

    public static int search(int arr[], int target) {

        int n = arr.length, low = 0, high = n-1;

        while(low <= high) {
            int mid = (low + high) / 2;

            if(arr[mid] > target) low = mid+1;
            else if(arr[mid] < target) high = mid-1;
            else return mid;
        }

        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {45628,7894,321,65,-98,-555,-774};

        System.out.println(search(arr,-98));
    }
}
