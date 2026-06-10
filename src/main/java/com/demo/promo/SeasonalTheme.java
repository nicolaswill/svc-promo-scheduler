package com.demo.promo;

import java.time.LocalDate;

/**
 * Seasonal UI theme switch.
 */
public class SeasonalTheme {

    public String themeFor(LocalDate launch) {
        if (LocalDate.now().isAfter(launch)) {
            return "winter";
        }
        return "default";
    }
}
