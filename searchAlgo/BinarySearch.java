

public class BinarySearch {

    public int iterativeSearch(int[] arr, int target) {
        int l = 0;
        int r = arr.length - 1;
        int mid = (l + r) / 2;
        IO.println(mid);
        while (l <= r) {
            if (arr[mid] == target) {
                return mid;
            }

            if (target > arr[mid]) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
            mid = (l + r) / 2;
            IO.println(mid);
        }
        return -1;
    }

    public int recursiveSearch(int[] arr, int target) {
        return Binary_Search(arr, target, 0, arr.length-1);
    }

    public int Binary_Search(int[] arr, int target, int l, int r) {
        if (l <= r) {
            int mid = (l + r) / 2;
            if (arr[mid] == target) {
                return mid;
            }

            if (target > arr[mid]) {
                return Binary_Search(arr, target, mid + 1, r);
            } else {
                return Binary_Search(arr, target, l, mid - 1);
            }
        } else {
            return -1;
        }

    }

    public static void main(String[] args) {
        int[] arr = new int[] { 1, 2, 3, 5, 6, 7, 8, 9, 10 };
        BinarySearch search = new BinarySearch();
        int target =11;
        int index = search.recursiveSearch(arr, target);
        IO.println(target + " is at  index " + index);

        // target = 2;
        // index = search.iterativeSearch(arr, target);
        // IO.println(target + " is at index " + index);

        // target = 5;
        // index = search.recursiveSearch(arr, target);
        // IO.println(target + " is at index " + index);
    }

}