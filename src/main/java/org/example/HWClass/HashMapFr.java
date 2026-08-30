package org.example.HWClass;

public class HashMapFr<K, V> {
    static final int INITIAL_SIZE = 16;

    static final float FILL_FACTOR = 0.75f;

    private Node<K, V>[] table;

    private int size;

    private int threshold;

    public HashMapFr() {
        this.table = (Node<K, V>[]) new Node[INITIAL_SIZE];
        this.threshold = (int) (INITIAL_SIZE * FILL_FACTOR);
        this.size = 0;
    }

    static final int hash(Object key) {
        int h;
        return (key == null) ? 0 : (h = key.hashCode()) ^ (h >>> 16);
    }

    public V get(Object key){
        return getValue(key);
    }

    final V getValue(Object key) {
        int hash = hash(key);
        int index = hash & (table.length - 1);
        Node<K, V> curNode = table[index];

        while (curNode != null) {
            if (curNode.hash == hash &&
                    (curNode.key == key || (key != null && key.equals(curNode.key)))) {
                return curNode.value;
            }
            curNode = curNode.nextNode;
        }

        return null;
    }

    public V put(K key, V value){
        return putValue(key, value);
    }

    final V putValue(K key, V value){
        int hash = hash(key);
        int index = hash & (table.length - 1);
        Node<K, V> curNode = table[index];
        while(curNode != null){
            if(curNode.hash == hash &&
                    (curNode.key == key || (key != null && key.equals(curNode.key)))){
                V valueOld = curNode.value;
                curNode.value = value;
                return valueOld;
            }
            curNode = curNode.nextNode;
        }
        Node<K, V> newNode = new Node<>(hash, key, value, table[index]);
        table[index] = newNode;
        size++;
        if (size > threshold) {
            resize();
        }

        return null;
    }

    public V remove(Object key){
        return removeValue(key);
    }

    final V removeValue(Object key) {
        int hash = hash(key);
        int index = hash & (table.length - 1);
        Node<K, V> curNode = table[index];
        Node<K, V> previousNode = null;

        while (curNode != null) {
            if (curNode.hash == hash &&
                    (curNode.key == key || (key != null && key.equals(curNode.key)))) {
                if (previousNode == null) {
                    table[index] = curNode.nextNode;
                } else {
                    previousNode.nextNode = curNode.nextNode;
                }
                size--;
                return curNode.value;
            }
            previousNode = curNode;
            curNode = curNode.nextNode;
        }

        return null;
    }

    private void resize(){
        Node<K, V>[] tableOld = table;
        int oldSize = tableOld.length;
        int newSize = oldSize * 2;

        Node<K, V>[] tableNew = new Node[newSize];

        for(Node<K, V> node : tableOld){
            while (node != null) {
                Node<K, V> nextNode = node.nextNode;
                int indexNew = node.hash & (newSize - 1);
                node.nextNode = tableNew[indexNew];
                tableNew[indexNew] = node;
                node = nextNode;
            }
        }
        table = tableNew;
        threshold = (int) (newSize * FILL_FACTOR);
    }

}
