
import java.util.*;

public class Sample {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("------------if else------------------------");
        System.out.println("Enter the age:");
        int age = sc.nextInt();
        if (age > 18) {
            System.out.println("you are eligible..");
        } else {
            System.out.println("you are not eligible");
        }

        System.out.println("-------------Else if ladder--------------------");

        System.out.println("Enter the days:");
        int days = sc.nextInt();

        if (days == 1) {
            System.out.println("Sunday");
        } else if (days == 2) {
            System.out.println("Monday");
        } else if (days == 3) {
            System.out.println("Tuesday");
        } else if (days == 4) {
            System.out.println("Wednesday");
        } else if (days == 5) {
            System.out.println("Thursday");
        } else if (days == 6) {
            System.out.println("Friday");
        } else if (days == 7) {
            System.out.println("Saturday");
        } else {
            System.out.println("Days Defined..");
        }

        System.out.println("-------------Nested IF--------------------");

        System.out.println("Enter the Height:");
        int height = sc.nextInt();
        System.out.println("Enter the Weight:");
        int Weight = sc.nextInt();

        if (height >= 150) {
            if (Weight >= 60) {
                System.out.println("you are eligible for Army...");
            } else {
                System.out.println("you are not eligible for your weight...");
            }
        } else {
            System.out.println("you are not eligible for your Height...");
        }

        System.out.println("-------------For Loop--------------------");

        for (int i = 0; i <= 5; i++) {
            System.out.println(i);
        }

        System.out.println("-------------While Loop--------------------");

        int j = 0;

        while (j <= 5) {
            System.out.println(j);
            j++;
        }

        System.out.println("-------------Do While Loop--------------------");

        int z = 0;

        do {
            System.out.println(z);
            z++;
        } while (z <= 10);

        System.out.println("-------------break--------------------");

        for (int i = 0; i <= 5; i++) {
            if (i == 3) {
                break;
            }
            System.out.println(i);
        }
        System.out.println("-------------Continue--------------------");

        for (int i = 0; i <= 5; i++) {
            if (i == 3) {
                continue;
            }
            System.out.println(i);
        }

        System.out.println("-------------switch-case--------------------");

        System.out.println("Enter Two values for A and B:");
        int a=sc.nextInt();
        int b=sc.nextInt();

        
        System.out.println("Enter the Arithmetic Operation:");
        System.out.println("1.Addition \n2.Subtraction \n3.Multiplication \n4.division");
        int key=sc.nextInt();

        switch (key) {
            case 1:
                System.out.println("Addition:"+(a+b));
                break;
            case 2:
                System.out.println("Subtraction:"+(a-b));
                break;
            case 3:
                System.out.println("Multiplication:"+(a*b));
                break;
            case 4:
                System.out.println("division:"+(a/b));
            default:
                System.out.println("Data not defined....");
        }

        sc.close();
    }
}
