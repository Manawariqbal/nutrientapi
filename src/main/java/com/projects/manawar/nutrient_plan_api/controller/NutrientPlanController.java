package com.projects.manawar.nutrient_plan_api.controller;


import com.projects.manawar.nutrient_plan_api.entity.NutrientPlan;
import com.projects.manawar.nutrient_plan_api.service.NutrientPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/nutrient-plans")
@RequiredArgsConstructor   // ✅ Replaces @Autowired
public class NutrientPlanController {

    private final NutrientPlanService service;

    @PostMapping
    public ResponseEntity<NutrientPlan> createNutrientPlan(@RequestBody NutrientPlan plan) {
        return ResponseEntity.status(201).body(service.createNutrientPlan(plan));
    }

    @PutMapping("/{id}")
    public ResponseEntity<NutrientPlan> updateNutrientPlan(@PathVariable Long id, @RequestBody NutrientPlan plan) {
        NutrientPlan updated = service.updateNutrientPlan(id, plan);
        return updated == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(updated);
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<NutrientPlan>> getPlansByType(@PathVariable String type) {
        return ResponseEntity.ok(service.getNutrientPlansByType(type));
    }

    @GetMapping("/calories")
    public ResponseEntity<?> getPlansByCalories(@RequestParam double minCalories, @RequestParam double maxCalories) {
        if (minCalories < 0 || maxCalories < minCalories) return ResponseEntity.badRequest().build();
        return ResponseEntity.ok(service.getNutrientPlansByCalorieRange(minCalories, maxCalories));
    }

    @GetMapping("/{id}/macros")
    public ResponseEntity<Map<String, Double>> getMacros(@PathVariable Long id) {
        Map<String, Double> macros = service.getMacronutrientDistribution(id);
        return macros == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(macros);
    }

    @GetMapping("/active")
    public ResponseEntity<?> getActivePlans(@RequestParam String startDate, @RequestParam String endDate) {
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);
        if (end.isBefore(start)) return ResponseEntity.badRequest().build();
        return ResponseEntity.ok(service.getActiveDietPlansInDateRange(start, end));
    }
}

