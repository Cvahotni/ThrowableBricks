package me.spectral8420.throwableBricks;

public class GlobalState {
    public static boolean isEnabled = true;

    public static void setIsEnabled(boolean isEnabled) {
        GlobalState.isEnabled = isEnabled;
    }

    public static boolean isEnabled() {
        return isEnabled;
    }
}
