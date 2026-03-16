public class DictionaryOpenAdressing <K, V> implements Dictionary <K, V>{

    private static class Entry <K, V>{
        private final K key;
        private V value;

        private Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
    //object til slettede pladser
    private final Entry<K, V> DELETED = new Entry<>(null, null);

    private Entry<K, V>[] table;
    private int size;
    private static final int START_CAPACITY  = 11;

    private int hash(K key) {
        return (key.hashCode() & 0x7fffffff) % table.length;
    }

    @Override
    public V put(K key, V value) {
        if(key == null || value == null) throw new IllegalArgumentException("Null ");

        //TODO hvis resash skal implementeres
//        if(size >= table.length * 0.7) {
//            rehash();
//        }

        int index = hash(key);
        int firstDeletedIndex = -1;

        for (int i = 0; i < table.length; i++) {
            int pos = (index + i) % table.length;
            Entry<K, V> entry = table[pos];

            //hvis pladsen er tom
            if(entry == null) {
                //hvis deleted er blevet besøgt
                int insertIndex = (firstDeletedIndex != -1) ? firstDeletedIndex : pos;
                table[insertIndex] = new Entry<>(key, value);
                size++;
            }

            if(entry == DELETED) {
                if(firstDeletedIndex == -1) firstDeletedIndex = pos;
            }

            if (entry.key.equals(key)) {
                V oldV = entry.value;
                entry.value = value;
                return oldV;
            }
        }
        return null;
    }

    @Override
    public V remove(K key) {

        int index = hash(key);

        for (int i = 0; i < table.length; i++) {
            int pos = (index + i) % table.length;
            Entry<K, V> entry = table[pos];

            if(entry == null) return null;

            if(entry != DELETED && entry.key.equals(key)) {
                V value = entry.value;
                table[pos] = DELETED;
                size--;
                return value;
            }
        }
        return null;
    }

    @Override
    public V get(K key) {
        return null;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }
}
