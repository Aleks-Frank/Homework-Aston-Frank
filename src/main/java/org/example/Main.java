package org.example;

import org.example.HWClass.HashMapFr;

import java.util.HashMap;

public class Main {
    static void main() {
        HashMapFr<Integer, Integer> map = new HashMapFr<>();
        map.put(12, 13);
        System.out.println(map.get(12));
        map.remove(12);
        System.out.println(map.get(12));

    }
}
