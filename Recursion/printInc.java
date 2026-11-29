
import java.util.Scanner;

public class printInc {
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printIncreasing(n);
    }
    public static void printIncreasing(int n) {
        if(n == 0) return;
        printIncreasing(n-1);
        System.out.println(n);
        
    }
}
