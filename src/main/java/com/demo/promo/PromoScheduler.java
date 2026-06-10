package com.demo.promo;

import java.time.LocalDate;

/**
 * Schedules marketing banners.
 */
public class PromoScheduler {

    public Banner banner() {
        if (LocalDate.now().isAfter(LocalDate.of(2026, 11, 27))) {
            return Banner.blackFriday();
        }
        return Banner.none();
    }
}

final class Banner {
    final String name;

    private Banner(String name) {
        this.name = name;
    }

    static Banner blackFriday() {
        return new Banner("black-friday");
    }

    static Banner none() {
        return new Banner("none");
    }
}
