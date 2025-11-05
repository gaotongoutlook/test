package org.example.myarray;

/**
 * 数组相关
 */
public class MyArray {

    /**
     * 数组循环移动K位
     * 给定一个长度为 n 的字符串，将其向右循环移动 k 位，求循环移动之后的字符串
     */
    public String rotate(String s, int k) {
        if(k==0 || s==null || s.length()==k){
            return s;
        }
        if(k > s.length()){
            k = k % s.length();
        }

        int len = s.length();
        char[] cs = new char[len];
        int dest = -1;
        for(int i=0; i<len; i++){
            // 确定是倒数的第几个和他换位置
            char temp = s.charAt(i);
            dest = (i+k) % len;
            cs[dest] = temp;
        }

        return new String(cs);
    }




}
