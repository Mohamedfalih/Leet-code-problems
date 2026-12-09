class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        
        Set<String> set = new HashSet<>(wordList);

        if(!set.contains(endWord))
            return 0;

        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);
        set.remove(beginWord);

        int count = 1;

        while(!q.isEmpty()){
            int size = q.size();
            for(int k = 0 ; k < size ; k++){
                String word = q.poll();

                if(word.equals(endWord)){
                    return count;
                }

                char[] arr = word.toCharArray();

                for(int i = 0 ; i < arr.length ; i++){
                    char original = arr[i];

                    for(char c = 'a' ; c <= 'z' ; c++){
                        arr[i] = c;

                        String nextWord = new String(arr);

                        if(set.contains(nextWord)){
                            q.offer(nextWord);
                            set.remove(nextWord);
                        }
                    }
                    arr[i] = original;
                }
            }
            count++;
        }
        return 0;
    }
}