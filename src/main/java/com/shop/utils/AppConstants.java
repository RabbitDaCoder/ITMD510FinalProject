package com.shop.utils;

public class AppConstants {
    // Optional presets (not enforced unless USE_FIXED_SIZE is true)
    public static final double MOBILE_WIDTH = 360;
    public static final double MOBILE_HEIGHT = 650;

    public static final double DESKTOP_WIDTH = 1280;
    public static final double DESKTOP_HEIGHT = 700;

    // Controls whether SceneLoader forces a fixed size or preserves current window size
    // Set to false to keep whatever size the user has set when navigating between pages.
    public static final boolean USE_FIXED_SIZE = false;

    // When USE_FIXED_SIZE = true, these values will be applied to new scenes
    public static final double STAGE_WIDTH = DESKTOP_WIDTH;  // or MOBILE_WIDTH
    public static final double STAGE_HEIGHT = DESKTOP_HEIGHT; // or MOBILE_HEIGHT

    // Optional minimum size to keep UI usable on small screens
    public static final double MIN_WIDTH = 360;
    public static final double MIN_HEIGHT = 480;
}
