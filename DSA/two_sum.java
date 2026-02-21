import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

class two_sum {

    public static int[] twoSum(int[] num, int target) {
        Map<Integer, Integer> hm = new HashMap<>();

        for (int i = 0; i < num.length; i++) {   // fix <= to <
            int needed = target - num[i];

            if (hm.containsKey(needed)) {
                return new int[]{ hm.get(needed), i };
            }

            hm.put(num[i], i);
        }

        return new int[]{}; // required return
    }

    public static void main(String[] args) {
        int[] num = {2, 7, 11, 15};
        int target = 26;

        int[] result = twoSum(num, target);

        if (result.length == 2) {
            System.out.println("indices: " + Arrays.toString(result));
            System.out.println("values: " + num[result[0]] + " + " + num[result[1]]);
        } else {
            System.out.println("no two numbers found");
        }
    }
}
