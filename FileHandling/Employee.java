

class Fruits implements Runnable{
    public void run(){
        System.out.println("This is for Thread Class");
    }
}

class  Apple extends  Fruits{
    
}

class Student extends Thread {

    public void run() {
        try {
            for (int i = 0; i <= 10; i++) {
                Thread.sleep(1000);
                System.out.println(i + " Second");
            }

        } catch (Exception e) {
            System.out.println(e);
        }

    }

}

class Teacher extends Thread {

    public void run() {
        try {
            for (int i = 0; i <= 10; i++) {
                Thread.sleep(1000);
                System.out.println(i + " First ");
            }

        } catch (Exception e) {
            System.out.println(e);
        }

    }

}

public class Employee {

    public static void main(String[] args) throws Exception {

        Student obj = new Student();

        Teacher tec = new Teacher();

        obj.start();
        obj.join();
        tec.start();



        Thread dd = new Thread( new Fruits());
        dd.start();

        // Fruits Fruits = new Fruits();

        // Fruits.run();

    }
}
