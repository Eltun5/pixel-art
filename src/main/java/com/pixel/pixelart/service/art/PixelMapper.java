package com.pixel.pixelart.service.art;

public class PixelMapper {
    public static int getInt(int r, int g, int b){
        return (r << 16) | (g << 8) | b;
    }

    public static int[] getColors(int color){
        int r = (color >> 16) & 0xFF;
        int g = (color >> 8) & 0xFF;
        int b = color & 0xFF;

        return new int[]{r, g, b};
    }
}
