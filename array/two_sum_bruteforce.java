package array;

import java.util.ArrayList;
import java.util.Arrays;

public class two_sum_bruteforce {
   public static void main(String[] args) {
    int[] nums = {3,3};
    int target = 6;
    ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]+nums[j]==target){
                    list.add(i);
                    list.add(j);
                }
            }
        }
        // return list.stream().mapToInt(i -> i).toArray();
        System.out.println(Arrays.toString(list.stream().mapToInt(i -> i).toArray()));
   }
   // time O(n^2)
   // space O(n)
}
