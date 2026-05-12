package com.example.motocustomshop;

public class MotorHelper {
    public static int getMotorImageId(String motorName) {
        if (motorName == null) return R.drawable.logo_moto;
        
        switch (motorName) {
            case "Custom Cafe Racer":
                return R.drawable.cafe_racer;
            case "Custom Bobber":
                return R.drawable.bobber;
            case "Custom Chopper":
                return R.drawable.chopper;
            case "Custom Sclamber":
                return R.drawable.sclamber;
            case "Custom Moped":
                return R.drawable.moped;
            default:
                return R.drawable.logo_moto;
        }
    }

    public static long getMotorPrice(String motorName) {
        if (motorName == null) return 30000000;
        if (motorName.contains("Cafe Racer")) return 45000000;
        if (motorName.contains("Bobber")) return 55000000;
        if (motorName.contains("Chopper")) return 50000000;
        return 30000000;
    }
}
