class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        int o = operations[0].length;
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i = 0; i < n; i++) {
            map.put(nums[i] , i);
        }
        for(int arr[] : operations) {
           int old = arr[0];
           int ne = arr[1];
           int idx = map.get(old);
           nums[idx] = ne;
           map.remove(old);
           map.put(ne , idx);
        }
        return nums;
    }
}