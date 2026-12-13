import java.util.*;
public class demo{
    //method types..

    
    public void saveuser(){
        System.out.println("This is for no arugument and no return type...");
    }
    public String agecal(int age){
        if(age>=18){
            return "You are eligible";
        }
        else{
            return "You are not eligible";
        }
    }

    public Integer addition(){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the A value:");
        int a=sc.nextInt();
        System.out.println("Enter the B value:");
        int b=sc.nextInt();
        return a+b;
    }

    public void dayscal(int days){
        switch (days) {
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("Monday");
                break;
            case 3:
                System.out.println("Tuesday");
                break;
            case 4:
                System.out.println("Wednesday");
                break;
            case 5:
                System.out.println("Thursday");
                break;
            case 6:
                System.out.println("Friday");
                break;
            case 7:
                System.out.println("Saturday");
                break;
            default:
                System.out.println("Days not defined..");
        }
    }

    public static void main(String[] args){
        demo d1=new demo();
        d1.saveuser();

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the age:");
        int age=sc.nextInt();
        System.out.println("This is for with arugument and with return type...\n"+ (d1.agecal(age)));

        System.out.println("Addition value:"+d1.addition());
        System.out.println("This is for without argument and with return type...");

        System.out.println("Enter the days:");
        int days=sc.nextInt();
        d1.dayscal(days);
        System.out.println("This is for with argument and without return type...");
    
    }
}