class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer, Integer> mp = new HashMap<>();
        for(int i = 0; i<bulbs.size(); i++){
            int fetchedValue = mp.getOrDefault(bulbs.get(i), -1);
            if(fetchedValue == 1){
                mp.put(bulbs.get(i), 0);
            }else{
                mp.put(bulbs.get(i), 1);
            }
        }
        List<Integer> ans = new ArrayList<>();
        for(Map.Entry<Integer, Integer> item : mp.entrySet()){
            if(item.getValue() == 1){
                ans.add(item.getKey());
            }
        }
        Collections.sort(ans);
        return ans;
    }
}