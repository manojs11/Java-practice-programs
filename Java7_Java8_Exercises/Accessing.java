
// class DemoUser{
//     private int id;
//     public int demoId;

//     public void demo(){
//         id=10;
//         System.out.println("Id :"+id);
//     }
// }


// class DemoData{

//     DemoUser obj = new DemoUser();

//      void data(){
//          obj.demoId=10;
//          System.out.println("DemoId :"+obj.demoId);

//      }


// }

// public class Accessing{
//     public static void main(String[]args){

//         DemoUser obj = new DemoUser();

//         obj.demo();

//          DemoData DemoData = new DemoData();

//           DemoData.data();

//     }
// }


// Collection and Collections

import java.util.*;
public class Accessing{
    public static void main(String[] args) {
        Collection<String> names= new ArrayList<>();
        names.add("Manoj") ;
        names.add("Kavin");
        names.add("Anish");

        System.out.println("------------------------------This is for the collection:---------------------------");
        System.out.println("Names:"+names);
        System.out.println("Size:"+names.size());
        System.out.println("conatins Manoj:"+names.contains("Manoj"));
        System.out.println("Remove Kavin:"+names.remove("Kavin"));
        System.out.println("isEmpty:"+names.isEmpty());
        names.clear();
        System.out.println("Cleared. Names:"+names);



        //collections

        ArrayList<Integer> list = new ArrayList<>();

        list.add(40);
        list.add(10);
        list.add(30);
        list.add(20);

        System.out.println("------------------------------This is for the collections:---------------------------");
        Collections.sort(list);
        System.out.println("Sort: " + list);

        Collections.reverse(list);
        System.out.println("Reverse: " + list);

        Collections.shuffle(list);
        System.out.println("Shuffle: " + list);

        System.out.println("Max: " + Collections.max(list));
        System.out.println("Min: " + Collections.min(list));


        System.out.println("------------------------------This is for the Autoboxing -Wrapper Class:---------------------------");

        int a=10;
        Integer obj=a;
        System.out.println(obj);

        System.out.println("------------------------------This is for the unboxing -Wrapper Class:---------------------------");

        
        Integer obj1=20;

        int num =obj1;

        System.out.println(num);

        System.out.println("------------------------------This is for the Wrapper Class with ArrayList:---------------------------");

        ArrayList<Integer> list1 = new ArrayList<>();//int is not allowed here.

        list1.add(10);
        list1.add(20);
        list1.add(30);

        System.out.println(list1);

        System.out.println("------------------------------This is for the Wrapper String-Integer:---------------------------");
        String str = "250";

        int num1 = Integer.parseInt(str);

        System.out.println(num1);

        System.out.println("------------------------------This is for the Wrapper Integer-String:---------------------------");
        int num2 = 500;

        String str1 = String.valueOf(num2);

        System.out.println(str1);

    }
}