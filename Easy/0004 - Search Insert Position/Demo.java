package com.telusko;

import java.util.Arrays;

public class Demo {
    public static void main(String[] args) {
        int[] nums1 = {1,3,5,6};
        int solution1 = solution(nums1, 5);

        int[] nums2 = {1,3,5,6};
        int solution2 = solution(nums2,2);

        System.out.println("Solution2 : " + solution1);
        System.out.println();
        System.out.println("Solution2 : " + solution2);

    }
    static int solution(int[] nums,int target)
    {
        int k=0;
        for (int i=0; i < nums.length; i++){
            if (nums[i] >= target) return k;
            else k++;
        }
        return k;

    }
}
