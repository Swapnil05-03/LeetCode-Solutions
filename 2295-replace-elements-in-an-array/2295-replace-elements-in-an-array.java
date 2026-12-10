
class Solution {
    public int[] arrayChange(int[] nums, int[][] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        for(int i = 0; i < n; i++){
            map.put(nums[i], i);
        }
        for(int i = 0; i < arr.length; i++){

            int oldVal = arr[i][0];
            int newVal = arr[i][1];

            int idx = map.get(oldVal);

            nums[idx] = newVal;

            map.remove(oldVal);
            map.put(newVal, idx);
        }

        return nums;
    }
}
