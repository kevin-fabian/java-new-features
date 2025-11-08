package com.fabiankevin.java21;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.SequencedMap;
import java.util.SequencedSet;

public class _04_sequence_collection {
    static void main() {
        List<Integer> list = new ArrayList<>();

        list.addFirst(2);
        list.addLast(1);
        list.addFirst(3);
        list.addLast(4);

        list.removeLast();
        list.removeLast();

        System.out.println("First: "+list.getFirst());
        System.out.println("Last: "+list.getLast());
        System.out.println("List: "+list);

        SequencedSet<Integer> set = new LinkedHashSet<>();

        set.add(1);
        set.addFirst(2);
        set.addLast(3);
        set.addLast(3);

        System.out.println("Set: "+set);


        SequencedMap<String, Integer> map = new LinkedHashMap<>();

        map.put("1", 1);
        map.putFirst("2", 2);
        map.putLast("3", 3);


        System.out.println("Map: "+map);
        System.out.println("First Entry: "+map.firstEntry());
        System.out.println("First Entry: "+map.lastEntry());
        System.out.println("Poll first entry: "+map.pollFirstEntry());
        System.out.println("Poll first entry: "+map.pollFirstEntry());
        System.out.println("Updated Map after polling: "+map);
        map.putFirst("10", 999);
        System.out.println("Sequenced entry set"+map.sequencedEntrySet());
        System.out.println("Sequenced values"+map.sequencedValues());
        System.out.println("Sequenced keyset"+map.sequencedKeySet());
    }

}
