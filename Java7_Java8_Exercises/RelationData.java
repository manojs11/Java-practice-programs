// import java.util.*;


// public class RelationData implements Comparable<RelationData>{

//     int id;
//     String name;

//     public RelationData(int id, String name) {
//         this.id = id;
//         this.name = name;
//     }

//     @Override
//     public String toString() {
//         return "Id :" + id + "\t" + "Name :" + name;
//     }

//     @Override
//     public int compareTo(RelationData obj){
//         return  this.id-obj.id;
//     }

//     public static void main(String[] args) {

//         List<RelationData>obj= new ArrayList<>(
//             Arrays.asList(
//                 new RelationData(102, "Santhosh"),
//                 new RelationData(104, "Ravi"),
//                 new RelationData(101, "Swetha")
//             )
//         );

//         System.out.println("Before Sorting "+"\n"+obj);
//         Collections.sort(obj);
//         System.out.println("After Sorting"+"\n"+obj);

        

//     }
// }

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class RelationData implements Comparator<RelationData>{
    int id;
    String name;

    
     // Default constructor (required for Comparator object)
    public RelationData() {

    }


    public RelationData(int id,String name){
        this.id=id;
        this.name=name;
    }
     @Override
    public String toString() {
        return "\nid:"+ id  + "Name :" + name;
    }

    @Override
    public int compare(RelationData e1, RelationData e2){
         return e1.name.compareTo(e2.name);
         
    }    

    public static void main(String[] args) {
        List<RelationData>obj= new ArrayList<>(
            Arrays.asList(
                new RelationData(102, "Santhosh"),
                new RelationData(104, "Ravi"),
                new RelationData(101, "Swetha"),
                new RelationData(103,"Manoj"),
                new RelationData(105,"Aishek"),
                new RelationData(107,"Kavin"),
                new RelationData(106,"Vikash"),
                new RelationData(108,"Anish")
            )
        );
        System.out.println("Before Sorting"+obj);
        Collections.sort(obj,new RelationData());
        System.out.println("After Sorting:"+obj);
    }
}