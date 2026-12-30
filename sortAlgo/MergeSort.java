package sortAlgo;

public class MergeSort {
    public static void main(String[] args) {
        int[] nums = new int[] { 4, 98, 5, 7, 6, 2, 9, 3, 9, 22, 2, 9, 7, 9, 5, 9, 10, 3, 9, 5, 1, 2, 3, 4 };
        mergeSort(nums, 0, nums.length - 1);
        for (int i : nums) {
            IO.print(i + " ");
        }

    }

    private static void mergeSort(int[] nums, int low, int high) {
        if (low < high) {
            int med = (low + high) / 2;

            mergeSort(nums, med + 1, high);
            mergeSort(nums, low, med);
            merge(nums, low, med, high);
        }
    }

    private static void merge(int[] nums, int low, int med, int high) {
        int nl = med - low + 1;
        int nr = high - med;
        int[] lNums = new int[nl];
        int[] rNums = new int[nr];
        for (int x = 0; x < nl; x++) {
            lNums[x] = nums[low + x];
        }

        for (int x = 0; x < nr; x++) {
            rNums[x] = nums[med + 1 + x];
        }
        int i = 0, j = 0, k = low;
        while (i < nl && j < nr) {
            if (lNums[i] <= rNums[j]) {
                nums[k] = lNums[i];
                i++;
            } else {
                nums[k] = rNums[j];
                j++;
            }
            k++;
        }

        while (i < nl) {

            nums[k] = lNums[i];
            i++;

            k++;
        }

        while (j < nr) {

            nums[k] = rNums[j];
            j++;

            k++;
        }

    }

}
