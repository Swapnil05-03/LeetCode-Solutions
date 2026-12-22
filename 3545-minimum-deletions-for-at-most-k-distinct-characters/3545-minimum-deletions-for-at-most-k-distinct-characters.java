class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        HashMap<Character, Integer> map = new HashMap<>();
        for(char ele : s.toCharArray()){
            map.put(ele, map.getOrDefault(ele, 0) + 1);
        }
        int size = map.size();
        if(size <= k) return 0;
        ArrayList<Integer> list = new ArrayList<>();
        for(char ele : map.keySet()){
            list.add(map.get(ele));
        }
        Collections.sort(list);
        int ans = 0;
        for(int i = 0; i < size-k; i++){
            ans += list.get(i);
        }
        return ans;
    }
}