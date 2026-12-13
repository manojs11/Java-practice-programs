
import java.util.*;
// public class array{
//     public static void main(String[] args) {
//         int arr[]={23,34,63,20,54,78,60};
//         //array indexing..
//         // System.out.println(arr[1]); 
//         System.out.println("for loop");
//         for(int i=0; i<=arr.length-1;i++){
//             System.out.println(arr[i]);
//         }
//         int j=0;
//             System.out.println("while loop");
//         while(j<=arr.length-1){
//             System.out.println(arr[j]);
//             j++;
//         }
//         int z =0;
//         System.out.println("do-while loop");
//         do{
//             System.out.println(arr[z]);
//             z++;
//         }while(z<=arr.length-1);
//     }
// }

public class array {

    public static void main(String[] args) {
        int arr[] = {12, 23, 23, 23, 2};

        System.out.println("array initialization..");
        for (int i = 0; i <= arr.length - 1; i++) {
            System.out.println(arr[i]);
        }

        String fruits[] = {"mango", "banana", "grapse"};

        System.out.println("String initialization..");
        for (int i = 0; i <= fruits.length - 1; i++) {
            System.out.println(fruits[i]);
        }

        char bloodGroups[] = {'A', 'O', 'B'};
        System.out.println("char initialization..");
        for (int i = 0; i <= bloodGroups.length - 1; i++) {
            System.out.println(bloodGroups[i]);
        }

        System.out.println("array creation and with getting input ..");
        int arr1[] = new int[2];
        arr1[0] = 23;
        arr1[1] = 45;

        for (int i = 0; i <= arr1.length - 1; i++) {
            System.out.println(arr1[i]);
        }

        System.out.println("getting inputs and print the array with the size...");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size:");
        int size = sc.nextInt();
        String district[] = new String[size];

        for (int a = 0; a <= size - 1; a++) {
            System.out.println("Enter (" + a + ") value");
            district[a] = sc.next();
        }
        System.out.println("Display the values..");
        for (int a = 0; a <= district.length - 1; a++) {
            System.out.println(district[a]);
        }

    }
}
