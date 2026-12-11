class Solution {
    public List<List<Integer>> permute(int[] nums) {
        

        List<List<Integer>> ans = new ArrayList<>();

        helper(nums, new ArrayList<Integer>(), ans, 0);

        return ans;
    }

    public static void helper(int[] nums, List<Integer> list, List<List<Integer>> ans, int i){
        if(i==nums.length){
            List<Integer> newlist = new ArrayList<>();
            for(int x=0; x<nums.length; x++){
                newlist.add(nums[x]);
            }
            ans.add(newlist);
            return;
        }

        for(int j=i; j<nums.length; j++){
            swap(nums, i, j);
            helper(nums, list, ans, i+1);
            swap(nums, i, j);
        }
    }

    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
