public class smallest_value {
    public static void main(String[] args) {
        
        int [] arr ={10,50,20,40,80,30};

        int smallest=arr[0];

        for(int i=0;i<arr.length;i++){
            if(arr[i]< smallest){
                smallest=arr[i];
            }
        }
        System.out.println("Smallest Value:"+smallest);
    }
}

    
