class Solution {
    public int countOdds(int low, int high) {
        int l = high - low +1;
        if(high%2 != 0 && low%2 != 0){
            return(l/2) +1;
        }
        return l/2;
    }
}