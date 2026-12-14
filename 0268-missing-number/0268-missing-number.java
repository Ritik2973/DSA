class Solution {
    public int missingNumber(int[] arr) {
        int sum=0;
        int n=arr.length;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }return n*(n+1)/2-sum; 
        
    }
}