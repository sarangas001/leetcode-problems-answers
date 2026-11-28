package com.telusko;

public class Demo {
    public static void main(String[] args) {
        String []strs1 = {"ab", "a"};
//        String []strs2 = {"dog","racecar","car"};

        System.out.println("Solution 1 : " + solution(strs1));
//        System.out.println("Solution 2 : " + solution(strs2));

    }
    static String solution(String[] strs)
    {
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < strs[0].length(); i++) {

            char temp = strs[0].charAt(i);

            for (int j = 1; j < strs.length; j++) {

                if ( !((strs[j].length()-1) >= i) ) return output.toString();
                else if ((temp != strs[j].charAt(i)) ) return output.toString(); // 0 > 1 && (temp != strs[j].charAt(i))
            }
            output.append(temp); // output = "a"
        }
        return output.toString();
    }
}
