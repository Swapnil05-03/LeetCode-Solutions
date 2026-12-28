class Solution {
    public long findPermutationDifference(String s, String t) {
        int n = s.length();
        int[] count = new int[26];
        for(int i = 0; i < n; i++){
            count[t.charAt(i) - 'a']++;
        }
        String[] ans = {s , t};
        int[][] pos = new int[26][];
        for(int i = 0; i < 26; i++){
            pos[i] = new int[count[i]];
        }
        Arrays.fill(count , 0);
        for(int i = 0; i < n ; i++){
            int ch = ans[1].charAt(i) - 'a';
            pos[ch][count[ch]++] = i;
        }
        Arrays.fill(count , 0);
        long sum = 0;
        for(int i = 0; i < n; i++){
            int ch = ans[0].charAt(i) - 'a';
            int j = pos[ch][count[ch]++];
            sum += Math.abs(i-j);
        }
        return sum;
    }
}