class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> listitems = new ArrayList<>();
        HashSet<List<Integer>> uniquetriplets = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            int target = -nums[i];
            HashSet<Integer> hs = new HashSet<>();
            for (int j = i + 1; j < nums.length; j++) {
                int third = target - nums[j];
                // System.out.println(target + "=" + nums[j] + "=" + third);
                if (hs.contains(third)) {
                    List<Integer> ls = new ArrayList<>();
                    ls.add(nums[i]);
                    ls.add(nums[j]);
                    ls.add(third);
                    Collections.sort(ls);
                    uniquetriplets.add(ls);
                }
                hs.add(nums[j]);
            }
        }
        for (List<Integer> ls : uniquetriplets) {
            listitems.add(ls);
        }
        return listitems;
    }
}