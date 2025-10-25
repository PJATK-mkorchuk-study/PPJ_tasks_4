import java.util.Scanner;

public class Problem5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int count = 0;

        int multiplier = 1;
        while(count < n){
            for(int i = 1; i <= n; i++){
                System.out.printf("%4d", i * multiplier);
                if (i % n == 0) {
                    System.out.println();
                }
            }
            multiplier++;
            count++;
        }



    }
}
