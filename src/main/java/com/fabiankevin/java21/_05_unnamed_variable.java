package com.fabiankevin.java21;

import java.util.function.Function;

public class _05_unnamed_variable {
    static void main() {
        Function<String, String> f = _ -> "Hello world ";

        f.apply(null);
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException _) {
            System.out.println("Parsing error!");
        }

    }
}
