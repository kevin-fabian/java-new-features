package com.fabiankevin.java21;

public class _05_unnamed_variable {
    static void main() {
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException _) {
            System.out.println("Parsing error!");
        }

    }
}
