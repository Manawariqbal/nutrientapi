package com.projects.manawar.nutrient_plan_api.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data                     // ✅ Auto-generates getters, setters, equals, hashCode, toString
@NoArgsConstructor         // ✅ Default constructor
@AllArgsConstructor        // ✅ All-args constructor
public class NutrientPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    @Column(nullable = false)
    private double dailyCalories;

    private double proteinGrams;
    private double carbGrams;
    private double fatGrams;

    @Column(nullable = false)
    private String nutrientType; // e.g. "Keto", "Vegan"

    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean isActive;
}

