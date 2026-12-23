import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.HashMap;

public class mySet<E> implements Set<E> {

    private HashMap<E, Boolean> map;

    public mySet() {
        map = new HashMap<>();
    }

    @Override
    public int size() {
        return map.size();
    }

    @Override
    public boolean isEmpty() {
        return map.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return map.containsKey(o);
    }

    @Override
    public Iterator<E> iterator() {
        return map.keySet().iterator();
    }

    @Override
    public Object[] toArray() {

        Object[] arr = new Object[size()];

        int index = 0;

        for (E element : this) {
            arr[index] = element;
            index++;
        }

        return arr;
    }

    @Override
    public <T> T[] toArray(T[] a) {
        return null;
    }

    @Override
    public boolean add(E e) {
        if (map.containsKey(e)) {
            return false;
        }

        map.put(e, true);
        return true;
    }

    @Override
    public boolean remove(Object o) {
        if (map.containsKey(o)) {
            map.remove(o);
            return true;
        }
        return false;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object element : c) {
            if (!map.containsKey(element)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        boolean changed = false;

        for (E element : c) {
            if (add(element)) {
                changed = true;
            }
        }

        return changed;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        boolean changed = false;

        Iterator<E> it = iterator();

        while (it.hasNext()) {
            E element = it.next();

            if (!c.contains(element)) {
                it.remove();
                changed = true;
            }
        }

        return changed;
    }

    @Override
    public void clear() {
        map.clear();
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        if (c == this) {
            boolean changed = !isEmpty();
            clear();
            return changed;
        }

        boolean changed = false;

        for (Object element : c) {
            if (remove(element)) {
                changed = true;
            }
        }

        return changed;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (!(o instanceof Set<?> other)) {
            return false;
        }

        if (this.size() != other.size()) {
            return false;
        }

        return this.containsAll(other);
    }

    @Override
    public int hashCode() {

        int hash = 0;

        for (E element : this) {
            if (element != null) {
                hash += element.hashCode();
            }
        }

        return hash;
    }
}

