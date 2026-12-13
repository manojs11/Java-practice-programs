public class Unique_value {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 1, 2, 3, 10, 20, 30};

        System.out.println("Unique Value:");
        for(int i=0;i<arr.length;i++){
            boolean unique=true;
            for(int j=0;j<arr.length;j++){
                if(i!=j && arr[i]==arr[j]){
                    unique=false;
                    break;
                }
            }
            if(unique){
                System.out.println(arr[i]+"");
            }

        }
    }
}
