class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res = new ArrayList<>();
        TreeSet<Integer> set = new TreeSet<>();
        Map<Integer, Integer> map = new HashMap<>();

        for(int ele: bulbs) {
            map.put(ele, map.getOrDefault(ele, 0)+1);
        }

        for(int ele: bulbs) {
            if(map.containsKey(ele)) {
                if(map.get(ele) % 2 == 1) {
                    set.add(ele);
                }
            }
        }

        for(int ele: set) {
            res.add(ele);
        }

        return res;
    }
}