package sortAlgo;

public class BubbleSort {

    public static  int[] bubbleSort(int[] nums){

        for(int i = 0; i<nums.length; i++){
            for(int j = 0; j<nums.length-i-1;j++){//in every iteration it will make sure the place of last element hence we dont need iterate that place in next iteration, 
            // same for 2nd iteration, it will make sure 2nd last place
                if(nums[j]>nums[j+1]){
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }
        }
        return nums;
    }
    
    public static void main(String[] args){
        int[] nums = new int[] {4,98,5,7,6,2,9,3,9,22,2,9,7,9,5,9,10,3,9,5,1,2,3,4};
        bubbleSort(nums);
        for(int i: nums){
            IO.print(i+" ");
        }
        
    }
}
