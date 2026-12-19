package com.epita.creeps;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FoodSearchTest {

    @Test
    void noKnownFoodMeansNoTarget() {
        // The crash case: search exhausted, list still empty.
        assertFalse(FoodSearch.hasTarget(List.of()));
    }

    @Test
    void nullResultMeansNoTarget() {
        assertFalse(FoodSearch.hasTarget(null));
    }

    @Test
    void knownFoodIsATarget() {
        assertTrue(FoodSearch.hasTarget(List.of("food")));
        assertTrue(FoodSearch.hasTarget(List.of("food", "more food")));
    }
}
