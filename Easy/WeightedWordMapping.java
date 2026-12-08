class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        
        StringBuilder res = new StringBuilder();
        
        for(String i : words){
            int sum = 0;
            for(int j = 0; j < i.length(); j++){
                char val = i.charAt(j);
                sum += weights[ (int) (val - 'a') ];
            }
            sum %= 26;
            char ch = (char) ('z' - sum);
            res.append(ch);
    
        }
        return res.toString();

    }
}
