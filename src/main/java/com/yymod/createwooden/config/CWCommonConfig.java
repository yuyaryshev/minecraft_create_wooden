package com.yymod.createwooden.config;

import net.createmod.catnip.config.ConfigBase;

public class CWCommonConfig extends ConfigBase {

    public final CWWoodenKineticsConfig woodenKinetics;

    public CWCommonConfig() {
        woodenKinetics = nested(0, CWWoodenKineticsConfig::new, Comments.woodenKinetics);
    }

    @Override
    public String getName() {
        return "common";
    }

    private static class Comments {
        static String woodenKinetics = "Wooden Kinetics";
    }
}
