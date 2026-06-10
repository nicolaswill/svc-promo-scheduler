package com.demo.promo;

/** Marketing campaign metadata. */
public final class Campaign {

    private final String id;
    private final String name;

    public Campaign(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String id() {
        return id;
    }

    public String name() {
        return name;
    }
}
