package sortAlgo;

public class SelectionSort {

    public static int[] selectionSort(int[] nums) {

        // for (int i = 0; i < nums.length; i++) {
        //     int maxindex = 0;
        //     for (int j = 1; j < nums.length-i; j++) {// in every iteration it will make sure the place of last
        //                                                // element
        //         // hence we dont need iterate that place in next iteration,
        //         // same for 2nd iteration, it will make sure 2nd last place
        //         if (nums[j] > nums[maxindex]) {
        //             maxindex = j;
        //         }
        //     }

        //     IO.println();
        //     for (int k : nums) {
        //         IO.print(k + " ");
        //     }
            
        //         int temp = nums[maxindex];
        //         nums[maxindex] = nums[nums.length-i-1];
        //         nums[nums.length-i-1] = temp;
            

        // }
        // return nums;
        for(int i = 0; i < nums.length-1; i++){
            int minIndex = i;
            for(int j = i; j<nums.length; j++ ){
                if(nums[j]< nums[minIndex]){
                    minIndex = j;
                }
            }
                int temp = nums[minIndex];
                nums[minIndex] = nums[i];
                nums[i] = temp;
        }

        return nums;
    }

    public static void main(String[] args) {
        int[] nums = new int[] { 4, 98, 5, 7, 6, 2, 9, 3, 10, 3, 9, 5, 1, 2, 3, 4 };
        selectionSort(nums);
        for (int i : nums) {
            IO.print(i + " ");
        }

    }
}
