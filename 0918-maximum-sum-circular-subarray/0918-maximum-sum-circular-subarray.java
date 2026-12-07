class Solution {
    public int maxSubarraySumCircular(int[] arr) {
        int sum=0;
        int maxsum=Integer.MIN_VALUE;
        int minsum=Integer.MAX_VALUE;
        int totalsum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
            totalsum=totalsum+arr[i];
            maxsum=Math.max(sum,maxsum);
            if(sum<0){
                sum=0;
            }

        }sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
            minsum=Math.min(sum,minsum);
            if(sum>0){
                sum=0;
            }
        }
        if(maxsum<0){
            return maxsum;
        }
        return Math.max(maxsum,totalsum-minsum); 
        
        
    }
}


