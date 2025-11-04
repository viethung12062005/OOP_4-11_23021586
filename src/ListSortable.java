import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@SuppressWarnings({"rawtypes","unchecked"})
public class ListSortable<E> {
    private final List<E> items = new ArrayList<>();

    public void add(E e) {
        items.add(e);
    }

    public void print() {
        Collections.sort((List) items);
        for (E e : items) {
            System.out.println(e);
        }
    }

    public List<E> getItems() {
        return items;
    }
}
