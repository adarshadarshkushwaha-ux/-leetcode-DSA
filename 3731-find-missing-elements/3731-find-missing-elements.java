import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        boolean[] present = new boolean[101];  // values are 1 to 100
        int min = 100;
        int max = 1;

        for (int num : nums) {
            present[num] = true;
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        List<Integer> missing = new ArrayList<>();
        for (int i = min + 1; i < max; i++) {
            if (!present[i]) {
                missing.add(i);
            }
        }
        return missing;
    }
}