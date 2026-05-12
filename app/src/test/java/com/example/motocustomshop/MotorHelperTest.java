package com.example.motocustomshop;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class MotorHelperTest {

    @Test
    public void testGetMotorPrice_CafeRacer() {
        long price = MotorHelper.getMotorPrice("Custom Cafe Racer");
        assertEquals(45000000L, price);
    }

    @Test
    public void testGetMotorPrice_Bobber() {
        long price = MotorHelper.getMotorPrice("Custom Bobber");
        assertEquals(55000000L, price);
    }

    @Test
    public void testGetMotorPrice_Chopper() {
        long price = MotorHelper.getMotorPrice("Custom Chopper");
        assertEquals(50000000L, price);
    }

    @Test
    public void testGetMotorPrice_Default() {
        long price = MotorHelper.getMotorPrice("Standard Motor");
        assertEquals(30000000L, price);
    }

    @Test
    public void testGetMotorPrice_Null() {
        long price = MotorHelper.getMotorPrice(null);
        assertEquals(30000000L, price);
    }
}
