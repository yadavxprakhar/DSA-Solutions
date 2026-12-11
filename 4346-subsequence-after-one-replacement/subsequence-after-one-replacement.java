class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int exact = 0, fixed = 0;

        for (int idx = 0; idx < t.length(); idx++) {
            char c = t.charAt(idx);
            int next = fixed;
            if (fixed < n && c == s.charAt(fixed)) next = fixed + 1;
            next = Math.max(next, exact + 1);

            if (exact < n && c == s.charAt(exact)) exact++;
            fixed = next;
        }

        return fixed >= n;
    }
}