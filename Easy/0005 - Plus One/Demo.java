package com.telusko;

public class Demo {
    public static void main(String[] args) {
        int[] nums1 = {1,2,3};
        int[] solution1 = solution(nums1);

        int[] nums2 = {4,3,2,2};
        int[] solution2 = solution(nums2);

//        System.out.println("Solution2 : " + solution1);
//        System.out.println();
//        System.out.println("Solution2 : " + solution2);

    }
    static int[] solution(int[] digits)
    {
        for (int i = digits.length-1; i >= 0 ; i-- ) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            } else if (i==0) {
                digits = new int[digits.length+1];
                i++;
            }
            digits[i] = 0;
        }
        return digits;
    }
}
