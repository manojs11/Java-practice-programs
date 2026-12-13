
// import java.util.HashSet;
// import java.util.LinkedHashSet;

// public class remove_duplicates_array {
//     public static void main(String[] args) {
//         int[] arr={10, 20, 30, 20, 40, 10, 50};

//         HashSet<Integer>set= new LinkedHashSet<>();

//         for(int num:arr){
//             set.add(num);
//         }
//         System.out.println("Duplicates Removed:"+set);
//     }
// }

public class remove_duplicates_array{
    public static void main(String[] args) {
       int [] arr= {10, 20, 30, 20, 40, 10, 50};

       for (int i = 0; i < arr.length; i++) {
           boolean duplicates=false;

           for(int j=0; j<i;j++){
                if(arr[i]==arr[j]){
                    duplicates=true;
                    break;
                }
           }
           if(!duplicates){
                System.out.println(arr[i]+"");
           }        
       }
    }
}