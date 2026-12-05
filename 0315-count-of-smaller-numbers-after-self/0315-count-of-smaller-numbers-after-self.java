class Solution {
    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        int[] tree = new int[20002];
        int[] result = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            int index = nums[i] + 10001;
            result[i] = query(tree, index - 1);
            update(tree, index);
        }
        List<Integer> answer = new ArrayList<>();
        for (int count : result) {
            answer.add(count);
        }
        return answer;
    }
    private int query(int[] tree, int index) {
        int sum = 0;
        while (index > 0) {
            sum += tree[index];
            index -= index & -index;
        }
        return sum;
    }
        private void update(int[] tree, int index) {
        while (index < tree.length) {
            tree[index]++;
            index += index & -index;
        }
    }
}
