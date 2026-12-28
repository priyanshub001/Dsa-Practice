class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] right = new int[n];
        java.util.Arrays.fill(right, -1);

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int end = Math.min(n - 1, i + lights[i]);

                right[left] = Math.max(right[left], end);
            }
        }

        int covered = -1;
        int count = 0;

        for (int i = 0; i < n; i++) {
            covered = Math.max(covered, right[i]);

            if (i > covered) {
                count++;
                covered = Math.min(n - 1, i + 2);
            }
        }

        return count;
    }
}