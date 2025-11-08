package com.fabiankevin.java21;

import static java.lang.Thread.sleep;

public class _01_virtual_threads {
    static void main() {
        Thread.startVirtualThread(() -> {
            System.out.println("Running in virtual thread: "+Thread.currentThread().getName());
            try {
                sleep(100);

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        System.out.println("Main thread finished");
    }
}
