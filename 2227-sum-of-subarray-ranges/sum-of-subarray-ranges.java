class Solution {

    // Next smaller to left (index), -1 if none
    private int[] getNSL(int[] arr, int n) {
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) // strictly greater gets popped
                st.pop();

            result[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        return result;
    }

    // Next smaller to right (index), n if none
    private int[] getNSR(int[] arr, int n) {
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) // non-strictly greater gets popped
                st.pop();

            result[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        return result;
    }

    // Next greater to left (index), -1 if none
    private int[] getNGL(int[] arr, int n) {
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] < arr[i]) // strictly smaller gets popped
                st.pop();

            result[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        return result;
    }

    // Next greater to right (index), n if none
    private int[] getNGR(int[] arr, int n) {
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] <= arr[i]) // non-strictly smaller gets popped
                st.pop();

            result[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        return result;
    }

    // Sum of all subarray minimums
    private long sumSubarrayMins(int[] arr, int n) {
        int[] NSL = getNSL(arr, n);
        int[] NSR = getNSR(arr, n);

        long sum = 0;

        for (int i = 0; i < n; i++) {
            long left = i - NSL[i];  // choices for left end
            long right = NSR[i] - i; // choices for right end

            sum += (long) arr[i] * left * right;
        }

        return sum;
    }

    // Sum of all subarray maximums
    private long sumSubarrayMaxs(int[] arr, int n) {
        int[] NGL = getNGL(arr, n);
        int[] NGR = getNGR(arr, n);

        long sum = 0;

        for (int i = 0; i < n; i++) {
            long left = i - NGL[i];  // choices for left end
            long right = NGR[i] - i; // choices for right end

            sum += (long) arr[i] * left * right;
        }

        return sum;
    }

    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        // sum(max - min) = sum(max) - sum(min)
        return sumSubarrayMaxs(nums, n) - sumSubarrayMins(nums, n);
    }
}