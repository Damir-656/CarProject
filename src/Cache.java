import java.util.LinkedList;

public class Cache<T> {
    private final int capacity;
    private final LinkedList<T> items;

    public Cache(int capacity) {
        this.capacity = capacity;
        this.items = new LinkedList<>();
    }

    public void add(T item) {
        if (items.size() >= capacity) {
            items.removeFirst(); // удаляем самый старый
        }
        items.addLast(item); // добавляем новый в конец
    }

    public boolean remove(T item) {
        return items.remove(item);
    }

    public boolean exists(T item) {
        return items.contains(item);
    }

    public T getFirst() {
        return items.isEmpty() ? null : items.getFirst();
    }

    public T getLast() {
        return items.isEmpty() ? null : items.getLast();
    }

    public T getItemByIndex(int i) {
        return (i >= 0 && i < items.size()) ? items.get(i) : null;
    }

    @Override
    public String toString() {
        return items.toString();
    }
}
