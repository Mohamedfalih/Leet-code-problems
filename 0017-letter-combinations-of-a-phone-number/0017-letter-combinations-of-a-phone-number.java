class Solution {

    static void backtrack(int index , String digits , String[] phone , StringBuilder curr , List<String> result)
    {
        if(index == digits.length()){
            result.add(curr.toString());
            return;
        }
        
        int num = digits.charAt(index)-'0';

        String letters = phone[num];

        for(int i = 0 ; i < letters.length() ; i++){
            curr.append(letters.charAt(i));
            backtrack(index+1 , digits , phone , curr , result);
            curr.deleteCharAt(curr.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
        
        List<String> result = new ArrayList<>();

        if(digits.length() == 0) return result;

        String[] phone = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};

        backtrack(0 , digits , phone , new StringBuilder() , result);

        return result;
    }
}