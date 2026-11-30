class Solution {
    int[] countGreater(int arr[], int indices[]) {
        int n = arr.length;
        int q = indices.length;
        int[] ans = new int[q];
        for(int i = 0; i < q; i++) {
            int idx = indices[i];
            int target = arr[idx];
            int count = 0;
            for(int j = idx + 1; j < n; j++) {
                if(arr[j] > target) {
                    count++;
                }
            }
            ans[i] = count;
        }
        return ans;
    }
}
