
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        left[0] = -1;

        for (int i = 0; i < n; i++) {
            int j = left[i] + 1;

            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            left[i + 1] = j;
        }

        right[n] = m;

        for (int i = n - 1; i >= 0; i--) {
            int j = right[i + 1] - 1;

            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            right[i] = j;
        }

        if (left[n] < m) {
            return true;
        }

        for (int i = 0; i < n; i++) {
            if (left[i] + 1 < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
