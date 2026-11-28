package com.telusko;

import java.util.Arrays;

public class Demo {
    public static void main(String[] args) {
        int[] nums1 = {1,1,2};
        int solution1 = solution(nums1);

        int[] nums2 = {0,1,1,1, 2,2,3,3,3,4};
        int solution2 = solution(nums2);

        System.out.println("Solution2 : " + solution1);
        System.out.println();
        System.out.println("Solution2 : " + solution2);

    }
    static int solution(int[] nums)
    {
        int k = 1;
        int pointer = 0, count = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i+1] && count < 1  ) {
                pointer = i + 1;
                ++count;
            }
            else if (  pointer > 0 && nums[i] != nums[i+1]) {
                k++;
                nums[pointer] = nums[i + 1];
                pointer++;
            }else if ( nums[i] != nums[i+1] ) {
                k++;
            }
        }
        return k;

        // Optimized Code
//        int k = 1;
//
//        for (int i = 1; i < nums.length; i++) {
//
//            if (nums[i] != nums[k - 1]) {
//                nums[k] = nums[i];
//                k++;
//            }
//        }
//
//        return k;

    }
}
