// interface 



// import java.util.*;

// interface Pumotech {

//     public void userDetails();

//     public void technicalImpl();

//     public void MockScore();

//     public void certification();
// }

// class User1 implements Pumotech {

//     @Override
//     public void userDetails() {

//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter your Name");
//         String name = sc.next();
//         System.out.println("Enter your Age");
//         int age = sc.nextInt();
//         System.out.println("Enter your Gender");
//         String gender = sc.next();
//         System.out.println("Enter cource Details");
//         String cource = sc.next();
//         System.out.println("----------------------------------------------------------------------------");
//         System.out.println("Name :" + name + "\n" + "Age :" + age + "\n" + "Gender :" + gender + "\n" + "Cource :" + cource);

//         // sc.close();

//     }

//     @Override
//     public void technicalImpl() {

//         int score = 8;
//         System.out.println("----------------------------------------------------------------------------");
//         System.out.println("Technical Score :" + score + " /10");

//         System.out.println("Rating :" + " * * * * *");

//     }

//     @Override
//     public void MockScore() {

//         int mock = 10;
//         System.out.println("----------------------------------------------------------------------------");
//         System.out.println("Technical Score :" + mock + " /10");

//     }

//     @Override
//     public void certification() {
//         System.out.println("----------------------------------------------------------------------------");
//         System.out.println("Certification Implemented !");
//     }

// }

// class User2 implements Pumotech {

//     @Override
//     public void userDetails() {

//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter your Name");
//         String name = sc.next();
//         System.out.println("Enter your Age");
//         int age = sc.nextInt();
//         System.out.println("Enter your Gender");
//         String gender = sc.next();
//         System.out.println("Enter cource Details");
//         String cource = sc.next();
//         System.out.println("----------------------------------------------------------------------------");
//         System.out.println("Name :" + name + "\n" + "Age :" + age + "\n" + "Gender :" + gender + "\n" + "Cource :" + cource);

        

//     }

//     @Override
//     public void technicalImpl() {

//         int score = 7;
//         System.out.println("----------------------------------------------------------------------------");
//         System.out.println("Technical Score :" + score + " /10");

//         System.out.println("Rating :" + " * * * * ");

//     }

//     @Override
//     public void MockScore() {

//         int mock = 6;
//         System.out.println("----------------------------------------------------------------------------");
//         System.out.println("Technical Score :" + mock + " /10");

//     }

//     @Override
//     public void certification() {
//         System.out.println("----------------------------------------------------------------------------");
//         System.out.println("Certification Implemented !");
//     }

// }

// class User3 implements Pumotech {

//     @Override
//     public void userDetails() {

//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter your Name");
//         String name = sc.next();
//         System.out.println("Enter your Age");
//         int age = sc.nextInt();
//         System.out.println("Enter your Gender");
//         String gender = sc.next();
//         System.out.println("Enter cource Details");
//         String cource = sc.next();
//         System.out.println("----------------------------------------------------------------------------");
//         System.out.println("Name :" + name + "\n" + "Age :" + age + "\n" + "Gender :" + gender + "\n" + "Cource :" + cource);

//     }

//     @Override
//     public void technicalImpl() {

//         int score = 9;
//         System.out.println("----------------------------------------------------------------------------");
//         System.out.println("Technical Score :" + score + " /10");

//         System.out.println("Rating :" + " * * * ");

//     }

//     @Override
//     public void MockScore() {

//         int mock = 10;
//         System.out.println("----------------------------------------------------------------------------");
//         System.out.println("Technical Score :" + mock + " /10");

//     }

//     @Override
//     public void certification() {
//         System.out.println("----------------------------------------------------------------------------");
//         System.out.println("Certification Implemented !");
//     }

// }

// public class Interconnection {

//     int data;

//     public static void main(String[] args) {

//         Interconnection interconnection = new Interconnection();
//         Scanner sc = new Scanner(System.in);
//         while (true) {
            
//             System.out.println("----------------------------------------------------------------------------");
//             System.out.println("choose the user:");
//             System.out.println("1) User1 \n2) User2 \n3) User3 \n4) Exit");
//             int key = sc.nextInt();

//             if (key == 1) {

//                 do {
//                     System.out.println("----------------------------------------------------------------------------");
//                     System.out.println("choose the info:");
//                     System.out.println("1) UserDetais \n2)technicalImpl \n3)MockScore \n4)Certification \n5)Exit from User1");

//                     interconnection.data = sc.nextInt();

//                     if (interconnection.data == 1) {
//                         User1 obj = new User1();
//                         obj.userDetails();
//                     } 
//                     else if (interconnection.data == 2) {
//                         User1 obj = new User1();
//                         obj.technicalImpl();
//                     }
//                     else if (interconnection.data == 3) {
//                         User1 obj = new User1();
//                         obj.MockScore();
//                     }
//                     else if (interconnection.data == 4) {
//                         User1 obj = new User1();
//                         obj.certification();
//                     }
//                     else if (interconnection.data == 5) {
//                         break;
//                     }
//                     else {
//                         System.out.println("Enter Valid Data");
//                     }
                   

//                 } while (interconnection.data != 5);

//             }
//             else if(key==2){
//                 do {
                    
//                     System.out.println("----------------------------------------------------------------------------");
//                     System.out.println("choose the info:");
//                     System.out.println("1) UserDetais \n2)technicalImpl \n3)MockScore \n4)Certification \n5)Exit from User2");

//                     interconnection.data = sc.nextInt();

//                     if (interconnection.data == 1) {
//                         User2 obj = new User2();
//                         obj.userDetails();
//                     } 
//                     else if (interconnection.data == 2) {
//                         User2 obj = new User2();
//                         obj.technicalImpl();
//                     }
//                     else if (interconnection.data == 3) {
//                         User2 obj = new User2();
//                         obj.MockScore();
//                     }
//                     else if (interconnection.data == 4) {
//                         User2 obj = new User2();
//                         obj.certification();
//                     }
//                     else if (interconnection.data == 5) {
//                         break;
//                     }
//                     else {
//                         System.out.println("Enter Valid Data");
//                     }
                   

//                 } while (interconnection.data != 5);

//             }

//             else if(key==3){
//                 do {
                    
//                     System.out.println("----------------------------------------------------------------------------");
//                     System.out.println("choose the info:");
//                     System.out.println("1) UserDetais \n2)technicalImpl \n3)MockScore \n4)Certification \n5)Exit from User3");

//                     interconnection.data = sc.nextInt();

//                     if (interconnection.data == 1) {
//                         User3 obj = new User3();
//                         obj.userDetails();
//                     } 
//                     else if (interconnection.data == 2) {
//                         User3 obj = new User3();
//                         obj.technicalImpl();
//                     }
//                     else if (interconnection.data == 3) {
//                         User3 obj = new User3();
//                         obj.MockScore();
//                     }
//                     else if (interconnection.data == 4) {
//                         User3 obj = new User3();
//                         obj.certification();
//                     }
//                     else if (interconnection.data == 5) {
//                         break;
//                     }
//                     else {
//                         System.out.println("Enter Valid Data");
//                     }
                   

//                 } while (interconnection.data != 5);
//             }
//             else if (key == 4) {
//                 System.out.println("Thank you");
//                 break;
//             }
            
//         }
        
//         sc.close();
//     }
 
// }



interface animal{
    public void animalsound();
    public void sleep();
}
class pig implements animal{
    public void animalsound(){
        System.out.println("Pig Sounds: weee weee");
    }
    public void sleep(){
        System.out.println("zzzzz zzzzz zzzzz");
    }
}
class lion implements animal{
    public void animalsound(){
        System.out.println("lion Sounds: roar roar");
    }
    public void sleep(){
        System.out.println("zzz zzz zzz");
    }
}


public class Interconnection{
    public static void main(String[] args) {
        pig p=new pig();
        p.animalsound();
        p.sleep();

        lion l=new lion();
        l.animalsound();
        l.sleep();
    }
}
