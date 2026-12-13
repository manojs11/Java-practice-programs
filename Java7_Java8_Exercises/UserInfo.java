
import java.util.*;

//Encapsulation 
// wrapping  or binding in our data called Encapsulation
// This is the bean class 
// we using setter and getter method
class CollegeDetails {

    private int id;
    private String name;

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

}

//method overloading
// same class same method difference parameter called method overloading
class UserDetails {

    public void demo(String name) {
        System.out.println("This is for UserDetails :" + name);
    }

    public void demo(int age) {
        System.out.println("This is for UserDetails :" + age);
    }

    public void demo(double salary) {
        System.out.println("This is for UserDetails :" + salary);
    }

}

//method overriding
// diference classes same method same parameter called method overriding
class CustomerDetails {

    public void demoInfo(String name) {
        System.out.println("This is for Customer Details class :" + name);
    }
}

class StdentDetails extends CustomerDetails {

    @Override
    public void demoInfo(String name) {
        System.out.println("This is for Student Details class :" + name);
    }
}

public class UserInfo {

    public static void main(String[] args) {

        UserDetails UserDetails = new UserDetails();

        UserDetails.demo(300000.00);
        UserDetails.demo(23);
        UserDetails.demo("santhosh");

        CustomerDetails CustomerDetails = new CustomerDetails();
        CustomerDetails.demoInfo("Swetha");

        CustomerDetails StdentDetails = new StdentDetails();

        StdentDetails.demoInfo("Deva");

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Id");
        int id = sc.nextInt();

        System.out.println("Enter Name");
        String name = sc.next();

        CollegeDetails CollegeDetails = new CollegeDetails();

        CollegeDetails.setId(id);
        CollegeDetails.setName(name);

        System.out.println("Id :" + CollegeDetails.getId() + "\n" + "Name :" + CollegeDetails.getName());

    }
}
