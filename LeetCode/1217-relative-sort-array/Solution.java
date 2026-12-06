class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
     HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Step 2: Create result array
        int[] result = new int[arr1.length];
        int index = 0;

        // Step 3: Follow arr2 order
        for (int num : arr2) {

            if (map.containsKey(num)) {

                int count = map.get(num);

                for (int i = 0; i < count; i++) {
                    result[index++] = num;
                }

                map.remove(num);
            }
        }

        // Step 4: Sort remaining elements
        List<Integer> remaining = new ArrayList<>();

        for (int num : map.keySet()) {
            int count = map.get(num);

            for (int i = 0; i < count; i++) {
                remaining.add(num);
            }
        }

        Collections.sort(remaining);

        // Step 5: Add remaining elements
        for (int num : remaining) {
            result[index++] = num;
        }
        return result;
    }
}