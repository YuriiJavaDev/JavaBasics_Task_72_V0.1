# Space Colony Logistics (JavaBasics_Task_72_V0.1)

## 📖 Description
This project simulates resource management for space colonization. It focuses on converting high-precision engineering estimates into actionable logistics data by using the **Math.round** method to determine the nearest whole number of materials needed.

## 📋 Requirements Compliance
Task 72:
**Round a fractional metal estimate to the nearest whole number.**

**Requirements:**
- Declare a `double` variable named `rawMetalEstimate` (e.g., 789.456).
- Use `Math.round()` to calculate the nearest integer value.
- Store the result in a compatible type (e.g., `long`).
- Output the rounded result to the console for planning purposes.

## 🚀 Architectural Stack
- **Data Transformation**: Converting continuous floating-point values into discrete integer units.
- **Mathematical Precision**: Utilizing standard library functions for consistent rounding behavior across the application.

## 🏗️ Implementation Details
- **Rounding Logic**: `Math.round()` follows standard mathematical rounding rules (0.5 and above rounds up, below 0.5 rounds down).
- **Return Type**: Note that `Math.round(double)` returns a `long`, which is necessary to handle the potentially large range of 64-bit floating-point numbers.

## 📋 Expected result
```text
Rounded metal required: 789
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── SpaceColonyLogistics.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

public class SpaceColonyLogistics {
    public static void main(String[] args) {
        double rawMetalEstimate = 789.456;
        long roundedMetalTotal = Math.round(rawMetalEstimate);

        System.out.println("Rounded metal required: " + roundedMetalTotal);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
