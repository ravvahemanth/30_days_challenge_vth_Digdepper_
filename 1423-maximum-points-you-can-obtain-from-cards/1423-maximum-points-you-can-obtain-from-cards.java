class Solution {
    public int maxScore(int[] arr, int k) {

        
        int max=0;
        int leftsum=0;
        int rightsum=0;


        for(int i=0;i<k;i++) leftsum+=arr[i];
        max=leftsum;

        int r_idx=arr.length-1;

        for(int i=k-1;i>=0;i--){

            leftsum=leftsum-arr[i];
            rightsum=rightsum+arr[r_idx];
            r_idx=r_idx-1 ;


            max=Math.max(max,rightsum+leftsum);
        }

        return max;
        
    }
}