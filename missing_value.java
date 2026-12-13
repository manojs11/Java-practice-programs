public class missing_value {
    public static void main(String[] args) {
        int []arr = {1,2,4,6,8};
        int max=8;

        System.out.println("Missing Numbers:");
        for(int i=1;i<=max;i++){
            boolean found=false;

            for(int j=0;j<arr.length;j++){
                if(i==arr[j]){
                    found=true;
                    break;
                }
            }
            if(!found){
                System.out.print(i+ " ");
            }
        }
    }
}
