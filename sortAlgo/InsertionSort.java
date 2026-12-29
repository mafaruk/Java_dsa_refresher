package sortAlgo;

public class InsertionSort {

    public static int[] insertionSort(int[] nums){
        for(int i=1; i<nums.length;i++){
            int key = nums[i]; // point to 1st index (1st Interation)
            int j = i-1; // point to 0th index(1st Interation)
            while(j>=0 && nums[j]>key ){
                nums[j+1]=nums[j];
                j--;
            }
            nums[j+1]=key;
        }
        return nums;

    }
    public static void main(String[] args) {
        int[] nums = new int[] { 4, 98, 5, 7, 6, 2, 9, 3, 10, 3, 9, 5, 1, 2, 3, 4 };
        insertionSort(nums);
        for (int i : nums) {
            IO.print(i + " ");
        }
    }
}
