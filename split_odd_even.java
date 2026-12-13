public class split_odd_even {
    public static void main(String[] args) {
        int[] arr={10, 15, 20, 25, 30, 35, 40};

        int[] even=new int[arr.length];
        int[] odd=new int[arr.length];

        int e=0,o=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                even[e]=arr[i];
                e++;
            }
            else{
                odd[o]=arr[i];
                o++;
            }
        }
        System.out.println("Even Numbers:");
        for(int i=0;i<e;i++){
            System.out.print(even[i]+" ");
        }
        System.out.println("\nOdd Numbers:");
        for(int i=0;i<o;i++){
            System.out.print(odd[i]+" ");
        }
    }
}
