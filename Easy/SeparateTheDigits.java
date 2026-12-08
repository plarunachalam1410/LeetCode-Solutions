class Solution {
    public int[] separateDigits(int[] nums) {
        
        StringBuilder word = new StringBuilder();

        for(int i : nums){
            word.append(i);
        }

        char[] ch  = word.toString().toCharArray();

        int l = ch.length;

        int[] arr = new int[l];

        for(int i = 0 ; i < l; i++){
            int val = ch[i] - '0';
            arr[i] = val;
        }

        return arr;
    }
}
