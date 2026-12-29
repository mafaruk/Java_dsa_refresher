package sortAlgo;

public class QuickSort {

    public static void main(String[] args) {
        int[] nums = new int[] { 4, 98, 5, 7, 6, 2, 9, 3, 9, 22, 2, 9, 7, 9, 5, 9, 10, 3, 9, 5, 1, 2, 3, 4 };
        quickSort(nums, 0, nums.length - 1);
        for (int i : nums) {
            IO.print(i + " ");
        }

    }

    private static void quickSort(int[] nums, int low, int high) {
        if (low < high) {
            int pi = partition(nums, low, high);
            
            quickSort(nums, pi + 1, high);
            quickSort(nums, low, pi - 1);
        }
    }

    private static int partition(int[] nums, int low, int high) {
        int pivot = nums[high];
        int i = low-1;
        for (int j = low; j < high; j++) {
            if (nums[j] < pivot) {
                i++;
                swap(nums, i, j);
            }
        }
        swap(nums, i + 1, high);
        return i + 1;
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;

    }

}
