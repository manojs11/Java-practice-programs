public class prime{
    public static void main(String[] args) {
        System.out.println("Prime numbers from 1 to 100:");
        for(int i=1;i<=100;i++){
            int result=0;
            for(int j=1;j<=i;j++){
                if(i%j==0){
                    result++;
                }
            }
            if(result==2){
                System.out.println(i);
            }
        }
    }
}