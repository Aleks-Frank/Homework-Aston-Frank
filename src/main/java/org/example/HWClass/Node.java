package org.example.HWClass;

import java.util.Objects;

public class Node<K, V> {
    final int hash;
    final K key;
    V value;
    Node<K, V> nextNode;

    public Node(int hash, K key, V value, Node<K, V> nextNode) {
        this.hash = hash;
        this.key = key;
        this.value = value;
        this.nextNode = nextNode;
    }

    public final K getKey() {
        return key;
    }

    public final V getValue() {
        return value;
    }

    public final V setValue(V newVal) {
        V oldVal = value;
        value = newVal;
        return oldVal;
    }

    @Override
    public String toString() {
        return key + "=" + value;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Node<?, ?> node = (Node<?, ?>) o;
        return Objects.equals(key, node.key) && Objects.equals(value, node.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, value);
    }
}
