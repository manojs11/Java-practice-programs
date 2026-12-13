import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.Vector;

public class demoset {
    public static void main(String[] args) {
        List<Integer> obj = new ArrayList<>(
                Arrays.asList(10, 10, 23, 45, 60, 1)
        );
        System.out.println("This is for ArrayList:");
        for (int i = 0; i < obj.size(); i++) {
            System.out.println(obj.get(i));
        }

        List<Integer> obj1 = new LinkedList<>(
                Arrays.asList(10, 10, 23, 45, 60, 1)
        );
        System.out.println("This is for LinkedList:");
        for (int i = 0; i < obj1.size(); i++) {
            System.out.println(obj1.get(i));
        }

         List<Integer> obj2 = new Vector<>(
                Arrays.asList(10, 10, 23, 45, 60, 1)
        );
        System.out.println("This is for Vector:");
        for (int i = 0; i < obj2.size(); i++) {
            System.out.println(obj2.get(i));
        }
        

        //maintain the unorder and remove the duplicates
        Set<Integer> obj3 = new HashSet<>(
                Arrays.asList(10, 10, 23, 45, 60, 1)
        );
        System.out.println("This is for HashSet:");
        for (Integer i : obj3) {
            System.out.println(i);
        }

        //maintain the insertion order
        Set<Integer> obj4 = new LinkedHashSet<>(
                Arrays.asList(10, 10, 23, 45, 60, 1)
        );
        System.out.println("This is for LinkedHashSet:");
        for (Integer j : obj4) {
            System.out.println(j);
        }

        //maintain the Sorting order
        Set<Integer> obj5 = new TreeSet<>(
                Arrays.asList(10, 10, 23, 45, 60, 1)
        );
        System.out.println("This is for TreeSet:");
        for (Integer z : obj5) {
            System.out.println(z);
        }

    }
}
