
import java.util.*;

public class Employee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your Age");

        int age = sc.nextInt();

        if (age >= 18) {
            System.out.println("your are Eligible");
        } else {
            System.out.println("your Not Eligible");
        }

        System.out.println("Enter your Days");

        int days = sc.nextInt();

        if (days == 1) {
            System.out.println("Sunday");
        } else if (days == 2) {
            System.out.println("Monday");
        } else if (days == 3) {
            System.out.println("Wednesday");
        } else if (days == 4) {
            System.out.println("Thursday");
        } else if (days == 5) {
            System.out.println("friday");
        } else if (days == 6) {
            System.out.println("Saturday");
        } else {
            System.out.println("Not Consider days");
        }

        System.out.println("Enter your height");
        int height = sc.nextInt();

        System.out.println("Enter your Weight");

        int weight = sc.nextInt();

        if (height >= 150) {
            if (weight >= 60) {
                System.out.println("Your Eligible Army Selection");
            } else {
                System.out.println("Unfit your weight");
            }
        } else {
            System.out.println("Unfit your height");
        }

        System.out.println("Enter your Acceptance ");

        boolean accept = sc.nextBoolean();

        String result = accept ? "yes" : "false";

        System.out.println(result);

        System.out.println("For loop");

        for (int i = 0; i <= 10; i++) {
            System.out.println(i);
        }

        System.out.println("While loop");

        int j = 0;

        while (j <= 10) {
            System.out.println(j);

            if (j == 4) {
                // break;
                continue;
            }

            j++;
        }

        System.out.println("Do while");

        int z = 0;

        do {
            System.out.println(z);
            z++;

        } while (z <= 10);

        System.out.println("Enter you A and B value");

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Enter Arithmetic Operation");

        System.out.println(" 1) ADD \n 2) SUB \n 3)DIV  \n 4)MULTI");

        int key = sc.nextInt();

        switch (key) {
            case 1:

                System.out.println("Addition :" + (a + b));

                break;

            case 2:
                System.out.println("Subraction :" + (a - b));

                break;

            case 3:
                System.out.println("Divition :" + (a / b));
                break;
            case 4:
                System.out.println("Multiplicsation :" + (a * b));
                break;
            default:
                System.out.println("Data Not Satisfied");
                break;
        }

        sc.close();

    }
}
