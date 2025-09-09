 public class Solution {
    public int rowWithMax1s(int arr[][]) {
        // code here
        int n=arr.length;
        int m=arr[0].length;
        int max=-1;
        int maxones=0;
        for(int i=0;i<n;i++){
            int low=0;
            int high=m-1;
            int first=m;
            while(low<=high){
                int mid=low+(high-low)/2;
                if(arr[i][mid]==1){
                    first=mid;
                    high=mid-1;
                }
                else{
                    low=mid+1;
                }
            }
            int onescount=m-first;
            if(onescount>maxones){
                maxones=onescount;
                max=i;
            }
        }
        return max;
    }
}