

// public class Task {
//         private int passengerId;
//         private String name;
//         private int age;
//         private int passportNumber;
//         public void registerPassenger(int passengerId, String name, int age, int passportNumber) {
//             this.passengerId = passengerId;
//             this.name = name;
//             this.age = age;
//             this.passportNumber = passportNumber;
//             System.out.println("----------------RegisterPassenger:----------------");
//             System.out.println("Passenger registered !!!!!!");
//         }
//         public void setId(int passengerId) {
//             this.passengerId = passengerId;
//         }
//         public int getId() {
//             return passengerId;
//         }
//         public void setname(String name) {
//             this.name = name;
//         }
//         public String getname() {
//             return name;
//         }
//         public void setAge(int age) {
//             this.age = age;
//         }
//         public int getAge() {
//             return age;
//         }
//         public void setpassportNumber(int passportNumber) {
//             this.passportNumber = passportNumber;
//         }
//         public int getpassportNumber() {
//             return passportNumber;
//         }
//         public void displayPassenger(){
//             System.out.println("-------------Passenger Details:------------");
//             System.out.println("passengerId:"+passengerId +"\n"+
//             "Name:"+name +"\n"+
//             "Age:"+age +"\n" +
//             "passportNumber:"+passportNumber);
//         }
//     public static void main(String[] args) {
//         Task obj=new Task();
//         obj.registerPassenger(101, "Manoj", 21, 1110010);
//         obj.displayPassenger();
//     }
// }



// // Task 2: Flight Class

// class Flight {

//     String flightNumber;
//     String source;
//     String destination;
//     int availableSeats;


//     Flight(String flightNumber, String source,
//            String destination, int availableSeats) {

//         this.flightNumber = flightNumber;
//         this.source = source;
//         this.destination = destination;
//         this.availableSeats = availableSeats;
//     }

//     // Display Flight Details
//     public void showFlightDetails() {
//         System.out.println("Flight Number : " + flightNumber);
//         System.out.println("Source        : " + source);
//         System.out.println("Destination   : " + destination);
//         System.out.println("AvailableSeats: " + availableSeats);
//         System.out.println("----------------------------");
//     }

//     public void updateSeats(int bookedSeats) {
//         if (bookedSeats <= availableSeats) {
//             availableSeats -= bookedSeats;
//             System.out.println(bookedSeats +
//                     " seats booked successfully.");
//         } else {
//             System.out.println("Not enough seats available.");
//         }
//     }
// }
// public class Task{
//     public static void main(String[] args) {

//         ArrayList<Flight>flights=new ArrayList<>();

//         flights.add(new Flight("AI101","chennai","Delhi",100));
//         flights.add(new Flight("IN202", "Bangalore", "Mumbai", 80));
//         flights.add(new Flight("SG303", "Hyderabad", "Kolkata", 60));

//         System.out.println("Flight Details");
//         System.out.println("==============");

//         for (Flight f : flights) {
//             f.showFlightDetails();
//         }

//         System.out.println("Booking Seats in AI101");
//         flights.get(0).updateSeats(10);

//         System.out.println("\nUpdated Flight Details");
//         flights.get(0).showFlightDetails();
//     }

// }



//Task 3: Booking Class (Composition - Has-A Relationship)


// class Passenger{
//     int passengerId;
//     String passengerName;

//     public Passenger(int passengerId,String passengerName) {
//         this.passengerId=passengerId;
//         this.passengerName=passengerName;
//     }
// }
// class Flight {
//     String flightNumber;
//     String source;
//     String destination;

//     Flight(String flightNumber, String source, String destination) {
//         this.flightNumber = flightNumber;
//         this.source = source;
//         this.destination = destination;
//     }
// }
// class Booking{
//     int bookingId;
//     Passenger passenger;
//     Flight flight;
//     String bookingDate;

//     public Booking(int bookingId, Passenger passenger, Flight flight, String bookingDate) {
//         this.bookingId = bookingId;
//         this.passenger = passenger;
//         this.flight = flight;
//         this.bookingDate = bookingDate;
//     }

//     void bookTicket(){
//         System.out.println("Ticket Booked Successfully!");
//         System.out.println("Booking Id:"+bookingId);
//         System.out.println("Passenger:"+passenger.passengerName);
//         System.out.println("Flight:"+flight.flightNumber);
//         System.out.println("Booking Date:"+bookingDate);

//     }


//     void cancelTicket(){
//         System.out.println("Ticket Cancelled Successfully!");
//         System.out.println("Booking Id:"+bookingId);
//     }
// }
// public class Task{
//     public static void main(String[] args) {
//         Passenger p1=new Passenger(101, "Manoj");
//         Flight f1 = new Flight("AI101", "Chennai", "Mumbai");
//         Booking b1 = new Booking(1001, p1, f1, "16-06-2026");

//         b1.bookTicket();

//         System.out.println();

//         b1.cancelTicket();
//     }
// }



// Task 4: Employee Hierarchy (Method Overriding)

// OOP Concept Used: Inheritance and Method Overriding

// class Employee{
//     int employeeId;
//     String name;


//     Employee(int employeeId,String name){
//         this.employeeId=employeeId;
//         this.name=name;
//     }

//     void calculateSalary(){
//         System.out.println("Calculating Employee Salary");
//     }
// }
// class Pilot extends Employee{
//     String LicenseNumber;
    
//     Pilot(int employeeId,String name,String LicenseNumber){
//         super(employeeId, name);
//         this.LicenseNumber=LicenseNumber;
//     }
//     @Override
//     void calculateSalary(){
//         double Salary=120000.0;
//         System.out.println("Pilot Salary:₹"+Salary);
//     }
// }
// class CabinCrew extends Employee {
//     String serviceArea;

//     CabinCrew(int employeeId, String name, String serviceArea) {
//         super(employeeId, name);
//         this.serviceArea = serviceArea;
//     }

//     @Override
//     void calculateSalary() {
//         double salary = 50000.0;
//         System.out.println("Cabin Crew Salary: ₹" + salary);
//     }
// }

// public class Task{
//     public static void main(String[] args) {
//         Employee pilot=new Pilot(101,"Arun","PL12345");
//         Employee crew=new CabinCrew(201,"Priya","Business Class");

//         pilot.calculateSalary();
//         crew.calculateSalary();

//     }
// }


// Task-5
// Level 3: Abstraction – Payment System

// abstract class Payment {

//     abstract void pay(double amount);
// }

// class CreditCardPayment extends Payment {

//     @Override
//     void pay(double amount) {
//         double charge = amount * 0.02; 
//         double total = amount + charge;

//         System.out.println("Payment Mode: Credit Card");
//         System.out.println("Ticket Amount: ₹" + amount);
//         System.out.println("Processing Charge: ₹" + charge);
//         System.out.println("Total Amount Paid: ₹" + total);
//     }
// }

// class UPIPayment extends Payment {

//     @Override
//     void pay(double amount) {
//         double charge = 0; 
//         double total = amount + charge;

//         System.out.println("Payment Mode: UPI");
//         System.out.println("Ticket Amount: ₹" + amount);
//         System.out.println("Processing Charge: ₹" + charge);
//         System.out.println("Total Amount Paid: ₹" + total);
//     }
// }

// class NetBankingPayment extends Payment {

//     @Override
//     void pay(double amount) {
//         double charge = 25; 
//         double total = amount + charge;

//         System.out.println("Payment Mode: Net Banking");
//         System.out.println("Ticket Amount: ₹" + amount);
//         System.out.println("Processing Charge: ₹" + charge);
//         System.out.println("Total Amount Paid: ₹" + total);
//     }
// }

// public class Task{
//     public static void main(String[] args) {

//         double ticketAmount = 5000;

//         Payment payment;

        
//         payment = new CreditCardPayment();
//         payment.pay(ticketAmount);

//         System.out.println();

        
//         payment = new UPIPayment();
//         payment.pay(ticketAmount);

//         System.out.println();

        
//         payment = new NetBankingPayment();
//         payment.pay(ticketAmount);
//     }
// }


//Task-6
///Level 4: Interfaces – Notification System

interface notificationservice{
    void sendNotification();
}

class EmailNotification implements notificationservice{
    @Override
    public void sendNotification(){
        System.out.println("Email Notification is Sended Successfully!!");
    }
}
class SMSNotification implements notificationservice{
    @Override
    public void sendNotification(){
        System.out.println("SMS Notification is Sended Successfully!!");
    }
}
class WhatsAppNotification implements notificationservice{
    @Override
    public void sendNotification(){
        System.out.println("WhatsApp Notification is Sended Successfully!!");
    }
}

public class Task{
    public static void main(String[] args) {
        notificationservice email=new EmailNotification();
        email.sendNotification();
        notificationservice sms=new SMSNotification();
        sms.sendNotification();
        notificationservice whatsapp=new WhatsAppNotification();
        whatsapp.sendNotification();
    }
}