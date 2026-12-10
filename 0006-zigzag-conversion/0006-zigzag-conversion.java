class Solution {
    public String convert(String s, int numRows) {
        
        if(numRows == 1 || s.length() < numRows){
            return s;
        }

        StringBuilder[] rows = new StringBuilder[numRows];

        for(int i = 0 ; i < numRows ; i++){
            rows[i] = new StringBuilder();
        }

        int index = 0;
        int direction = 1;

        for(int i = 0 ; i < s.length() ; i++){
            rows[index].append(s.charAt(i));

            if(index == 0){
                direction = 1;
            }
            if(index == numRows-1){
                direction = -1;
            }

            index += direction;
        }

        StringBuilder result = new StringBuilder();
        for(int i = 0 ; i < rows.length ; i++){
            result.append(rows[i]);
        }
        return result.toString();
    }
}
//O(n) => Time
//O(n) => Space