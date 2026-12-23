class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        Arrays.fill(last, -1);

        long result = 0;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            long leftStart = i - last[ch];
            long rightEnd = n - i;

            result += leftStart * rightEnd;

            last[ch] = i;
        }

        return result;
    }
}