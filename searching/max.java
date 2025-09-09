
public class max{
    public static void main(String[] args) {
        int mat[][]={{0,0,0,1},{0,1,1,1},{0,0,1,1},{1,1,1,1}};
        int n=mat.length;
        int m=mat[0].length;
        int maxrow=-1;
        int minindex=m;
        for(int i=0;i<n;i++){
            int low=0;
            int high=m-1;
            int fs=m;
            while(low<=high){
              int mid=low+(high-low)/2;
              if(mat[i][mid]==1){
                fs=mid;
                high=mid-1;
              }
              else{
                low=mid+1;
              }
            }
            if(fs<minindex){
                minindex=fs;
                maxrow=i;
            }
        }
        System.out.println(maxrow);
        
        
    }
}