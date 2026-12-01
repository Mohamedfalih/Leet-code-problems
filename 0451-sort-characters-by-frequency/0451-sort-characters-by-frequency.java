class Solution {
    public String frequencySort(String s) {
        
        Map<Character , Integer> map = new HashMap<>();

        for(int i = 0 ; i < s.length() ; i++){
            map.put(s.charAt(i) , map.getOrDefault(s.charAt(i),0)+1);
        }


        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> (b[1]-a[1]));

        for(char k : map.keySet()){
            pq.offer(new int[]{ k , map.get(k)});
        }

        String result = "";

        while(!pq.isEmpty()){
            int[] ans = pq.poll();
            
            while(ans[1]-- > 0){
                result += (char) ans[0];
            }
        }
        return result;

    }
}