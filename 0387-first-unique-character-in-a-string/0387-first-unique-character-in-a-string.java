class Solution {
    public int firstUniqChar(String s) {
        
        Map<Character , Integer> freq = new LinkedHashMap<>();
        Map<Character , Integer> index = new LinkedHashMap<>();

        for(int i = 0 ; i < s.length() ; i++){
            freq.put(s.charAt(i) , freq.getOrDefault(s.charAt(i) , 0) + 1 );
            index.put(s.charAt(i) , i);
        }

        for(char a : freq.keySet()){
            if(freq.get(a) == 1 ){
                return index.get(a);
            }
        }

        return -1;

        
    }
}