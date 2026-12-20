import java.util.Iterator;
import java.util.List;

public class lab07 {
    public static void main(String[] args) {

        mySet<String> set = new mySet<>();

        // 1. isEmpty()
        System.out.println("1. isEmpty()");
        System.out.println(set.isEmpty()); // true


        // 2. add()
        System.out.println("\n2. add()");
        System.out.println(set.add("Apple"));  // true
        System.out.println(set.add("Banana")); // true
        System.out.println(set.add("Apple"));  // false


        // 3. size()
        System.out.println("\n3. size()");
        System.out.println(set.size()); // 2


        // 4. contains()
        System.out.println("\n4. contains()");
        System.out.println(set.contains("Apple"));  // true
        System.out.println(set.contains("Orange")); // false


        // 5. iterator()
        System.out.println("\n5. iterator()");

        Iterator<String> it = set.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }


        // 6. containsAll()
        System.out.println("\n6. containsAll()");

        System.out.println(
                set.containsAll(List.of("Apple", "Banana"))
        ); // true

        System.out.println(
                set.containsAll(List.of("Apple", "Orange"))
        ); // false


        // 7. addAll()
        System.out.println("\n7. addAll()");

        System.out.println(
                set.addAll(List.of("Orange", "Mango"))
        ); // true

        System.out.println(set.size()); // 4


        // 8. remove()
        System.out.println("\n8. remove()");

        System.out.println(set.remove("Apple")); // true
        System.out.println(set.remove("Grape")); // false

        System.out.println(set.size()); // 3


        // 9. removeAll()
        System.out.println("\n9. removeAll()");

        System.out.println(
                set.removeAll(List.of("Banana", "Mango"))
        ); // true

        System.out.println(set.size()); // 1


        // 10. retainAll()
        System.out.println("\n10. retainAll()");

        set.add("Apple");
        set.add("Banana");

        System.out.println(
                set.retainAll(List.of("Orange", "Apple"))
        ); // true

        System.out.println(set.size()); // 2


        // 11. toArray()
        System.out.println("\n11. toArray()");

        Object[] array = set.toArray();

        System.out.println(array.length); // 0 (โค้ดปัจจุบัน)


        // 12. toArray(T[] a)
        System.out.println("\n12. toArray(T[] a)");

        String[] typedArray = set.toArray(new String[0]);

        System.out.println(typedArray);
        // null (โค้ดปัจจุบัน)


        // 13. clear()
        System.out.println("\n13. clear()");

        set.clear();

        System.out.println(set.size());    // 0
        System.out.println(set.isEmpty()); // true
    }
}