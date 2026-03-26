package com.capgemini.training.repository;

import java.util.List;
import com.capgemini.training.entity.PetFood;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetFoodRepository extends JpaRepository<PetFood, Integer> {

    // ✅ FILTER BY TYPE
    List<PetFood> findByType(String type);

    // ✅ FILTER BY BRAND
    List<PetFood> findByBrand(String brand);

    // ✅ SEARCH BY NAME (case-insensitive 🔥)
    List<PetFood> findByNameContainingIgnoreCase(String name);

    // ✅ LOW STOCK (quantity <= given value)
    List<PetFood> findByQuantityLessThanEqual(int quantity);

    // ✅ PRICE RANGE
    List<PetFood> findByPriceBetween(double min, double max);
}