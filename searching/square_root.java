public class square_root {
    public static int floorSqrt(int n) {
        // code here
        int low=0;
        int ans=0;
        int high=n;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(mid*mid<=n){  //for cube root if((long)mid*mid*mid<=n)
                ans=mid;
                low=mid+1;
            }
            else{
                high=mid-1;
            }
            
        }
        return ans;
    }
    
    
}
