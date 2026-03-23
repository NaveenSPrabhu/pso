import java.util.*;

class raange {
    int[] pre;

    public int[] range(int[] nums) {
        int n = nums.length;
        pre = new int[n];

        pre[0] = nums[0]; // initialize

        for (int i = 1; i < n; i++) {
            pre[i] = pre[i - 1] + nums[i];
        }

        return pre;
    }

    public int sumRange(int left, int right) {
        if (left == 0) {
            return pre[right];
        } else {
            return pre[right] - pre[left - 1];
        }
    }

    public static void main(String[] args) {
        int[] nums = {5, 2, -1, 4, 3};

        raange obj = new raange();
        obj.range(nums);

        System.out.println(obj.sumRange(0, 2)); // 1
        System.out.println(obj.sumRange(2, 4)); // -1
        System.out.println(obj.sumRange(0, 4)); // -3
    }
}