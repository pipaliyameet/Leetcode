class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < bulbs.size(); i++) {
            int num = bulbs.get(i);

            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<Integer> li = new ArrayList<>();

        for (int key : map.keySet()) if(map.get(key) % 2 != 0) li.add(key);

        Collections.sort(li);

        return li;
    }
}