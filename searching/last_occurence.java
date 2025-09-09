import java.util.Arrays;
import java.util.Scanner;

public class last_occurence {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }
        int target=sc.nextInt();
        Arrays.sort(arr);
        int low=0;
        int high=n-1;
        
        
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                ans=mid;
                low=mid+1;
            }
            else if(arr[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        if(ans!=-1){
            System.out.println(arr[ans]+"found at index"+ans);
        }
        else{
            System.out.print("not found");
        }
    }

    
}
