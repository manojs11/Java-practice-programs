// import java.util.InputMismatchException;
// import java.util.Scanner;

// public class Exceptionhandling {
//     public static void main(String[] args) {
//         try {
//             int result = 10 / 0;
//             System.out.println(result);
//         }
//         catch (ArithmeticException e) {
//             System.out.println("ArithmeticException Handled");
//         }
//         finally {
//             System.out.println("Finally block executed for ArithmeticException");
//         }

//         System.out.println("-----------------------------------------------------------");
//         System.out.println(" ");

//         try {
//             String name = null;
//             System.out.println(name.length());
//         }
//         catch (NullPointerException e) {
//             System.out.println("NullPointerException Handled");
//         }
//         finally {
//             System.out.println("Finally block executed for NullPointerException");
//         }
//         System.out.println("-----------------------------------------------------------");
//         System.out.println(" ");

//         try {
//             int arr[] = {10, 20, 30};
//             System.out.println(arr[5]);
//         }
//         catch (ArrayIndexOutOfBoundsException e) {
//             System.out.println("ArrayIndexOutOfBoundsException");
//         }
//         finally {
//             System.out.println("Finally block executed for ArrayIndexOutOfBoundsException");
//         }

//         System.out.println("-----------------------------------------------------------");
//         System.out.println(" ");

//         try {
//             String str = "abc";
//             System.out.println(Integer.parseInt(str));
//         }
//         catch (NumberFormatException e) {
//             System.out.println("NumberFormatException");
//         }
//         finally {
//             System.out.println("Finally block executed for NumberFormatException");
//         }

//         System.out.println("-----------------------------------------------------------");
//         System.out.println(" ");

//         try {
//             String str = "Java";
//             System.out.println(str.charAt(10));
//         }
//         catch (StringIndexOutOfBoundsException e) {
//             System.out.println("StringIndexOutOfBoundsException");
//         }
//         finally {
//             System.out.println("Finally block executed for StringIndexOutOfBoundsException");
//         }

//         System.out.println("-----------------------------------------------------------");
//         System.out.println(" ");

//         try {
//              Scanner sc = new Scanner(System.in);
//              System.err.println("Enter the age:");
//              int age = sc.nextInt();
//         } 
//         catch (InputMismatchException e) {
//             System.out.println("InputMismatchException");
//         }
//         finally {
//             System.out.println("Finally block executed for InputMismatchException");
//         }

//         System.out.println("-----------------------------------------------------------");
//         System.out.println(" ");

//         try {
//              Object obj = "Java";
//              Integer num = (Integer) obj;
//         } 
//         catch (ClassCastException e) {
//             System.out.println("ClassCastException");
//         } 
//         finally {
//             System.out.println("Finally block executed for ClassCastException");
//         }

//         System.out.println("-----------------------------------------------------------");
//         System.out.println(" ");

//         try {
//              Thread t = new Thread();
//              t.setPriority(20);
//         } 
//         catch (IllegalArgumentException e) {
//             System.out.println("IllegalArgumentException");
//         } 
//         finally {
//             System.out.println("Finally block executed for IllegalArgumentException");
//         }

//         System.out.println("-----------------------------------------------------------");
//         System.out.println(" ");

//         try {
//              int arr[] = new int[-5];
//         } 
//         catch (NegativeArraySizeException e) {
//             System.out.println("NegativeArraySizeException");
//         } 
//         finally {
//             System.out.println("Finally block executed for NegativeArraySizeException");
//         }

//         System.out.println("-----------------------------------------------------------");
//         System.out.println(" ");
//     }
// }


// public class Exceptionhandling{
//     public static void main(String[] args) {
//         try {
//             int age = 0;

//             if (age >= 18) {
//                 System.out.println("you are eligible...");
//             }
//             // else if(age>=0){
//             //     throw new ArithmeticException("Enter valid key");
//             // }
//             // else if(age<=0){
//             //     throw new RuntimeException("Runtime Exception Called!");
//             // }
//             else{
//                 throw new IllegalArgumentException("Data Not Founded Exception");
//             }
//         } 
//         catch (Exception ex) {
//             ex.printStackTrace();
//         }
//     }
// }

// import java.io.FileReader;
// import java.io.IOException;
// import java.sql.SQLException;

// public class Home {
//      public static void processData() throws IOException, SQLException {

//         // May throw IOException
//         FileReader file = new FileReader("data.txt");

//         // Simulating a database error
//         throw new SQLException("Database connection failed");
//     }

//     public static void main(String[] args) {
//          try {
//             processData();
//         } catch (IOException e) {
//             System.out.println("File error: " + e.getMessage());
//         } catch (SQLException e) {
//             System.out.println("Database error: " + e.getMessage());
//         }
//     }}


import java.sql.SQLDataException;

public class Home{
    public static void main(String[] args)throws IllegalAccessError,RuntimeException,SQLDataException{
        int a =12;
        if(a==10){
            System.out.println(true);
        }else{
            throw new RuntimeException("Data Not Founded ");
        }
    }
}