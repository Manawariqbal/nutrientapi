package com.projects.manawar.nutrient_plan_api.service;


import com.projects.manawar.nutrient_plan_api.entity.NutrientPlan;
import com.projects.manawar.nutrient_plan_api.repository.NutrientPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
@RequiredArgsConstructor   // ✅ Replaces @Autowired for final fields
public class NutrientPlanService {

    private final NutrientPlanRepository repo;

    public NutrientPlan createNutrientPlan(NutrientPlan plan) {
        if (plan.getDailyCalories() <= 0)
            throw new IllegalArgumentException("Calories must be greater than zero");

        if (plan.getStartDate() != null && plan.getEndDate() != null &&
                plan.getEndDate().isBefore(plan.getStartDate()))
            throw new IllegalArgumentException("End date cannot be before start date");

        return repo.save(plan);
    }

    public NutrientPlan updateNutrientPlan(Long id, NutrientPlan newPlan) {
        return repo.findById(id).map(plan -> {
            if (newPlan.getName() != null) plan.setName(newPlan.getName());
            if (newPlan.getDescription() != null) plan.setDescription(newPlan.getDescription());
            if (newPlan.getDailyCalories() > 0) plan.setDailyCalories(newPlan.getDailyCalories());
            if (newPlan.getProteinGrams() > 0) plan.setProteinGrams(newPlan.getProteinGrams());
            if (newPlan.getCarbGrams() > 0) plan.setCarbGrams(newPlan.getCarbGrams());
            if (newPlan.getFatGrams() > 0) plan.setFatGrams(newPlan.getFatGrams());
            if (newPlan.getStartDate() != null) plan.setStartDate(newPlan.getStartDate());
            if (newPlan.getEndDate() != null) plan.setEndDate(newPlan.getEndDate());
            if (newPlan.getNutrientType() != null) plan.setNutrientType(newPlan.getNutrientType());
            plan.setIsActive(newPlan.getIsActive());
            return repo.save(plan);
        }).orElse(null);
    }

    public List<NutrientPlan> getNutrientPlansByType(String type) {
        return repo.findByNutrientTypeIgnoreCase(type);
    }

    public List<NutrientPlan> getNutrientPlansByCalorieRange(double min, double max) {
        return repo.findByDailyCaloriesBetween(min, max);
    }

    public List<NutrientPlan> getActiveDietPlansInDateRange(LocalDate start, LocalDate end) {
        return repo.findActivePlansInDateRange(start, end);
    }

    public Map<String, Double> getMacronutrientDistribution(Long id) {
        return repo.findById(id).map(plan -> {
            double total = plan.getProteinGrams() + plan.getCarbGrams() + plan.getFatGrams();
            if (total == 0) total = 1;
            Map<String, Double> macros = new LinkedHashMap<>();
            macros.put("Protein", plan.getProteinGrams() * 100.0 / total);
            macros.put("Carbs", plan.getCarbGrams() * 100.0 / total);
            macros.put("Fat", plan.getFatGrams() * 100.0 / total);
            return macros;
        }).orElse(null);
    }
}

