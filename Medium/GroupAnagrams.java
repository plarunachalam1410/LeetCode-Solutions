class Solution {
    public List<List<String>> groupAnagrams(String[] strs) 
    {
        HashMap <String, List<String>> am = new HashMap<>();

        for( String s : strs){
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            String ss = new String (arr);

        if(!am.containsKey(ss)){
            am.put(ss,new ArrayList<>());
        }

        am.get(ss).add(s); 
        }

        return new ArrayList<>(am.values());
    }
}
