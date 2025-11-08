package com.fabiankevin.java21;

public class _02_record_pattern {
    static void main() {
        record Point(int x, int y) {
        }
        enum Color {
            RED,
            YELLOW,
        }
        record ColoredPoint(Point p, Color c) {
        }

        Object object = new ColoredPoint(new Point(1, 2), Color.YELLOW);
        if (object instanceof ColoredPoint(Point(int x, int y), Color c)) {
            System.out.println("Point: ({%s}, {%s}), Color: {%s}".formatted(x, y, c));
        }
    }
}
