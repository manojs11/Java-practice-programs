
import java.util.PriorityQueue;



//     int count = 0;

//     public void increment() {
//         count++;
//     }
//     public void decrement(){
//         count--;
//     }

// }

// class MyThread implements Runnable {

//     public Arithmetic Arithmetic;

//     public MyThread(Arithmetic Arithmetic) {
//         this.Arithmetic = Arithmetic;
//     }

//     public void run() {
//         int i = 0;
//         while (i <= 10) {

//             Arithmetic.increment();
//             i++;

//         }

//     }
// }

// public class Main {

//     public static void main(String[] args) throws Exception {

//         Arithmetic obj1 = new Arithmetic();

//         Thread obj = new Thread(new MyThread(obj1));
        
//         Thread obj11 = new Thread(new MyThread(obj1));

//          obj.start();
//          obj.join();

//          obj11.start();
//          obj11.join();
        

//         System.out.println("Count :" + obj1.count);
        

       

//     }
// }



public class Main{
    public static void main(String[] args) {
        int[] arr={7,10,4,3,20,15};
        int k=3;

        // Arrays.sort(arr);

        // System.out.println("Kth Largest Element:"+arr[arr.length-k]);

        PriorityQueue<Integer>pq=new PriorityQueue<>();

        for(int num:arr){
            pq.add(num);

            if(pq.size()>k){
                pq.poll();
            }
        }
        System.out.println("Kth Largest Element:"+pq.peek());
    }
}


