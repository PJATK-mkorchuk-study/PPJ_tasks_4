import java.util.Scanner;

public class Problem4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int max = sc.nextInt();
        int min = sc.nextInt();

        while(min != 0) {
            int tmp = sc.nextInt();
            if(tmp == 0) {
                break;
            }
            if(tmp > max) {
                max = tmp;
            } else if(tmp < min)
                min = tmp;
        }

        System.out.println("Max: " + max + ", min: " + min);
    }
}
