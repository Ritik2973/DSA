class Solution {
    public int findMaxConsecutiveOnes(int[] arr) {
        int maxcount=0;
        int currcount=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
            currcount++;
        }else{
            if(currcount>maxcount) maxcount=currcount;
            currcount=0;
        }

        }return Math.max(maxcount,currcount);
        


        
    }
}