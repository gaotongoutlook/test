package org.example.mystack;

import java.util.Stack;

public class MyStack {

    /**
     * 盛水最多的容器 双指针
     */
    public int maxArea (int[] height) {
        int maxArea = 0;
        if(height.length <= 1) {
            return 0;
        }

        int left = 0;
        int right = height.length - 1;
        while (left < right) {
            int tempArea  = Math.min(height[left], height[right]) * (right - left);
            maxArea = Math.max(maxArea, tempArea);
            if(height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }

    /**
     * 盛水最多的容器 单调栈 单调递增 好像解决不了，两边都需要操作
     */
    public int maxArea1 (int[] height) {
        int maxArea = 0;
        if(height.length <= 2) {
            return maxArea;
        }

        int n = height.length;
        Stack<Integer> stack = new Stack<>();
        for(int i=0; i<n; i++) {
            while (!stack.isEmpty() && height[stack.peek()] < height[i]) {
                int top = stack.pop();
                if(stack.isEmpty()) {
                    break;
                }
                int width = i - stack.peek() - 1;
                int tempArea = Math.min(height[i], height[stack.peek()]) * width;
                maxArea = Math.max(maxArea, tempArea);
            }
            stack.push(i);
        }

        return maxArea;
    }

    /**
     * 接雨水 单调栈 构建单调递减的单调栈，当碰到比栈顶元素大的元素时候，做结算
     */
    public long maxWater (int[] arr) {
        int maxWater = 0;
        if(arr==null || arr.length<=2) {
            return maxWater;
        }

        Stack<Integer> stackIndex = new Stack<>();
        for(int right=0; right<arr.length; right++) {
            int curValue = arr[right];
            // 相等也可以储水 边界条件
            while (!stackIndex.isEmpty() && arr[stackIndex.peek()] <= curValue) {
                int leftIndex = stackIndex.pop();
                if(!stackIndex.isEmpty()) {
                    int height = Math.min(arr[stackIndex.peek()], curValue) - arr[leftIndex];
                    int width = right - leftIndex;
                    maxWater += height * width;
                }
            }
            stackIndex.push(right);
        }

        System.out.println(maxWater);

        return maxWater;
    }

    public static void main(String[] args) {
        MyStack myStack = new MyStack();
        long result = myStack.maxWater(new int[]{3,1,2,5,2,4});
        System.out.println(result);
    }


}
