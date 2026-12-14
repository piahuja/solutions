class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> arr = new ArrayList<>();
        int highest = candies[0];
        for(int i = 1; i < candies.length; i++){
            if(candies[i] > highest)
                highest = candies[i];
        }
        for(int i = 0; i < candies.length; i++){
            if(candies[i] + extraCandies >= highest)
                arr.add(true);
            else 
                arr.add(false);
        }
        return arr;
    }
}