import java.util.HashMap;

class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> f = new HashMap<>();

        int n = arr.length;

        // Step 1: Count frequency of every string
        for (int i = 0; i < n; i++) {
            f.put(arr[i], f.getOrDefault(arr[i], 0) + 1);
        }

        // Step 2: Find kth distinct string
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (f.get(arr[i]) == 1) {

                count++;

                if (count == k) {
                    return arr[i];
                }
            }
        }

        // No kth distinct string found
        return "";
    }
}