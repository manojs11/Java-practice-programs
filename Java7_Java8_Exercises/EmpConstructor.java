
//--------------------------------------Parameterized Constructor------------------------------------

// public class EmpConstructor{

//     String name;

//     public EmpConstructor(String name){
//         this.name =name;
//     }

//     public void demoUser(){
//         System.out.println("Name :"+name);
//     }
//     public static void main(String[] args) {

//         EmpConstructor obj = new EmpConstructor("Santhosh");

//         obj.demoUser();
        
//     }
// }

//-----------------------------------default Constructor-----------------------------------------

// public class EmpConstructor{
//     public void demouser(){
//         System.out.println("This is for default constructor!!!");
//     }
//     public static void main(String[] args) {
//         EmpConstructor obj=new EmpConstructor();
//         obj.demouser();
//     }
// }


//----------------------------------------Bank Statement-----------------------------------------------
// import java.util.*;

// class BankStatement {

//     int balance;
//     Scanner sc = new Scanner(System.in);

//     // Constructor
//     BankStatement(int balance) {
//         this.balance = balance;
//     }

//     public void checkBalance() {
//         System.out.println("Current Balance: " + balance);
//     }

//     public void deposit() {
//         System.out.println("Enter Amount to Deposit:");
//         int amount = sc.nextInt();

//         balance = balance + amount;

//         System.out.println("Amount Deposited Successfully");
//         System.out.println("Current Balance: " + balance);
//     }

//     public void withdrawal() {
//         System.out.println("Enter Amount to Withdraw:");
//         int amount = sc.nextInt();

//         if (amount > balance) {
//             System.out.println("Insufficient Balance");
//         } else {
//             balance = balance - amount;

//             System.out.println("Amount Withdrawn Successfully");
//             System.out.println("Current Balance: " + balance);
//         }
//     }
// }

// public class EmpConstructor {

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

        

//         // Constructor Call
//         BankStatement bank = new BankStatement(0);

//         while (true) {

//             System.out.println("\n1. Withdrawal");
//             System.out.println("2. Deposit");
//             System.out.println("3. Check Balance");
//             System.out.println("4. Exit");

//             System.out.print("Choose Service: ");
//             int choice = sc.nextInt();

//             if (choice == 1) {
//                 bank.withdrawal();
//             } 
//             else if (choice == 2) {
//                 bank.deposit();
//             } 
//             else if (choice == 3) {
//                 bank.checkBalance();
//             } 
//             else if (choice == 4) {
//                 System.out.println("Thank You!");
//                 break;
//             } 
//             else {
//                 System.out.println("Invalid Choice");
//             }
//         }

//         sc.close();
//     }
// }



public class EmpConstructor{

    int Product_id;
    String Name;
    String Product_Name;
    int price;

    public void product_info(int Product_id,String Name,String Product_Name,int price){
        this.Product_id=Product_id;
        this.Name=Name;
        this.Product_Name=Product_Name;
        this.price=price;
    }
    public void Product_gst(){
        System.out.println("----------------GST Calculation------------");
        System.out.println("Product_id:"+Product_id +"\n"+"Name:"+Name+"\n"+"ProductName:"+Product_Name);

        int gst = (price * 2) / 100;
        int finalAmount = price + gst;

        System.out.println("\nPrice : " + price);
        System.out.println("GST (2%) : " + gst);
        System.out.println("-------------------");
        System.out.println("Product Final Price:"+finalAmount);
    }


    public static void main(String[] args) {
        

        EmpConstructor obj=new EmpConstructor();
        obj.product_info(101,"Manoj","Laptop",35000);
        obj.Product_gst();
    }
}























