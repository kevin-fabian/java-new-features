package com.fabiankevin.java21;

public class _03_switch_pattern_matching {
    static void main() {
        Object obj = true;

        String result = switch (obj) {
            case null -> "Null!";
            case Integer i -> "Integer: "+i;
            case Double d -> "Double: "+d;
            case Boolean b -> "Boolean: "+b;
            default -> "Unknown!";
        };

        System.out.println(result);
    }
}
