
import java.util.Scanner;

public class printIncDec {
    public static void main(String[] args) {
        System.out.print("enter a number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printIncDec(n,1);
    }
    public static void printIncDec(int n,int i) {
        if(i > n) return;
        System.out.println(i);
        printIncDec(n, i+1);
        System.out.println(i);
    }

}
