import java.util.*;
public class rotated_minimum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int min=Integer.MAX_VALUE;
        int low=0;
        int high=n-1;
        while(low<=high){
            int mid=low+(high - low) / 2;
            if(arr[low]<arr[mid]){
               min=Math.min(arr[low],min);
               low=mid+1;
            }
            else{
                min=Math.min(arr[mid],min);
                high=mid-1;
            }
        }
        System.out.println(min);
    }
    
}
