import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //A

        /* int num = (int)(Math.random() * 25) + 10;
        System.out.println(num + ", " + Math.pow(num, 2) + ", " + Math.pow(num, 3));

         */

        //B
        /*
        int num1 = 0;
        int num2 = 0;
        System.out.print("Enter first number: ");
        num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        num2 = sc.nextInt();

        while(num1 != num2) {
            if(num1 > num2) {
                num1 = num1 - num2;
            } else {
                num2 = num2 - num1;
            }
        }
        System.out.println("The common divisor is: " + num1);

         */

        //C
        /*int num1 = 0;
        int num2 = 0;
        int sum = 0;
        System.out.print("Enter first number: ");
        num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        num2 = sc.nextInt();
        if(num2 < num1) {
            int tmp = num1;
            num1 = num2;
            num2 = tmp;

        }
        //first task
        for(int i = num1; i <= num2; i++) {
            sum += i;
        }

        System.out.println("The sum is: " + sum);

        //second task
        for(int i = num1; i <= num2; i++) {
            if(i % 3 == 0 || i % 5 == 0) {
                System.out.println(i);
            }
        }

         */

        //E
        /*int num;
        int count = 0;
        System.out.print("Enter a number: ");
        num = sc.nextInt();

        for(int i = 0; i < 32; i++) {
            if((num & 1) == 1) {
                count++;
            }
            num >>= 1;
        }
        System.out.println("Count of 1s: " + count);

         */

        //F

        int dice1 = 0;
        int dice2 = 0;

        while(dice1 + dice2 != 9) {
            dice1 = (int)((Math.random() * 9) + 1);
            dice2 = (int)((Math.random() * 9) + 1);
            System.out.println("Dice 1: " + dice1 + " Dice 2: " + dice2);
        }
    }
}
