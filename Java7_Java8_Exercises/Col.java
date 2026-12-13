
import java.util.*;

public class Col {

    public static void main(String[] args) {

        List<Integer> obj = new ArrayList<>(
                Arrays.asList(10, 10, 23, 45, 60,1)
        );

         Set<Integer> ob21 = new LinkedHashSet<>();
        ob21.addAll(obj);

         Set<Integer> ob211 = new TreeSet<>();
        ob211.addAll(obj);

        // 'A','B',null

        Set<Integer> ob2 = new HashSet<>();
        ob2.addAll(obj);

        System.out.println("this is for List");
        System.out.println(obj);
        System.out.println("This is for HashSet()");
        System.out.println(ob2);
          System.out.println("This is for LinkedHashSet()");
        System.out.println(ob21);
          System.out.println("This is for TreeSet()");
        System.out.println(ob211);



    }
}
