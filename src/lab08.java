import java.util.*;

public class lab08 {

    public static void main(String[] args) {

        mySet<Integer> s1 = new mySet<>();
        Set<Integer> s2 = new HashSet<>();

        s1.add(10);
        s1.add(20);
        s1.add(30);

        s2.add(30);
        s2.add(10);
        s2.add(20);

        // Test equals()
        System.out.println("equals:");
        System.out.println(s1.equals(s2));
        System.out.println(s2.equals(s1));

        // Test hashCode()
        System.out.println("hashCode:");
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());

        // Test toArray()
        System.out.println("toArray:");
        System.out.println(
                Arrays.toString(s1.toArray())
        );

        List<String> words = new ArrayList<>();

        words.add("OOP");
        words.add("course");
        words.add("so");
        words.add("EZ");
        words.add("Apple");
        words.add("cat");

        System.out.println("Before: " + words);

        words.sort(new ShortlexComparator());

        System.out.println("After: " + words);

        Set<Integer> S1 = Set.of(1, 3);
        Set<Integer> S2 = Set.of(1, 2);
        Set<Integer> S3 = Set.of(1, 2, 3);

        List<Set<Integer>> sets = new ArrayList<>();

        sets.add(S1);
        sets.add(S2);
        sets.add(S3);

        Comparator<Set<Integer>> cmp =
                SetComparators.setComparator(Integer::compare);

        sets.sort(cmp);

        System.out.println(sets);
    }
}
