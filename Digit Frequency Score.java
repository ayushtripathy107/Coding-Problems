class Solution {
    public int digitFrequencyScore(int n) {
        int score = 0;
        n = Math.abs(n); // Ensures non-negative handling if needed
        
        while (n > 0) {
            score += n % 10; // Extract the last digit and add to score
            n /= 10;         // Remove the last digit
        }
        
        return score;
    }
}
