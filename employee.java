public class employee{

int age=22;       //instance variable
final int sum=25; 	//final variable

public void demo(){
System.out.println("Age:"+age);
}
  
public static void main(String[] args){
   //primitive datatypes
int num=10;
String name="Manoj";
double salary=30000;
float price=23546.0f;
long annual=3000;
boolean accept=true;

System.out.println("Number :"+num+"\n"+"Name :"+name+"\n"+"Salary :"+salary+"\n"+"Price :"+price+"\n"+"Accept :"+accept);

// System.out.println("Welcome "+name +/n +"Salary:"+salary +/n +"Price:"+price);

employee emp=new employee();
emp.demo();
   
  }
}