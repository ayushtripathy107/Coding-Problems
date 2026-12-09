class Solution {
    public List<List<Integer>> largeGroupPositions(String s) {
        List<List<Integer>> result = new ArrayList<>();
        int start = 0;

        for (int i = 0; i < s.length(); i++) {
            // Check if we are at the end of the string or the next character is different
            if (i == s.length() - 1 || s.charAt(i) != s.charAt(i + 1)) {
                // If the group has 3 or more characters, record its [start, end] interval
                if (i - start + 1 >= 3) {
                    result.add(Arrays.asList(start, i));
                }
                // Move start to the beginning of the next group
                start = i + 1;
            }
        }

        return result;
    }
}
