
// There are two ways 
// 1) Compile time polymorphism 
// 2) Runtime Polymorphism 
// Compile time polymorphism ===> Method Overloading
// import java.util.*;

// class Fruits {

//     // Method Overloading
//     static int kg;

//     static void priceTag(String name) {
//         System.out.println("Fruit_Name :" + name);
        
//     }

//     static void priceTag() {

//         int total = 120 * kg;
//         int gst = (total * 2) / 100;
//         int finalAmount = total + gst;

//         System.out.println("Total Price : " + total);
//         System.out.println("GST (2%) : " + gst);
//         System.out.println("Final Amount : " + finalAmount);

//     }

//     static void priceTag(int kg) {
//         System.out.println("Kg :" + kg);

//     }

//     void priceTag(String distric, String palce) {

//         System.out.println("Place :" + palce);
//         System.out.println("Distric :" + distric);

//     }
// }

// public class polymorphism {

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter Fruit_Name:");
//         String name = sc.next();
//         Fruits.priceTag(name);

//         System.out.println("How many Kg");
//         Fruits.kg = sc.nextInt();
//         Fruits.priceTag(Fruits.kg);
//         Fruits.priceTag();

//         Fruits obj = new Fruits();
//         System.out.println("Enter Place");

//         String place = sc.next();

//         System.out.println("Enter Distric");

//         String distric = sc.next();

//         obj.priceTag(distric, place);

//     }
// }

// Runtime polymorphism ===> method Overriding
class User {
    void information(String name) {
        System.out.println("This is for User class " + name);
    }
}
class Customer extends User {
    @Override
    void information(String name) {
        System.out.println("This is for Customer class :" + name);
    }
}
public class polymorphism {
    public static void main(String[] args) {
        User user = new User();
        user.information("yes");

        User customer = new Customer();
        customer.information("s");
    }
}

