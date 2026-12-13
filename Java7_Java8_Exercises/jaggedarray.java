//Jagged Array simple example....

// public class jaggedarray {
//     public static void main(String[] args) {
//         int arr[][]={{1, 2, 3, 4},{5, 6},{7, 8, 9}};
//         for(int i=0;i<arr.length;i++){
//             for(int j=0;j<arr[i].length;j++){
//                 System.out.print(arr[i][j]+" ");
//             }
//             System.out.println();
//         }
//     }
// }

//Jagged Array Input...

// import java.util.*;
// public class jaggedarray {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the size of the row:");
//         int row = sc.nextInt();
//         int arr[][] = new int[row][];
//         for (int i = 0; i < row; i++) {
//             System.out.println("Enter the size of the column if (" + i + ")row:");
//             int col = sc.nextInt();
//             arr[i] = new int[col];
//             for (int j = 0; j < col; j++) {
//                 System.out.println("Enter the value for (" + j + ")th column:");
//                 arr[i][j] = sc.nextInt();
//             }
//         }
//         for (int i = 0; i < arr.length; i++) {
//             for (int j = 0; j < arr[i].length; j++) {
//                 System.out.print(arr[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }
// }

//Java Array Methods

//1.sort()

// import java.util.*;
// public class jaggedarray{
//     public static void main(String[] args) {
//         int arr[]={5, 2, 8, 1, 9};
//         Arrays.sort(arr);
//         System.out.println(Arrays.toString(arr));
//     }
// }

//2.toString()

// import java.util.*;
// public class jaggedarray{
//     public static void main(String[] args) {
//         int arr[]={10,20,30};
//         System.out.println(Arrays.toString(arr));
//     }
// }

//3.equals()

// import java.util.Arrays;
// public class jaggedarray {
//     public static void main(String[] args) {
//         int[] a = {1, 2, 3};
//         int[] b = {1, 2, 3};
//         System.out.println(Arrays.equals(a, b));
//     }
// }

//4.fills()

// import java.util.Arrays;
// public class jaggedarray {

//     public static void main(String[] args) {
//         int[] arr = new int[5];

//         Arrays.fill(arr, 500);

//         System.out.println(Arrays.toString(arr));
//     }
// }

//5.compare()

// import java.util.Arrays;

// public class jaggedarray {

//     public static void main(String[] args) {
//         String[] cars = {"Volvo", "BMW", "Tesla"};
//         String[] cars2 = {"Volvo", "BMW", "Tesla"};

//         System.out.println(Arrays.compare(cars, cars2)); 
//     }
// }

//6.length()

// public class jaggedarray {

//     public static void main(String[] args) {
//         String[] cars = {"Volvo", "BMW", "Tesla"};
//         System.out.println(cars.length); 
//     }
// }
