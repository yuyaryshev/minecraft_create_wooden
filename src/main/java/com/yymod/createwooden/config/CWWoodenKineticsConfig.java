package com.yymod.createwooden.config;

import net.createmod.catnip.config.ConfigBase;

public class CWWoodenKineticsConfig extends ConfigBase {

    public static final float DEFAULT_STRESS_IMPACT_WATER_WHEEL_FRACTION = 0.125f;
    public static final int DEFAULT_SAFE_SPEED_RPM = 16;
    public static final int DEFAULT_MAX_SPEED_RPM = 256;
    public static final int DEFAULT_SAFE_STRESS_WATER_WHEELS = 4;
    public static final int DEFAULT_MAX_STRESS_WATER_WHEELS = 12;
    public static final int DEFAULT_BREAK_ROTATIONS_AT_MAX_SPEED = 1024;
    public static final int DEFAULT_BREAK_ROTATIONS_AT_MAX_STRESS = 1024;

    public final ConfigFloat stressImpactWaterWheelFraction;
    public final ConfigInt safeSpeedRpm;
    public final ConfigInt maxSpeedRpm;
    public final ConfigInt safeStressWaterWheels;
    public final ConfigInt maxStressWaterWheels;
    public final ConfigInt breakRotationsAtMaxSpeed;
    public final ConfigInt breakRotationsAtMaxStress;

    public CWWoodenKineticsConfig() {
        stressImpactWaterWheelFraction = f(DEFAULT_STRESS_IMPACT_WATER_WHEEL_FRACTION, 0.0f, 64.0f,
                "stressImpactWaterWheelFraction", Comments.stressImpactWaterWheelFraction);
        safeSpeedRpm = i(DEFAULT_SAFE_SPEED_RPM, 1, 1024, "safeSpeedRpm", Comments.safeSpeedRpm);
        maxSpeedRpm = i(DEFAULT_MAX_SPEED_RPM, 1, 4096, "maxSpeedRpm", Comments.maxSpeedRpm);
        safeStressWaterWheels = i(DEFAULT_SAFE_STRESS_WATER_WHEELS, 0, 1024,
                "safeStressWaterWheels", Comments.safeStressWaterWheels);
        maxStressWaterWheels = i(DEFAULT_MAX_STRESS_WATER_WHEELS, 1, 1024,
                "maxStressWaterWheels", Comments.maxStressWaterWheels);
        breakRotationsAtMaxSpeed = i(DEFAULT_BREAK_ROTATIONS_AT_MAX_SPEED, 1, 1000000,
                "breakRotationsAtMaxSpeed", Comments.breakRotationsAtMaxSpeed);
        breakRotationsAtMaxStress = i(DEFAULT_BREAK_ROTATIONS_AT_MAX_STRESS, 1, 1000000,
                "breakRotationsAtMaxStress", Comments.breakRotationsAtMaxStress);
    }

    @Override
    public String getName() {
        return "woodenKinetics";
    }

    private static class Comments {
        static String stressImpactWaterWheelFraction = "Stress impact per wooden cog, as a fraction of a Water Wheel's capacity.";
        static String safeSpeedRpm = "Safe speed threshold in RPM. Above this, wooden components can start breaking.";
        static String maxSpeedRpm = "Speed in RPM that maps to breakRotationsAtMaxSpeed.";
        static String safeStressWaterWheels = "Safe stress threshold in Water Wheel capacity units.";
        static String maxStressWaterWheels = "Stress in Water Wheel units that maps to breakRotationsAtMaxStress.";
        static String breakRotationsAtMaxSpeed = "Rotations per break event when at maxSpeedRpm (lower is more fragile).";
        static String breakRotationsAtMaxStress = "Rotations per break event when at maxStressWaterWheels (lower is more fragile).";
    }
}
