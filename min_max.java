public class min_max {

    public static void main(String[] args) {
        int[] arr={10,20,4,50,30,2,5};

        int min=arr[0];
        int max=arr[0];

        for(int i=0; i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("Maximum Value:"+max);
        System.out.println("Minimum Value:"+min);
    }
}