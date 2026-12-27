package com.amusementpark.controller;

import com.amusementpark.model.Attraction;
import java.util.List;

public final class OrderCheck {
    public static void main(String[] args) {
        Attraction a = new Attraction();
        Attraction b = new Attraction();
        Attraction unknown = new Attraction();
        a.setId(1L);
        b.setId(2L);
        a.setCapacity(5);
        b.setCapacity(20);
        a.setName("Ride");
        b.setName("ride");
        List<Attraction> rows = List.of(unknown, b, a);
        check(rows, "capacity", "desc", List.of(b, a, unknown));
        check(rows, "capacity", "asc", List.of(a, b, unknown));
        check(rows, "name", "asc", List.of(a, b, unknown));
        check(rows, "status", "desc", List.of(b, a, unknown));
    }

    private static void check(List<Attraction> rows, String field, String direction, List<Attraction> expected) {
        if (!rows.stream().sorted(AttractionOrder.by(field, direction)).toList().equals(expected)) {
            throw new AssertionError(field + " " + direction);
        }
    }
}
