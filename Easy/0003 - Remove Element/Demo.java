package com.telusko;

import java.util.Arrays;

public class Demo {
    public static void main(String[] args) {
        int[] nums1 = {3,2,2,3};
        int solution1 = solution(nums1, 3);

        int[] nums2 = {0,1,2,2,3,0,4,2};
        int solution2 = solution(nums2,2);

        System.out.println("Solution2 : " + solution1);
        System.out.println();
        System.out.println("Solution2 : " + solution2);

    }
    static int solution(int[] nums,int val)
    {
        int k = 0;
        for (int i = 0; i < nums.length;i++)
        {
            if (nums[i] != val ) {
                nums[k] = nums[i];
                k++;
            }
        }
        return k;

    }
}
