import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> count = new HashMap<>();

        // Pass 1: count each string
        for (String s : arr) {
            count.put(s, count.getOrDefault(s, 0) + 1);
        }

        // Pass 2: find the kth string that appears once
        for (String s : arr) {
            if (count.get(s) == 1) {
                k--;
                if (k == 0) {
                    return s;
                }
            }
        }

        return "";
    }
}