class Solution {
    public List<List<Integer>> findWinners(int[][] matches) {

        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        List<List<Integer>> list = new ArrayList<>();

        HashMap<Integer,Integer> map = new HashMap<>();
        HashMap<Integer,Integer> map1 = new HashMap<>(); 

         for(int i=0;i<matches.length;i++){
            int looser = matches[i][1];
            map.put(looser,map.getOrDefault(looser,0)+1);
         }

         for(int i=0;i<matches.length;i++){
            int winner = matches[i][0];
            map1.put(winner,map1.getOrDefault(winner,0)+1);
         }

         for(int num:map1.keySet()){
            if(!map.containsKey(num)){
                list1.add(num);
            }
         }

         for(int num:map.keySet()){
            if(map.get(num)==1){
                list2.add(num);
            }
         }

         Collections.sort(list1);
         Collections.sort(list2);

         list.add(list1);
         list.add(list2);

        return list;
    }
}