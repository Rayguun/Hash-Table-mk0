public class MyHashTable<K, V> {
    private static class Entry<K, V> {
        K key;
        V value;
        boolean deleted; // marker for deleted entries

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
            this.deleted = false;
        }
    }

    private Entry<K, V>[] table;
    private int size;
    private int capacity;
    private final double loadFactorThreshold = 0.7; // resize when 70% full

    @SuppressWarnings("unchecked")
    public MyHashTable(int capacity) {
        this.capacity = capacity;
        this.table = new Entry[capacity];
        this.size = 0;
    }

    // Hashing function using modulo
    private int getHashing(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    // Probing function: linear probing
    private int probing(int index) {
        return (index + 1) % capacity;
    }

    // Resize when too full
    @SuppressWarnings("unchecked")
    private void resize() {
        int oldCapacity = capacity;
        capacity = capacity * 2;
        Entry<K, V>[] oldTable = table;
        table = new Entry[capacity];
        size = 0;

        for (int i = 0; i < oldCapacity; i++) {
            if (oldTable[i] != null && !oldTable[i].deleted) {
                put(oldTable[i].key, oldTable[i].value);
            }
        }
    }

    // Add (insert or update)
    public void put(K key, V value) {
        if ((double) size / capacity >= loadFactorThreshold) {
            resize();
        }

        int index = getHashing(key);
        while (table[index] != null && !table[index].deleted) {
            if (table[index].key.equals(key)) {
                table[index].value = value; // update existing
                return;
            }
            index = probing(index);
        }
        table[index] = new Entry<>(key, value);
        size++;
    }

    // Get (search)
    public V get(K key) {
        int index = getHashing(key);
        int startIndex = index;

        while (table[index] != null) {
            if (!table[index].deleted && table[index].key.equals(key)) {
                return table[index].value;
            }
            index = probing(index);
            if (index == startIndex) break; // full loop
        }
        return null;
    }

    // Remove
    public void remove(K key) {
        int index = getHashing(key);
        int startIndex = index;

        while (table[index] != null) {
            if (!table[index].deleted && table[index].key.equals(key)) {
                table[index].deleted = true;
                size--;
                return;
            }
            index = probing(index);
            if (index == startIndex) break;
        }
    }

    // Contains key
    public boolean containsKey(K key) {
        return get(key) != null;
    }

    // Print table contents
    public void print() {
        System.out.println("HashTable contents:");
        for (int i = 0; i < capacity; i++) {
            if (table[i] != null && !table[i].deleted) {
                System.out.println(i + ": " + table[i].key + " -> " + table[i].value);
            } else {
                System.out.println(i + ": [empty]");
            }
        }
    }

    public int size() {
        return size;
    }
}