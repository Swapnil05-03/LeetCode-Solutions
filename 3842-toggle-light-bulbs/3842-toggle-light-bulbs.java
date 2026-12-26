class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> arr = new ArrayList<>();
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int ele : bulbs){
            map.put(ele , map.getOrDefault(ele , 0)+1);
        }
        for(int ele : map.keySet()){
            if(map.get(ele) % 2 != 0) arr.add(ele);
        }
        Collections.sort(arr);
        return arr;
    }
}