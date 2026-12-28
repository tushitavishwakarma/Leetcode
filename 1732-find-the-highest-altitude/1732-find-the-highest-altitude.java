class Solution {
    public int largestAltitude(int[] gain) {
    int sum =0;
    int max =0;

     int n = gain.length;
    int[] pre = new int[n];
       for(int i =0 ; i<n;i++){
            sum = sum +gain[i];
            pre[i]=sum;
        }

        for(int i =0;i<n;i++){
            max= Math.max(max,pre[i]);
        }
        return max;

    }
}