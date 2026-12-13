// public class javaStringDemo {
    
//     public static void main(String[] args) {
        
//         String fruits = "mango*banana*watermilan*fig";

//         String store[] = fruits.split("\\*");

//         for (String st : store){
// System.out.println(st);
//         }

//         String name = "Santhosh";

//         System.out.println(name.substring(2 , 4));

//         // name.concat(" welcome");

//         String s = "Programming";

// System.out.println(s.substring(3));    // gramming
// System.out.println(s.substring(0, 4)); // Prog


//         for(int i =0 ; i<=name.length()-1;i++){
//             System.out.print(name.charAt(i));
//         }



    

//         // System.out.println(name);

//     }
// }
// 1.palindrome,reverse string, string count, string duplicates



// String Methods...
 
public class javaStringDemo{
    public static void main(String[] args) {
        System.out.println("------------------String Methods---------------------------");
        //String Basic
        String name="manoj";
        System.out.println("String Basic:"+name);

        //string are immutable example

        // String s="hello";
        // s.concat("World");
        // System.out.println("immutable Example:"+s);

        String a="JavaProgramming";
        System.out.println("length():"+a.length());
        System.out.println("charAt(index):"+a.charAt(2));
        System.out.println("substring():"+a.substring(3));
        System.out.println("substring():"+a.substring(0,8));

        String b = "Java";
        String c = "Java";
        String d = "JAVA";
        System.out.println("equals():"+b.equals(c));
        System.out.println("equalsIgnoreCase():"+b.equalsIgnoreCase(d));
        System.out.println("toUpperCase():"+a.toUpperCase());
        System.out.println("toLowerCase():"+a.toLowerCase());
        
        String x = "Hello World";
        System.out.println("Contains():"+x.contains("World"));

        System.out.println("startsWith():"+a.startsWith("Java"));
        System.out.println("endsWith():"+a.endsWith("ing"));

        System.out.println("indexOf():"+a.indexOf('P'));
        System.out.println("replace():"+b.replace('J','M'));

        String e = "   HELLO   ";
        System.out.println("Trim():"+e.trim());

        String a1 = "Apple,Mango,Banana";
        String fruits[]=a1.split(",");

        for(String f:fruits){
            System.out.println("split():"+f);
        }

        String f = "Hello";
        String g = "Worlds";
        System.out.println("concat():"+f.concat(" ").concat(g));

        String h = "";
        System.out.println("isEmpty():"+h.isEmpty());

        String m = "Apple";
        String n = "Apple";
        System.out.println("compareTo():"+m.compareTo(n));
       

    }

}

// public class javaStringDemo{
//     public static void main(String[] args) {
//         System.out.println("----------------Reversed String Program----------");
//         String a = "HELLO";
//         String rev = "";

//         for(int i = a.length()-1; i >= 0; i--){
//          rev+=a.charAt(i);
         
//        }
//        System.out.println("Reversed String:"+rev);
//     }

// }


// public class javaStringDemo{
//     public static void main(String[] args) {
//         System.out.println("----------------Palindrome String Program----------");
//         String a = "MADAM";
//         String rev = "";

//         for(int i = a.length()-1; i >= 0; i--){
//          rev+=a.charAt(i);
         
//        }
//         if(a.equals(rev)) {
//             System.out.println("Palindrome");
//         } else {
//             System.out.println("Not Palindrome");
//         }
//     }

// }


// public class javaStringDemo{
//     public static void main(String[] args) {
//         System.out.println("----------------Count of String Program----------");

//         String a="Java Programming";
//         int count=a.length();
//         System.out.println("Count of String:"+count);

//     }

// }

// public class javaStringDemo{
//     public static void main(String[] args) {
//         System.out.println("---------------- Count of duplicates String Program----------");

//         String a="Java Programming";
//         int count=0;

//         for(int i=0;i<a.length();i++){
//             for(int j=i+1;j<a.length();j++){
//                 if(a.charAt(i) == a.charAt(j)){
//                 System.out.println("array duplicates:"+a.charAt(i));
//                 count++;
//                 }
//             }    
//        }
//        System.out.println("Count of duplicates in string:"+count);
//     }
// }