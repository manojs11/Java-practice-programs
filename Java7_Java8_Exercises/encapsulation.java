
// 2. this is a bean class.
// 3. we using the getter and setter method.


// class CollegeDetails{

//     private int id;
//     private String Name;

//     public void setId(int id){
//         this.id=id;
//     }
//     public int getId(){
//         return id;
//     }

//     public void setName(String Name){
//         this.Name=Name;
//     }
//     public String getName(){
//         return Name;
//     }
// }


// public class encapsulation {
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);
//         System.out.println("Enter the id:");
//         int id=sc.nextInt();
//         System.out.println("Enter the Name:");
//         String Name=sc.next();
//         CollegeDetails CollegeDetails=new CollegeDetails();
//         CollegeDetails.setId(id);
//         CollegeDetails.setName(Name);

//         System.out.println("ID:"+CollegeDetails.getId() +"\n"+"Student Name:"+CollegeDetails.getName());
//     }
// }

import java.util.Scanner;

class Details{
    private int age;

    public void setAge(int age){
        if(age>0){
            this.age=age;
        }
        else{
            System.out.println("Invalid Age");
        }
    }
    public int getAge() {
        return age;
    }
    
}
public class encapsulation{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the age:");
        int age=sc.nextInt();
        Details Details=new Details();
        Details.setAge(age);
        System.out.println("Age:"+Details.getAge());
    }
}
