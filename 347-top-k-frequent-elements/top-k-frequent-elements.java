class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer , Integer> list = new HashMap<>();
        for(int num : nums) {
            list.put(num , list.getOrDefault(num , 0) + 1);
        }
        ArrayList<Map.Entry<Integer , Integer>> entryList = new ArrayList<>(list.entrySet());
        Collections.sort(entryList , (a , b) -> b.getValue().compareTo(a.getValue()));
        int r[] = new int[k];
        for(int i = 0;i < k;i++) {
            r[i] = entryList.get(i).getKey();
        }
        return r;
    }
}