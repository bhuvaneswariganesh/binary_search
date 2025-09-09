public class n_root_m {
    public int nthRoot(int n, int m) {
        // code here
        int low=0;
        int high=m;
        while(low<=high){ // tc=o(log(m))
            int mid=low+(high-low)/2; 
            long prod=1;
            for(int i=1;i<=n;i++){// tc=o(n) total=
                prod=prod*mid;
            }
            if(prod==m){
                
                 return mid;
            }
            else if(prod<m){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
       return -1;
    }
    
}
