class Solution {
    public int lengthOfLongestSubstring(String s) {
        // Array to store the last seen index of each ASCII character
        int[] lastSeenAt = new int[128];
        
        // Fill the array with -1 to indicate characters we haven't seen yet
        Arrays.fill(lastSeenAt, -1);
        
        int left = 0;
        int maxLength = 0;
        
        for (int right = 0; right < s.length(); right++) {
            char currentChar = s.charAt(right);
            
            // If we've seen this character before AND it's inside our current window
            if (lastSeenAt[currentChar] >= left) {
                // Instantly jump the left pointer right past the duplicate
                left = lastSeenAt[currentChar] + 1;
            }
            
            // Update the character's most recent index
            lastSeenAt[currentChar] = right;
            
            // Calculate the current window size
            maxLength = Math.max(maxLength, right - left + 1);
        }
        
        return maxLength;
    }
}