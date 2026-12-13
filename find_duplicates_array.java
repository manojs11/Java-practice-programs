// import java.util.HashSet;

// public class find_duplicates_array {
//     public static void main(String[] args) {
//         int[]arr={10, 20, 30, 20, 40, 10, 50};
//         HashSet<Integer> seen=new HashSet<>();
//         HashSet<Integer> duplicates= new HashSet<>();
//         for(int num:arr){
//             if(!seen.add(num)){
//                 duplicates.add(num);
//             }
//         }
//         System.out.println("Find the duplicates in the array:"+duplicates);
//     }
// }
public class find_duplicates_array {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 20, 40, 10, 50};

        System.out.print("Duplicate elements: ");

        for (int i = 0; i < arr.length; i++) {

            boolean duplicate = false;

            for (int j = 0; j < i; j++) {

                if (arr[i] == arr[j]) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
