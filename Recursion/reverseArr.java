package Recursion;
import java.util.Scanner;

public class reverseArr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i = 0;i < arr.length;i++){
            arr[i] = sc.nextInt();
        }
        displayArrRev(arr,0);
    }
    public static void displayArrRev(int[]arr,int idx){
        displayArrRev(arr, idx+1);
        System.out.println(arr[idx]);
    }
}
