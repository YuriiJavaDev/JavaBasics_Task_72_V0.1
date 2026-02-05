package com.yurii.pavlenko;

/**
 * SpaceColonyLogistics: Manages resource planning for a new planet colony.
 * Demonstrates the use of Math.round to convert precise decimal estimates
 * into practical whole numbers for logistics and ordering.
 */
public class SpaceColonyLogistics {
    public static void main(String[] args) {
        // Step 1: Precise calculation of required metal in tons
        double rawMetalEstimate = 789.456;

        // Step 2: Rounding the estimate to the nearest whole ton
        long roundedMetalTotal = Math.round(rawMetalEstimate);

        // Step 3: Displaying the final result for logistics planning
        System.out.println("Rounded metal required: " + roundedMetalTotal);
    }
}