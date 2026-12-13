
import java.util.*;

public class Arraytask {

    public static void main(String[] args) {
        System.out.println("Arrayduplicate:");
        int a[] = {2, 3, 8, 1, 9, 4, 3, 1, 9};
        Arrays.sort(a);

        for (int i = 1; i < a.length; i++) {
            if (a[i] == a[i - 1]) {
                System.out.println(a[i]);
            }
        }

        System.out.println("Arrayduplicate with two array:");
        int b[] = {2, 3, 4, 6};
        int c[] = {1, 5, 6, 3};

        int arr[] = new int[b.length + c.length];

        for (int i = 0; i < b.length; i++) {
            arr[i] = b[i];
        }
        for (int i = 0; i < c.length; i++) {
            arr[i + i] = c[i];
        }
        
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
            
        }
        Arrays.sort(arr);
        for(int j=1;j<arr.length;j++){
            if (arr[j] == arr[j - 1]) {
                System.out.println("\nArrayduplicate with two array:"+arr[j]);
            }
        }
        
       

    }
}
