
import java.util.*;

public class UserDetails {
    public static void main(String[] args) {
        

    //     int arr [][] = {{1,23,45,2},{21,34,34,3},{445,33,23,22,1}};

    //    for(int i =0;i<=arr.length-1;i++){
    //     for(int j =0 ;j<=arr[i].length-1 ;j++){
    //         System.out.print(arr[i][j] + " ");
    //     }
    //     System.out.println();
    //    }
    

    Scanner sc = new Scanner(System.in);

    // System.out.println("Enter your  Jacked Array Rows");

    // int row = sc.nextInt();

    // int arr[][] = new int [row][];

    // for(int i =0;i<row;i++){

    //     System.out.println("Enter your index if ("+i+") column ");
    //     int col = sc.nextInt();

    //     arr[i] = new int[col];

    //     for(int j =0;j<col;j++){
    //         System.out.println("Enter your ("+j+") th Column");

    //         arr[i][j]=sc.nextInt();
    //     }

    // }

    //   for(int i =0;i<=arr.length-1;i++){
    //     for(int j =0 ;j<=arr[i].length-1 ;j++){
    //         System.out.print(arr[i][j] + " ");
    //     }
    //     System.out.println();
    //    }



    int arr[] = {23,45,3232,23,2,2};

   

    Arrays.sort(arr);   

     Arrays.stream(arr).forEach(e ->System.out.println(e));

    }

}
