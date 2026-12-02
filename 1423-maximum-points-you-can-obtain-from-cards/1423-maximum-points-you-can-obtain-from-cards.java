class Solution {
    public int maxScore(int[] arr, int k) {
        

        int leftsum=0;
        int rightsum=0;

        int max=0;


        for(int i=0;i<k;i++) leftsum+=arr[i];

        max=leftsum;

        int r_indx=arr.length-1;


        for(int i=k-1;i>=0;i--){

            leftsum=leftsum-arr[i];
            rightsum=rightsum+arr[r_indx];
            r_indx--;


            max=Math.max(max,leftsum+rightsum);
        }

        return max;
    }
}