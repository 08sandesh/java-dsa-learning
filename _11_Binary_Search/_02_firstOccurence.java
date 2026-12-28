package _11_Binary_Search;

public class _02_firstOccurence {

    public static int search(int arr[], int target) {
        int n = arr.length, low = 0, high = n-1, index = -1;
        while (low <= high) {
            int mid = (low + high)/2;

            if(arr[mid] > target) high = mid-1;
            else if(arr[mid] < target) low = mid+1;
            else {
                index = mid;
                high = mid-1;
            }
        }
        return index;
    }
    public static void main(String[] args) {
        int arr[] = {-774,-555,-555,-555,-555,-98,65,321,7894,45628,45628};

        System.out.println(search(arr,-555));
    }
}
