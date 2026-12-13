
// abstract class DemoUserDisplay {

//     // non abstarct method
//     public void demoSave() {
//         System.out.println("This is for Non Abstract Method");
//     }

//     //static methods
//     static String staticDemo() {
//         return "This is for Static method";
//     }

//     // abstract method
//     abstract void saveUser();
// }

// public class AbsEmp extends DemoUserDisplay {

//     @Override
//     void saveUser() {
//         System.out.println("This is for Abstract method");
//     }

//     public static void main(String[] args) {

//         AbsEmp AbsEmp = new AbsEmp();

//         AbsEmp.demoSave();

//         String result = DemoUserDisplay.staticDemo();

//         System.out.println(result);

//         AbsEmp.saveUser();

//     }

// }


//Task-1
// Employee Salary System:


// abstract class Employee{
//     String name;
//     Employee(String name){
//         this.name=name;
//     }
//     abstract double calculateSalary();
// }
// class FullTimeEmployee extends Employee{
//     double monthlySalary;

//     public FullTimeEmployee(String name,double monthlySalary) {
//         super(name);
//         this.monthlySalary = monthlySalary;
//     }

//     double calculateSalary(){
//         return monthlySalary;
//     }
// }

// class PartTimeEmployee extends Employee{
//     int hours;
//     double rate;

//     PartTimeEmployee(String name, int hours, double rate){
//         super(name);
//         this.hours=hours;
//         this.rate=rate;
//     }
//     double calculateSalary(){
//         return hours*rate;
//     }
// }
// public class AbsEmp{
//     public static void main(String[] args) {
//         Employee e1= new FullTimeEmployee("John",50000);
//         Employee e2= new PartTimeEmployee("David",80,200);

//         System.out.println(e1.calculateSalary());
//         System.out.println(e2.calculateSalary());
//     }
// }



//Task-2

// abstract class Payment {
//     abstract void pay(double amount);
// }

// class CreditCardPayment extends Payment {
//     void pay(double amount) {
//         System.out.println("Paid ₹" + amount + " using Credit Card");
//     }
// }

// class UPIPayment extends Payment {
//     void pay(double amount) {
//         System.out.println("Paid ₹" + amount + " using UPI");
//     }
// }

// public class AbsEmp {
//     public static void main(String[] args) {
//         Payment p1 = new CreditCardPayment();
//         Payment p2 = new UPIPayment();

//         p1.pay(1000);
//         p2.pay(500);
//     }
// }



//Task-3


abstract class Vehicle {
    abstract double calculateToll();
}

class Car extends Vehicle {
    double calculateToll() {
        return 100;
    }
}

class Truck extends Vehicle {
    double calculateToll() {
        return 300;
    }
}

public class AbsEmp {
    public static void main(String[] args) {
        Vehicle v1 = new Car();
        Vehicle v2 = new Truck();

        System.out.println("Car Toll: " + v1.calculateToll());
        System.out.println("Truck Toll: " + v2.calculateToll());
    }
}