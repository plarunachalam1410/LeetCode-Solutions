class Solution {
    public List<Integer> majorityElement(int[] nums) {
       int n = nums.length;
        List<Integer> me = new ArrayList<>();

        int candidate1 = -1, candidate2 = -1;
        int count1 = 0, count2 = 0;

        for (int num : nums) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
            else if (count1 == 0) {
                candidate1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                candidate2 = num;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        count1 = count2 = 0;
        for (int num : nums) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
        }

        if (count1 > n / 3) me.add(candidate1);
        if (count2 > n / 3) me.add(candidate2);

        return me;
    }
}
