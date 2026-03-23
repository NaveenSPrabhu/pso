import java.util.*;

class Poa {

    public int[] poa(int[] nums) {
        int[] res = new int[nums.length];

        // Left product
        int temp = 1;
        for (int i = 0; i < nums.length; i++) {
            res[i] = temp;
            temp *= nums[i];
        }

        // Right product
        temp = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            res[i] *= temp;
            temp *= nums[i];
        }

        return res;
    }

    public static void main(String[] args) {
        int[] nums = {2, 3, 4, 5};

        Poa obj = new Poa();
        int[] result = obj.poa(nums);

        for (int c : result) {
            System.out.print(c + " ");
        }
    }
}