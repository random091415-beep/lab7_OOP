import java.util.*;

public class SetComparators {

    public static <E> Comparator<Set<E>> setComparator(
            Comparator<E> cmp) {

        return (s1, s2) -> {

            // Step 1: Compare sizes
            int sizeCompare =
                    Integer.compare(s1.size(), s2.size());

            if (sizeCompare != 0) {
                return sizeCompare;
            }

            // Step 2: Convert sets to lists
            List<E> list1 = new ArrayList<>(s1);
            List<E> list2 = new ArrayList<>(s2);

            // Step 3: Sort elements
            list1.sort(cmp);
            list2.sort(cmp);

            // Step 4: Compare elements
            for (int i = 0; i < list1.size(); i++) {

                int result = cmp.compare(
                        list1.get(i),
                        list2.get(i)
                );

                if (result != 0) {
                    return result;
                }
            }

            // All elements are equal under cmp
            return 0;
        };
    }
}