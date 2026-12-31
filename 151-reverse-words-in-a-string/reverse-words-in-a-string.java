class Solution {

    private void reverse(char[] s, int l, int r) {
        while (l < r) {
            char temp = s[l];
            s[l] = s[r];
            s[r] = temp;

            l++;
            r--;
        }
    }

    public String reverseWords(String s) {
        char[] arr = s.toCharArray();
        int n = arr.length;

        // Step 1: Reverse the whole string
        reverse(arr, 0, n - 1);

        int i = 0;
        int l = 0, r = 0;

        while (i < n) {

            // Copy characters of the current word
            while (i < n && arr[i] != ' ') {
                arr[r++] = arr[i++];
            }

            if (l < r) {

                // Reverse the individual word
                reverse(arr, l, r - 1);

                // Add space if there is room
                if (r < n) {
                    arr[r++] = ' ';
                }

                l = r;
            }

            i++;
        }

        // Remove trailing space
        if (r > 0 && arr[r - 1] == ' ') {
            r--;
        }

        return new String(arr, 0, r);
    }
}