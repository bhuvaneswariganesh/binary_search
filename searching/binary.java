import java.util.Arrays;
import java.util.Scanner;

public class binary{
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
        int mid=low+high/2;
        boolean found=false;
        while(low<=high){
            if(arr[mid]==target){
                System.out.println("found at "+mid);
                found =true;
                return;


            }
            else if(arr[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        if(!found){
            System.out.println("not found");
        }
    }
}