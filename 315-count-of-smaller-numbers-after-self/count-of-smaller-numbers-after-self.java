
import java.util.*;

class Solution {

    int[] tree;
    int n;

    // Update Fenwick Tree
    void update(int i) {

        while (i <= n) {

            tree[i]++;

            i += i & -i;
        }
    }

    // Calculate prefix sum
    int query(int i) {

        int sum = 0;

        while (i > 0) {

            sum += tree[i];

            i -= i & -i;
        }

        return sum;
    }

    public List<Integer> countSmaller(int[] nums) {

        n = nums.length;

        tree = new int[n + 1];

        // Copy and sort array
        int[] sorted = nums.clone();

        Arrays.sort(sorted);

        // Remove duplicates
        List<Integer> unique = new ArrayList<>();

        for (int x : sorted) {

            if (unique.isEmpty() ||
                unique.get(unique.size() - 1) != x) {

                unique.add(x);
            }
        }

        // Create answer list with n zeros
        List<Integer> answer = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            answer.add(0);
        }

        // Process original array from right to left
        for (int i = n - 1; i >= 0; i--) {

            // Find rank
            int rank = Collections.binarySearch(unique, nums[i]) + 1;

            // Count smaller numbers
            answer.set(i, query(rank - 1));

            // Insert current number
            update(rank);
        }

        return answer;
    }
}
