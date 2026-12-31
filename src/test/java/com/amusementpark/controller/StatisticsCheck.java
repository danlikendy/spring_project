package com.amusementpark.controller;

import com.amusementpark.model.Attraction;
import com.amusementpark.service.AttractionService;
import org.springframework.ui.ExtendedModelMap;
import java.util.List;
import java.util.Map;

public final class StatisticsCheck {
    private static Attraction ride(String type, String status) {
        Attraction row = new Attraction();
        row.setType(type);
        row.setStatus(status);
        return row;
    }

    private static ExtendedModelMap report(List<Attraction> rows) {
        var controller = new StatisticsController(new AttractionService(null) {
            @Override public List<Attraction> getAllAttractions() { return rows; }
        });
        var model = new ExtendedModelMap();
        if (!controller.showStatistics(model).equals("statistics")) throw new AssertionError();
        return model;
    }

    public static void main(String[] args) {
        var empty = report(List.of());
        if (!Double.valueOf(0).equals(empty.get("workingPercentage"))) throw new AssertionError();
        var model = report(List.of(ride("Family", "Работает"), ride("Family", "На ремонте"),
                ride("Water", "Закрыт"), ride("Pilot", "Testing")));
        for (String key : List.of("working", "maintenance", "closed", "other")) {
            if (!Long.valueOf(1).equals(model.get(key + "Count"))
                    || !Double.valueOf(25).equals(model.get(key + "Percentage"))) {
                throw new AssertionError(key);
            }
        }
        if (!Map.of("Family", 2L, "Water", 1L, "Pilot", 1L).equals(model.get("typeStats"))) {
            throw new AssertionError("type counts");
        }
        var unknown = report(List.of(ride(null, null)));
        if (!Double.valueOf(100).equals(unknown.get("otherPercentage"))) throw new AssertionError();
        System.out.println("Empty, mixed and missing status cases passed");
    }
}
