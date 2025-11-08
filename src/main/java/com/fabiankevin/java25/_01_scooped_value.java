package com.fabiankevin.java25;

import java.util.Map;

public class _01_scooped_value {
    static void main() {
        Map<String, String> userMaps = Map.of("user1", "John doe");

        ScopedValue<Map<String, String>> user = ScopedValue.newInstance();

        ScopedValue.where(user, userMaps).run(() -> System.out.println(user.get()));
    }
}
