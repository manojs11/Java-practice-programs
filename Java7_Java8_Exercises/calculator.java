import java.util.*;

public class calculator {

    public void calc(int a, int b, String name) {
        while (true) {
            System.out.println("--------------------------------------------------------------------");
            System.out.println("Enter the Arithmetic Operation:");
            System.out.println("1.Addition \n2.Subtraction \n3.Multiplication \n4.division \n5.Exit");
            Scanner sc = new Scanner(System.in);
            int key = sc.nextInt();

            switch (key) {
                case 1:
                    System.out.println("Addition:" + (a + b));
                    break;
                case 2:
                    System.out.println("Subtraction:" + (a - b));
                    break;
                case 3:
                    System.out.println("Multiplication:" + (a * b));
                    break;
                case 4:
                    System.out.println("division:" + (a / b));
                    break;
                case 5:
                    System.out.println("Thank you!!"+name);
                    return;
                default:
                    System.out.println("Data not defined....");
                    break;
            }        
        }
    }
    public static void main(String[] args) {

        calculator obj = new calculator();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Two Value:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Enter you name:");
        String name=sc.next();
        obj.calc(a, b,name);

    }




}
