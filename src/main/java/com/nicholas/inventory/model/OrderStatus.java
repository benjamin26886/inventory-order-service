package com.nicholas.inventory.model;

/**
 * Represents the lifecycle states of a customer order in the warehouse system.
 * Using an explicit enum (persisted as a String via @Enumerated(EnumType.STRING))
 * keeps the database values human-readable and avoids fragile ordinal index bugs
 * if new statuses are inserted later.
 */
public enum OrderStatus {
    PENDING,
    CONFIRMED,
    PROCESSING,
    COMPLETED,
    FAILED,
    CANCELLED
}
