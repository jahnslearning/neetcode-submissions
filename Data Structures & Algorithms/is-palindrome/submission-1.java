class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                sb.append(Character.toLowerCase(c));
            }
        }

        String result = sb.toString();
        String reversed = sb.reverse().toString();
        return reversed.equals(result);

                
        
    }
}
