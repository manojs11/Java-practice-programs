
// class EmployeeData {

//     public void ResourceData(EmployeeData obj) {

//         synchronized (this) {
//             System.out.println(Thread.currentThread().getName() + " Locked From 1 Thread");
//         }

//         try {

//             Thread.sleep(100);

//         } catch (Exception e) {
//             e.printStackTrace();
//         }

//         synchronized (obj) {
//             System.out.println(Thread.currentThread().getName() + " Locked From 2 Thread");
//         }

//     }

// }

// public class ThreadData {

//     public static void main(String[] args) {

//         EmployeeData EmployeeData1 = new EmployeeData();

//         EmployeeData EmployeeData2 = new EmployeeData();

//         Thread thread1 = new Thread(
//                 () -> {

//                     EmployeeData1.ResourceData(EmployeeData2);

//                 }, "This for Thread-1"
//         );

//         Thread thread2 = new Thread(
//                 () -> {

//                     EmployeeData2.ResourceData(EmployeeData1);

//                 }, "This for Thread-2"
//         );

//         thread1.start();
//         thread2.start();

//     }
// }

class EmployeeData{
    public void method1(EmployeeData obj){

        synchronized (this) {
            System.out.println(Thread.currentThread().getName()+" Locked from 1 thread");

            try {
                Thread.sleep(100);
            } catch (Exception e) {
                e.printStackTrace();
            }
            synchronized (obj) {
                System.out.println(Thread.currentThread().getName()+" Locked from 2 thread");
            }
        }
    }
}

public class ThreadData{
    public static void main(String[] args) {
        EmployeeData EmployeeData1 = new EmployeeData();

        EmployeeData EmployeeData2 = new EmployeeData();

        Thread thread1 = new Thread(
                () -> {

                    EmployeeData1.method1(EmployeeData2);

                }, "This for Thread-1"
        );

        Thread thread2 = new Thread(
                () -> {

                    EmployeeData2.method1(EmployeeData1);

                }, "This for Thread-2"
        );

        thread1.start();
        thread2.start();
    }
}