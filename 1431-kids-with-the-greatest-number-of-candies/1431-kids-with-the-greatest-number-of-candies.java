class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        ArrayList<Boolean> arr = new ArrayList<>();
        int ans = 0;
        int Max = 0;
        for (int i = 0; i < candies.length; i++) {
            Max = Math.max(Max, candies[i]);
        }
        for (int i = 0; i < candies.length; i++) {
            ans = (candies[i] + extraCandies);
            if (ans >= Max) {
                arr.add(true);
            } else {
                arr.add(false);
            }
        }
        return arr;

    }
}