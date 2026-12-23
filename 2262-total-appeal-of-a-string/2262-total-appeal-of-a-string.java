class Solution {
    public long appealSum(String s) {
        long total = 0;
        long current = 0;
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            current += i - lastSeen[c];
            total += current;
            lastSeen[c] = i;
        }

        return total;
    }
}