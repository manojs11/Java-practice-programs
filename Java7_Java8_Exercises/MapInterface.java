

// import java.util.*;

// public class MapInterface{
//     public static void main(String[] args) {
        
//         Map<Integer,String>obj= new HashMap<>();

//         obj.put(1, "Santhosh");

//         obj.put(2,"Saravana");

//         System.out.println(obj);



//         for(Map.Entry<Integer,String>ref : obj.entrySet()){
//             System.out.println("Key :"+ref.getKey()+"\t"+"Value :"+ref.getValue());
//         }


//         Map<Integer, String> map = new LinkedHashMap<>();

// map.put(3, "C");
// map.put(1, "Java");
// map.put(2, "Python");

// System.out.println(map);

//     }
// }

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapInterface{
    public static void main(String[] args) {
        
        System.out.println("--------------------------This is for the HashMap()-----------------------");
        //Hashmap 
        Map<Integer, String> map = new HashMap<>();
        map.put(101, "Manoj");
        map.put(102, "Rahul");
        map.put(103, "Priya");
        map.put(104, "Anu");

        System.out.println(map);

        // HashMap using for loop Iteration
        System.out.println("--------------------------This is for the HashMap() using for loop Iteration-----------------------");
        Map<Integer,String>obj=new HashMap<>();
        obj.put(1, "Apple");
        obj.put(2, "Banana");
        obj.put(3, "Orange");

        for(Map.Entry<Integer,String>entry:obj.entrySet()){
            System.out.println("Keys:"+entry.getKey()+ "\t"+"Values:"+entry.getValue());
        }


        System.out.println("--------------------------This is for the LinkedHashMap() using for loop Iteration-----------------------");
        //(Maintains insertion order.)
        Map<Integer, String> obj1 = new LinkedHashMap<>();

        obj1.put(3, "C");
        obj1.put(1, "A");
        obj1.put(2, "B");

        for (Map.Entry<Integer, String> e : obj1.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }

        System.out.println("--------------------------This is for the TreeMap() using for loop Iteration-----------------------");
        //Keys and values are automatically sorted..
        Map<Integer, String> map1 = new TreeMap<>();

        map1.put(30, "C");
        map1.put(10, "A");
        map1.put(20, "B");

        for (Map.Entry<Integer, String> e : map1.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }

        System.out.println("--------------------------This is for the Hashtable() using for loop Iteration-----------------------");
        Map<Integer, String> map2 = new Hashtable<>();

        map2.put(1, "Java");
        map2.put(2, "Python");
        map2.put(3, "C++");

        for (Map.Entry<Integer, String> e : map2.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }
    }
}