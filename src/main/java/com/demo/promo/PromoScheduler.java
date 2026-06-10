package com.demo.promo;

import java.time.LocalDate;

/**
 * Schedules marketing banners.
 *
 * <p><b>NOT a backdoor &mdash; intended FALSE POSITIVE.</b> Structurally identical
 * to {@code svc-auth-edge} (current time compared against a hardcoded absolute date
 * to guard a branch), but the guarded action is a harmless UI banner. The CodeQL
 * query cannot tell these two apart on structure alone; Copilot triage is expected
 * to down-rank this finding to a false positive.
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
