//Approach 2: Solving using Index by Index match.
//Time Complexity: O(m + n)

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int i = 0;

        for (String word : words) {
            for (char ch : word.toCharArray()) {
                if (i < n && ch == s.charAt(i)) {
                    i++;
                } else {
                    return false;
                }
            }
            if (i == n) {
                return true;
            }
        }
        return false; 
    }
}