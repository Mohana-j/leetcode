class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        Map<String, Integer> index1 = new HashMap<>();
            for (int i = 0; i < list1.length; i++) {
                index1.put(list1[i], i);
            }
            List<String> result = new ArrayList<>();
            int minSum = Integer.MAX_VALUE;
            for (int j = 0; j < list2.length; j++) {
                    if (index1.containsKey(list2[j])) {
                        int sum = index1.get(list2[j]) + j;

                        if (sum < minSum) {
                            result.clear();
                            result.add(list2[j]);
                            minSum = sum;
                        } else if (sum == minSum) {
                            result.add(list2[j]);
                        }
                    }
                }

                return result.toArray(new String[0]);
            }
        }