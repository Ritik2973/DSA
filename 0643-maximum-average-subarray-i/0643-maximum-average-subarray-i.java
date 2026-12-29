class Solution {
    public double findMaxAverage(int[] arr, int k) {
        int sum=0;
        int maxi=Integer.MIN_VALUE;
        for(int i=0;i<k;i++){
            sum+=arr[i];
        }if(sum>maxi) maxi=sum;
        for(int i=k;i<arr.length;i++){
            sum=sum+arr[i]-arr[i-k];
            if(sum>maxi) maxi=sum;
        }return (double) maxi/k;
    }
}