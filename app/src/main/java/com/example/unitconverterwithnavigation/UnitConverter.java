package com.example.unitconverterwithnavigation;

import java.util.HashMap;
import java.util.Map;

public class UnitConverter {

    private static final Map<String, Double> LENGTH_TO_METERS = new HashMap<>();
    private static final Map<String, Double> WEIGHT_TO_KG = new HashMap<>();

    static {
        // Length base: Meter
        LENGTH_TO_METERS.put("Meter", 1.0);
        LENGTH_TO_METERS.put("Kilometer", 1000.0);
        LENGTH_TO_METERS.put("Centimeter", 0.01);
        LENGTH_TO_METERS.put("Mile", 1609.344);
        LENGTH_TO_METERS.put("Foot", 0.3048);
        LENGTH_TO_METERS.put("Inch", 0.0254);

        // Weight base: Kilogram
        WEIGHT_TO_KG.put("Kilogram", 1.0);
        WEIGHT_TO_KG.put("Gram", 0.001);
        WEIGHT_TO_KG.put("Pound", 0.45359237);
        WEIGHT_TO_KG.put("Ounce", 0.0283495231);
    }

    public static String[] getUnits(String type) {
        switch (type) {
            case "Length":
                return new String[]{"Meter", "Kilometer", "Centimeter", "Mile", "Foot", "Inch"};
            case "Weight":
                return new String[]{"Kilogram", "Gram", "Pound", "Ounce"};
            case "Temperature":
                return new String[]{"Celsius", "Fahrenheit", "Kelvin"};
            default:
                return new String[]{};
        }
    }

    public static double convert(String type, double value, String from, String to) {
        if (from.equals(to)) return value;

        switch (type) {
            case "Length":
                double meters = value * LENGTH_TO_METERS.get(from);
                return meters / LENGTH_TO_METERS.get(to);
            case "Weight":
                double kg = value * WEIGHT_TO_KG.get(from);
                return kg / WEIGHT_TO_KG.get(to);
            case "Temperature":
                return convertTemperature(value, from, to);
            default:
                throw new IllegalArgumentException("Unknown converter type: " + type);
        }
    }

    public static double convertTemperature(double value, String from, String to) {
        if (from.equals(to)) return value;

        double celsius;
        if (from.equals("Celsius")) {
            celsius = value;
        } else if (from.equals("Fahrenheit")) {
            celsius = (value - 32) * 5.0 / 9.0;
        } else {
            celsius = value - 273.15;
        }

        if (to.equals("Celsius")) {
            return celsius;
        } else if (to.equals("Fahrenheit")) {
            return (celsius * 9.0 / 5.0) + 32;
        } else {
            return celsius + 273.15;
        }
    }
}