class Solution {
    public int uniqueMorseRepresentations(String[] words) {

        int count = 0;

        Map<Character, String> code = Map.ofEntries(
            Map.entry('a', ".-"),
            Map.entry('b', "-..."),
            Map.entry('c', "-.-."),
            Map.entry('d', "-.."),
            Map.entry('e', "."),
            Map.entry('f', "..-."),
            Map.entry('g', "--."),
            Map.entry('h', "...."),
            Map.entry('i', ".."),
            Map.entry('j', ".---"),
            Map.entry('k', "-.-"),
            Map.entry('l', ".-.."),
            Map.entry('m', "--"),
            Map.entry('n', "-."),
            Map.entry('o', "---"),
            Map.entry('p', ".--."),
            Map.entry('q', "--.-"),
            Map.entry('r', ".-."),
            Map.entry('s', "..."),
            Map.entry('t', "-"),
            Map.entry('u', "..-"),
            Map.entry('v', "...-"),
            Map.entry('w', ".--"),
            Map.entry('x', "-..-"),
            Map.entry('y', "-.--"),
            Map.entry('z', "--..")
        );

        Set<String> transform = new HashSet<>();

        
        for (int i = 0; i < words.length; i++) {

            String curr = words[i];
            StringBuilder w = new StringBuilder();

            for (int j = 0; j < curr.length(); j++) {
               
               w.append(code.get(curr.charAt(j)));

            }

            transform.add(w.toString());
            
        }

        return transform.size();
    }
}
