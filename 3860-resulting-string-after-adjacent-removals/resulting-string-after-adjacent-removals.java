class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (st.length() > 0) {
                int diff = Math.abs(st.charAt(st.length() - 1) - ch);
                if (diff == 1 || diff == 25) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }

            st.append(ch);
        }

        return st.toString();
    }
}