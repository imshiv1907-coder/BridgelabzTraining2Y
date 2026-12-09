import java.util.LinkedList;

public class CustomHashMap<K, V> {
    private static class Entry<K, V> {
        K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private final LinkedList<Entry<K, V>>[] buckets;

    @SuppressWarnings("unchecked")
    public CustomHashMap() {
        buckets = (LinkedList<Entry<K, V>>[]) new LinkedList[16];
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    private int getIndex(K key) {
        if (key == null) {
            return 0;
        }
        return (key.hashCode() & 0x7fffffff) % buckets.length;
    }

    public void put(K key, V value) {
        int index = getIndex(key);

        for (Entry<K, V> entry : buckets[index]) {
            if (key == null ? entry.key == null : key.equals(entry.key)) {
                entry.value = value;
                return;
            }
        }
        buckets[index].add(new Entry<>(key, value));
    }

    public V get(K key) {
        int index = getIndex(key);

        for (Entry<K, V> entry : buckets[index]) {
            if (key == null ? entry.key == null : key.equals(entry.key)) {
                return entry.value;
            }
        }
        return null;
    }

    public void remove(K key) {
        int index = getIndex(key);
        buckets[index].removeIf(entry ->
                key == null ? entry.key == null : key.equals(entry.key));
    }

    public static void main(String[] args) {
        CustomHashMap<String, Integer> map = new CustomHashMap<>();

        map.put("Apple", 10);
        map.put("Banana", 20);
        map.put("Apple", 15);

        System.out.println("Apple: " + map.get("Apple"));
        System.out.println("Banana: " + map.get("Banana"));

        map.remove("Banana");
        System.out.println("Banana after deletion: " + map.get("Banana"));
    }
}
