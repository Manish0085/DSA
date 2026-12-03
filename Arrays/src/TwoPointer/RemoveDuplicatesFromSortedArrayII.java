//package TwoPointer;
//
//public class RemoveDuplicatesFromSortedArrayII {
//
//    public int removeDuplicates(int[] nums) {
//        int i = 0;
//        int j = 1;
//        int count  = 0;
//        while(j < nums.length) {
//            while (nums[i] == nums[j] && count < 2) {
//                i++;
//                j++;
//                count++;
//            }
//
//
//        }
//    }
//
//    private void swap(int[] nums, int left, int right) {
//        int temp = nums[left];
//        nums[left] = nums[right];
//        nums[right] = temp;
//    }
//}
