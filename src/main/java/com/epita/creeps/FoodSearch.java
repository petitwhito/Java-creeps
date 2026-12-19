package com.epita.creeps;

import java.util.List;

/**
 * Pure decision helper for the food search in {@link Program}.
 *
 * Kept free of the game/server dependencies so it can be unit tested
 * on its own: the search loop used to fall through to {@code i.get(0)}
 * when no food tile was known after 20 steps, throwing
 * {@link IndexOutOfBoundsException} and killing the main thread.
 */
public final class FoodSearch {

    private FoodSearch() {
    }

    /**
     * @return true if there is at least one known target to head to;
     *         false for an empty or null result, in which case the
     *         caller must not index into the list.
     */
    public static <T> boolean hasTarget(List<T> targets) {
        return targets != null && !targets.isEmpty();
    }
}
