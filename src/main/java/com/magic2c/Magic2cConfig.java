package com.magic2c;
public class Magic2cConfig {
    public static boolean tracers = false, tracersAll = false, playerFrames = true, nametags = true, miniHp = true, bombCounter = true;
    public static float tracerHue = 183f, tracerWidth = 1.6f;
    public static boolean hitmarker = true, hitEffects = true, handAnimation = true, targetHud = true, targetHudAbovePlayer = true;
    public static boolean viewmodelEnabled = true;
    public static float vmX = 0f, vmY = 0f, vmZ = 0f, vmScale = 1f;
    public static String bombTarget = null;
    public static long bombEndTimeMs = 0L;
    public static void triggerBomb(String name) { bombTarget = name; bombEndTimeMs = System.currentTimeMillis() + 60_000L; }
    public static int getBombSecondsLeft() {
        if (bombTarget == null) return 0;
        long diff = bombEndTimeMs - System.currentTimeMillis();
        if (diff <= 0) { bombTarget = null; return 0; }
        return (int) Math.ceil(diff / 1000.0);
    }
}
