

//Copy Constructor...

import java.time.LocalDate;

public class DemoConstructor {

    int id;
    String name;
    LocalDate dateOfJoin;

    public DemoConstructor(int id, String name, LocalDate dateOfJoin) {
        this.id = id;
        this.name = name;
        this.dateOfJoin = dateOfJoin;
    }

    public DemoConstructor(DemoConstructor obj) {
        this.id = obj.id;
        this.name = obj.name;
        this.dateOfJoin = obj.dateOfJoin;
    }

    void display() {
        System.out.println("Id :" + id + "Name :" + name + "\n" + "DateOfJoin :" + dateOfJoin);
    }

    public static void main(String[] args) {

        DemoConstructor DemoConstructor1 = new DemoConstructor(101, "santhosh", LocalDate.of(2002, 10, 27));

        DemoConstructor DemoConstructor2 = new DemoConstructor(DemoConstructor1);

        System.out.println("Normal Constructor");

        DemoConstructor1.display();

        System.out.println("Copy Constructor");

        DemoConstructor2.display();

    }
}



