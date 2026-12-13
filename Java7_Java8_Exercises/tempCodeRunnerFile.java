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

