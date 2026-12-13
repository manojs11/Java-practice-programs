
// class stringdemo {

//     public static void main(String[] args) {

//         System.out.println("String in possible ways:");
//         String s = "Java";
//         s = s + " Programming";
//         System.out.println(s);

//         String name = "Manoj";
//         name = name.concat(" welcome");
//         System.out.println(name);

//         System.out.println("----------------String Buffer----------------");
//         StringBuffer obj = new StringBuffer("Java");
//         obj.append(" Core");
//         System.out.println(obj);

//         obj.insert(4, " SE");
//         System.out.println(obj);

//         obj.replace(0, 4, "Advanced");
//         System.out.println(obj);

//         System.out.println("----------------String Builder----------------");
//         StringBuilder sb = new StringBuilder("Java");

//         sb.append(" Programming");

//         System.out.println(sb);
//         sb.insert(4, " fullStack");
//         System.out.println(sb);

//         sb.replace(0, 4, "Advanced");
//         System.out.println(sb);

//         
       

//     }
// }

// class BankAccount {
//     int balance = 1000;

//     synchronized void withdraw(int amount) {
//         if (balance >= amount) {
//             System.out.println(Thread.currentThread().getName()
//                     + " withdrawing...");
//             balance = balance - amount;
//             System.out.println("Remaining: " + balance);
//         } else {
//             System.out.println("Insufficient Balance");
//         }
//     }
// }

// class MyThread extends Thread {
//     BankAccount b;

//     MyThread(BankAccount b) {
//         this.b = b;
//     }

//     public void run() {
//         b.withdraw(600);
//     }
// }

// public class stringdemo {
//     public static void main(String[] args) {
//         System.out.println("----------------Without synchronization----------------");

//         BankAccount obj = new BankAccount();

//         MyThread t1 = new MyThread(obj);
//         MyThread t2 = new MyThread(obj);

//         t1.setName("User-1");
//         t2.setName("User-2");

//         t1.start();
//         t2.start();
//     }
// }

class BankAccount {

    int balance = 1000;

    synchronized void withdraw(int amount) {

        if (balance >= amount) {

            System.out.println(
                Thread.currentThread().getName()
                + " withdrawing..."
            );

            balance = balance - amount;

            System.out.println(
                "Remaining balance: " + balance
            );

        } else {

            System.out.println(
                Thread.currentThread().getName()
                + " Insufficient balance"
            );
        }
    }
}

class MyThread extends Thread {

    BankAccount b;

    MyThread(BankAccount b) {
        this.b = b;
    }

    public void run() {
        b.withdraw(600);
    }
}

public class stringdemo {

    public static void main(String[] args) {
        System.out.println("----------------With synchronization----------------");
        BankAccount obj = new BankAccount();

        MyThread t1 = new MyThread(obj);
        MyThread t2 = new MyThread(obj);

        t1.setName("User-1");
        t2.setName("User-2");

        t1.start();
        t2.start();
    }
}