class Solution {
    public int countDistinct(int arr[]) {
        Set<Integer> distinct = new HashSet<>(arr.length * 2);
        for(int num : arr) {
            distinct.add(num);
        }
        return distinct.size();
    }
}