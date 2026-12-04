class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        List<Integer> list  = new ArrayList<>();
        List<Integer> list1 = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();

        for(int num1:nums1){
            list1.add(num1);
        }
        
        for(int num2:nums2){
            set.add(num2);
        }

        for(int num:list1){
            if(set.contains(num)){
                if(!list.contains(num)){
                    list.add(num);
                }
            }
        }

        int[] arr = new int[list.size()];

        for(int i = 0; i < list.size(); i++){
            arr[i] = list.get(i);
        }
        return arr;
    }
}