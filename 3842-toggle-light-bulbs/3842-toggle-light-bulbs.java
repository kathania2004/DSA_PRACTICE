class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> list = new ArrayList<>();
        int n = bulbs.size();
        
        for(int i = 0;i < n;i++){
            int num = bulbs.get(i);
            if(!(list.contains(num))){
                list.add(num);
            }else{
                list.remove(Integer.valueOf(num));
            }   
        }
        Collections.sort(list);
        return list;
    }
}