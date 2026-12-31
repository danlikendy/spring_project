package com.amusementpark.controller;

import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.context.annotation.Import;
import com.amusementpark.service.AttractionService;
import org.springframework.boot.SpringApplication;
import org.springframework.ui.ExtendedModelMap;

@EnableAutoConfiguration
@EntityScan("com.amusementpark.model")
@EnableJpaRepositories("com.amusementpark.repository")
@Import({AttractionService.class, StatisticsController.class})
public final class CatalogCheck {
    public static void main(String[] args) {
        try (var context = SpringApplication.run(CatalogCheck.class,
                "--spring.main.web-application-type=none")) {
            var service = context.getBean(AttractionService.class);
            var water = service.searchAttractions(null, "Водный", null, null)
                    .stream().sorted(AttractionOrder.by("capacity", "desc")).toList();
            if (water.size() != 2 || water.get(0).getCapacity() != 200
                    || water.get(1).getCapacity() != 16) throw new AssertionError("catalog order");
            var model = new ExtendedModelMap();
            context.getBean(StatisticsController.class).showStatistics(model);
            if (!Long.valueOf(12).equals(model.get("totalCount"))
                    || !Long.valueOf(11).equals(model.get("workingCount"))
                    || !Long.valueOf(1).equals(model.get("maintenanceCount"))) {
                throw new AssertionError("seed counts");
            }
            System.out.println("Catalog and statistics checks passed");
        }
    }
}
