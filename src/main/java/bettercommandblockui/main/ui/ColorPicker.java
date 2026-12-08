package bettercommandblockui.main.ui;

import net.minecraft.network.chat.Component;

public class ColorPicker {

    public enum COLOR{
        RED,
        GREEN,
        BLUE,
        ALPHA
    }

    private static int r = 0, g = 0, b = 0, a = 255;

    public static void setColor(COLOR color, int value){
        value = Math.min(Math.max(0,value),255);
        switch(color){
            case RED:
                r = value;
                break;
            case GREEN:
                g = value;
                break;
            case BLUE:
                b = value;
                break;
            case ALPHA:
                a = value;
                break;
        }
    }

    public static int getColor(COLOR color){
        return switch (color) {
            case RED -> r;
            case GREEN -> g;
            case BLUE -> b;
            case ALPHA -> a;
        };
    }

    public static int getInteger(boolean includeAlpha){
        return includeAlpha ? ((a << 24) | (r << 16) | (g << 8) | (b)) : ((r << 16) | (g << 8) | (b));
    }

    public static String getHexString(boolean includeAlpha){
        return Integer.toHexString(getInteger(includeAlpha));
    }

    public static String getFloatArray(boolean includeAlpha){
        return roundedFloat(r) + "," + roundedFloat(g) + "," + roundedFloat(b) + (includeAlpha ? ("," + roundedFloat(a)) : "");
    }

    private static String roundedFloat(int value){
        float exact = value/255f;
        return "" + (Math.round(exact * 100f) / 100f);
    }

}
