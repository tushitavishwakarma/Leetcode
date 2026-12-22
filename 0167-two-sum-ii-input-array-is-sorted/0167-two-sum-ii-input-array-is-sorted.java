class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] nums = new int[2];
         int n = numbers.length-1;
        int low = 0;
        int high = n;
        while(low<high){
            if(numbers[low] + numbers[high] == target){
               nums[0] = low+1 ;
               nums[1]= high+1;
               break;

            }
            else if(numbers[low] + numbers[high] < target){
             low++;
            }
            else{
                high--;
            }

        }
        return nums;
    }
}