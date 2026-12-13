public class Secondlargest {
    public static void main(String[] args) {
        int[]arr={10,20,50,40,80,30};

        int largest= Integer.MIN_VALUE;
        int Secondlargest=Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                Secondlargest=largest;
                largest=arr[i];
            }
            else if(arr[i]>Secondlargest && arr[i]!=largest){
                Secondlargest=arr[i];
            }
        }
        System.out.println("Second Largest:"+Secondlargest);
    }
}
