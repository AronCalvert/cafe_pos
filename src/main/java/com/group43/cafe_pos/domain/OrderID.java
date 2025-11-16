package com.group43.cafe_pos.domain;

import java.security.SecureRandom;

public final class OrderID {
    private static final SecureRandom secureRandom = new SecureRandom();
    private final long id;

    private OrderID (long id) {
        this.id = id;
    }
    
    public static OrderID newID() {
        long id = Math.abs(secureRandom.nextLong() % 1_000_000L) + 1_000_000L;
        return new OrderID(id);
    }

    public static OrderID from(long existingId) {
        if (existingId <= 0) throw new IllegalArgumentException("id must be positive");
        return new OrderID(existingId);
    }
    
    public long value() {
        return id;
    }

    @Override 
    public String toString() {
        return Long.toString(id);
    }
}
