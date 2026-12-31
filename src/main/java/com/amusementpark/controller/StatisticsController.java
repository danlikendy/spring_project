package com.amusementpark.controller;

import com.amusementpark.model.Attraction;
import com.amusementpark.service.AttractionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@Controller
@RequestMapping("/statistics")
public class StatisticsController {
    private final AttractionService attractionService;

    public StatisticsController(AttractionService attractionService) {
        this.attractionService = attractionService;
    }

    @GetMapping
    public String showStatistics(Model model) {
        List<Attraction> rows = attractionService.getAllAttractions();
        Map<String, Long> types = new TreeMap<>();
        long working = 0, maintenance = 0, closed = 0;
        for (Attraction row : rows) {
            String type = row.getType();
            types.merge(type == null || type.isBlank() ? "Без типа" : type.strip(), 1L, Long::sum);
            if ("Работает".equals(row.getStatus())) working++;
            else if ("На ремонте".equals(row.getStatus())) maintenance++;
            else if ("Закрыт".equals(row.getStatus())) closed++;
        }
        long total = rows.size();
        model.addAttribute("totalCount", total);
        model.addAttribute("typeStats", types);
        addGroup(model, "working", working, total);
        addGroup(model, "maintenance", maintenance, total);
        addGroup(model, "closed", closed, total);
        addGroup(model, "other", total - working - maintenance - closed, total);
        return "statistics";
    }

    private static void addGroup(Model model, String group, long count, long total) {
        model.addAttribute(group + "Count", count);
        model.addAttribute(group + "Percentage", total == 0 ? 0.0 : count * 100.0 / total);
    }
}
