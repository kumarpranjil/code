import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1);

        long totalAppeal = 0;

        for (int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';
            long leftChoices = i - lastPos[idx];
            long rightChoices = n - i;

            totalAppeal += leftChoices * rightChoices;
            lastPos[idx] = i;
        }

        return totalAppeal;
    }
}