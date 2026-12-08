class Solution {
    public int reverseDegree(String s) {
        
        int val = 0;
        for(int i = 0 ; i < s.length(); i++){
            val += (123 - (int) s.charAt(i)) * (i + 1);
        }
        return val;
    }
}
