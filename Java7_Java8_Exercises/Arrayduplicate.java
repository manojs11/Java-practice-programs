import java.util.*;
public class Arrayduplicate {
    public static void main(String[] args) {
        int arr[]={12,97,78,33,61,97,12,11};
        Arrays.sort(arr);

        for(int i=1; i<arr.length;i++){
            if(arr[i] == arr[i - 1]){
                System.out.println("array duplicates:"+arr[i]);
            }
        }
    }
}
