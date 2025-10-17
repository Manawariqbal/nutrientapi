package com.projects.manawar.nutrient_plan_api.repository;



import com.projects.manawar.nutrient_plan_api.entity.NutrientPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface NutrientPlanRepository extends JpaRepository<NutrientPlan, Long> {

    List<NutrientPlan> findByNutrientTypeIgnoreCase(String nutrientType);

    List<NutrientPlan> findByDailyCaloriesBetween(double minCalories, double maxCalories);

    @Query("SELECT n FROM NutrientPlan n WHERE n.isActive = true AND n.startDate >= :startDate AND n.endDate <= :endDate")
    List<NutrientPlan> findActivePlansInDateRange(@Param("startDate") LocalDate startDate,
                                                  @Param("endDate") LocalDate endDate);
}

