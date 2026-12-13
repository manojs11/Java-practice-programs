
import java.util.ArrayList;
import java.util.Arrays;

// import java.util.Arrays;

// public class Arraylistdemo {
//     private int id;
//     private String name;
//     private double salary;

//     public Arraylistdemo(int id,String name,double salary){
//         this.id=id;
//         this.name=name;
//         this.salary=salary;
//     }

//     public String getName(){
//         return this.name;
//     }
//     public int getID(){
//         return this.id;
//     }
//     public Double getSalary(){
//         return this.salary;
//     }

//     public String toString(){
//         return"\n id:"+this.id+ 
//                 "\tName:"+this.name+
//                 "\tSalary:"+this.salary +"\n";
//     }

//     public static void main(String[] args) {
//         ArrayList<Arraylistdemo> std=new ArrayList<>(
//             Arrays.asList(
//                 new Arraylistdemo(101, "Manoj", 30000),
//                 new Arraylistdemo(102, "Sandy", 40000)
//                 )

//             );

//             for(Arraylistdemo s:std){
//                 if(s.getID()%2==0){
//                     System.out.println(s);
//                 }

//             }

//     }
// }



//different implementations of the List interface in Java:
// ArrayList
// LinkedList
// Vector

// public class Arraylistdemo{
//     public static void main(String[] args) {
        

//          // ArrayList
//         List<Integer>obj=new ArrayList<>();
//         obj.add(101);
//         obj.add(102);
//         obj.add(103);
//         System.out.println(obj);

//          // ArrayList using Arrays.asList()
//         List<Integer>obj1=new ArrayList<>(
//             Arrays.asList(101,102,103,104,105)
//         );
//         System.out.println(obj1);

//         //LinkedList
//         List<String>obj3=new LinkedList<>();
//         obj3.add("Sandy");
//         obj3.add("Manoj");
//         System.out.println(obj3);


//         //vector
//         List<Integer>obj4=new Vector<>();
//         obj4.add(1011);
//         obj4.add(1234);
//         obj4.add(445647);
//         System.out.println(obj4);
//     }
// }


public class Arraylistdemo{
    public static void main(String[] args) {
        ArrayList<Integer>list=new ArrayList<>(
            Arrays.asList(10,20,10,20,30,40,50,70,60)
        );

        System.out.println("Given List:"+list);
        System.out.println("*********************************************");
        System.out.println("unique values:");
        for(int i=0;i<list.size();i++){
            int count = 0;

            for(int j=0;j<list.size();j++){
                if (list.get(i).equals(list.get(j))){
                    count++;
                }
            }
            if(count==1){
                System.out.print(list.get(i)+" ");
            }
        }
        
    }
}
