// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ColorTag.java

package soot.tagkit;

import java.awt.Color;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.tagkit:
//            Tag

public class ColorTag
    implements Tag
{

    public ColorTag(Color c)
    {
        this(c.getRed(), c.getGreen(), c.getBlue(), false, "Unknown");
    }

    public ColorTag(int r, int g, int b)
    {
        this(r, g, b, false, "Unknown");
    }

    public ColorTag(int r, int g, int b, boolean fg)
    {
        this(r, g, b, fg, "Unknown");
    }

    public ColorTag(int r, int g, int b, String type)
    {
        this(r, g, b, false, type);
    }

    public ColorTag(int r, int g, int b, boolean fg, String type)
    {
        red = r;
        green = g;
        blue = b;
        foreground = fg;
        analysisType = type;
    }

    public ColorTag(int color)
    {
        this(color, false, "Unknown");
    }

    public ColorTag(int color, String type)
    {
        this(color, false, type);
    }

    public ColorTag(int color, boolean fg)
    {
        this(color, fg, "Unknown");
    }

    public ColorTag(int color, boolean fg, String type)
    {
        switch(color)
        {
        case 0: // '\0'
            red = 255;
            green = 0;
            blue = 0;
            break;

        case 1: // '\001'
            red = 45;
            green = 255;
            blue = 84;
            break;

        case 2: // '\002'
            red = 255;
            green = 248;
            blue = 35;
            break;

        case 3: // '\003'
            red = 174;
            green = 210;
            blue = 255;
            break;

        case 4: // '\004'
            red = 255;
            green = 163;
            blue = 0;
            break;

        case 5: // '\005'
            red = 159;
            green = 34;
            blue = 193;
            break;

        default:
            red = 220;
            green = 220;
            blue = 220;
            break;
        }
        foreground = fg;
        analysisType = type;
    }

    public String getAnalysisType()
    {
        return analysisType;
    }

    public int getRed()
    {
        return red;
    }

    public int getGreen()
    {
        return green;
    }

    public int getBlue()
    {
        return blue;
    }

    public boolean isForeground()
    {
        return foreground;
    }

    public String getName()
    {
        return "ColorTag";
    }

    public byte[] getValue()
    {
        return new byte[2];
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(red).append(" ").append(green).append(" ").append(blue).toString();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/tagkit/ColorTag);
    public static final String NAME = "ColorTag";
    public static final int RED = 0;
    public static final int GREEN = 1;
    public static final int YELLOW = 2;
    public static final int BLUE = 3;
    public static final int ORANGE = 4;
    public static final int PURPLE = 5;
    private static final boolean DEFAULT_FOREGROUND = false;
    private static final String DEFAULT_ANALYSIS_TYPE = "Unknown";
    private final int red;
    private final int green;
    private final int blue;
    private final boolean foreground;
    private final String analysisType;

}
