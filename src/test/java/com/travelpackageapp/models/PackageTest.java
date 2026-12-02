package com.travelpackageapp.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PackageTest {
    @Test
    void constructorStoresPackageDetails() {
        Package travelPackage = new Package("Island Escape", "Goa", "Beach tour", "Four-day trip");

        assertEquals("Island Escape", travelPackage.getName());
        assertEquals("Goa", travelPackage.getDestination());
        assertEquals("Beach tour", travelPackage.getActivities());
        assertEquals("Four-day trip", travelPackage.getDescription());
    }
}
