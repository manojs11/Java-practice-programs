
class User {
    int id;
    String name;

    User(int id, String name) {
        this.id = id;
        this.name = name;
        System.out.println("User Constructor Called");
    }

    void login() {
        System.out.println(name + " logged in as User");
    }
}


class Admin extends User {

    Admin(int id, String name) {
        super(id, name); // Constructor Chaining
        System.out.println("Admin Constructor Called");
    }

    @Override
    void login() {
        System.out.println(name + " logged in as Admin");
    }
}


class Trainer extends User {

    Trainer(int id, String name) {
        super(id, name); // Constructor Chaining
        System.out.println("Trainer Constructor Called");
    }

    @Override
    void login() {
        System.out.println(name + " logged in as Trainer");
    }
}


class Customer extends User {

    Customer(int id, String name) {
        super(id, name); // Constructor Chaining
        System.out.println("Customer Constructor Called");
    }

    @Override
    void login() {
        System.out.println(name + " logged in as Customer");
    }
}


public class demotask {
    public static void main(String[] args) {

       
        User u1 = new Admin(101, "Manoj");
        User u2 = new Trainer(102, "Arun");
        User u3 = new Customer(103, "Karthik");

        System.out.println();

        u1.login();
        u2.login();
        u3.login();
    }
}