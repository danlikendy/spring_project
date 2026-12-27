package com.amusementpark.controller;

import com.amusementpark.model.Attraction;
import java.util.Comparator;

final class AttractionOrder {
    private AttractionOrder() {}

    static Comparator<Attraction> by(String field, String direction) {
        boolean desc = "desc".equalsIgnoreCase(direction);
        Comparator<String> text = String.CASE_INSENSITIVE_ORDER;
        Comparator<Integer> number = Comparator.naturalOrder();
        Comparator<Long> id = Comparator.naturalOrder();
        if (desc) {
            text = text.reversed();
            number = number.reversed();
            id = id.reversed();
        }
        Comparator<Attraction> byId = Comparator.comparing(Attraction::getId, Comparator.nullsLast(id));
        Comparator<Attraction> primary = switch (field) {
            case "name" -> Comparator.comparing(Attraction::getName, Comparator.nullsLast(text));
            case "type" -> Comparator.comparing(Attraction::getType, Comparator.nullsLast(text));
            case "status" -> Comparator.comparing(Attraction::getStatus, Comparator.nullsLast(text));
            case "capacity" -> Comparator.comparing(Attraction::getCapacity, Comparator.nullsLast(number));
            default -> byId;
        };
        return primary.thenComparing(byId);
    }
}
