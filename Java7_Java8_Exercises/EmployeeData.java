import java.util.Scanner;

public class EmployeeData{
  

    public void DemoUser(int a , int b,String name){

     

       while (true) { 
          
           Scanner sc = new Scanner(System.in);


        System.out.println("1) Addition \n2) Subraction \n3) Multiplication \n4)Divition \n5)Exit ");
    
        int key = sc.nextInt();

        if(key ==1){
            System.out.println("Addition :"+(a+b));
        }
        else if(key ==2){
            System.out.println("Subraction :"+(a-b));
        }
        else if(key ==3){
            System.out.println("Multiplication :"+(a*b));
        }
        else if (key ==4)
        {
            System.out.println("Divition :"+(a/b));
        }
        else if(key == 5){
            System.out.println("Thank you ! "+name);
            break;

        }

        else{
            System.out.println("Not Consider Enter Valid key");
        }


       }}
    

   public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    
    EmployeeData obj = new EmployeeData();

      System.out.println("Enter a value ");
       int a=sc.nextInt();
       System.out.println("Enter b value");
       int b=sc.nextInt();
       System.out.println("Enter your name");

       String name = sc.next();

    obj.DemoUser(a,b,name);

   

       
   }
}