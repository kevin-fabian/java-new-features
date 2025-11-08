package com.fabiankevin.java25;

public class _04_flexible_constructor {
    static void main() {

    }
}

class Person {
    int age;
    String name;
    public Person(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public Person() {
        this.age = 0;
        this.name = "";
        super();// super() can now be invoked here
    }
}
