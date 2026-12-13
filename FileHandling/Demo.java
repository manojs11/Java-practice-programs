
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Demo{


    public void createFile(){

          //generate new file

        try{
            
        File file = new File("EmployeeController.java");

        if(file.createNewFile()){
            System.out.println("File created "+file.getName());
        }
        else{
            System.out.println("File is already Exists");
        }


        }catch(Exception ex){
            System.out.println(ex);
        }


    }


    public void writeFile(){
           try{
         FileWriter writer = new FileWriter("Sample.txt");

         writer.write("This is for Web Application Development");
         writer.close();

         System.out.println("File Write Completed Successfully Implemented");

       }catch(Exception ex){
        ex.printStackTrace();
       }

    }

    public void ReadFile(){
        try {
            File file = new File("sample.txt");
            Scanner sc = new Scanner(file);

            while(sc.hasNextLine()){
                System.out.println(sc.nextLine());
            }
            sc.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void DeleteFile(){
        File file=new File("EmployeeController.java");
        if(file.delete()){
            System.out.println("Deleted:"+file.getName());
        }
        else{
            System.out.println("Deletion failed..");
        }
    }

    public void AppendFile(){
        try{
            FileWriter writer = new FileWriter("sample.txt", true); // true = append mode
            writer.write("\nWelcome to File Handling");
            writer.close();
            System.out.println("Data is Appended...");
        }
        catch(Exception ex){
            System.out.println(ex);
        }
    }

    public static void main(String []args){
        Demo obj = new Demo();

        obj.createFile();//create in file
        obj.writeFile();//writing in file
        obj.AppendFile();//updating in file
        obj.ReadFile();//read the entire file
        obj.DeleteFile();//Delete the file
        
    
    }
}