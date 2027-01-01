
class Solution {
    public List<List<String>> partition(String s) {

        List<List<String>> ans = new ArrayList<>();

        helper(s, 0, new ArrayList<>(), ans);

        return ans;
    }

    public void helper(String s, int index,
                       List<String> current,
                       List<List<String>> ans) {

        // Base case
        if (index == s.length()) {
            ans.add(new ArrayList<>(current));
            return;
        }

        // Try all possible substrings
        for (int i = index; i < s.length(); i++) {

            String sub = s.substring(index, i + 1);

            if (isPalindrome(sub)) {

                current.add(sub);

                helper(s, i + 1, current, ans);

                // Backtracking
                current.remove(current.size() - 1);
            }
        }
    }

    public boolean isPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
