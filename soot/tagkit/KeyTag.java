// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KeyTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            Tag

public class KeyTag
    implements Tag
{

    public KeyTag(int r, int g, int b, String k, String type)
    {
        red = r;
        green = g;
        blue = b;
        key = k;
        analysisType = type;
    }

    public KeyTag(int color, String k, String type)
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
        key = k;
        analysisType = type;
    }

    public KeyTag(int color, String k)
    {
        this(color, k, null);
    }

    public int red()
    {
        return red;
    }

    public int green()
    {
        return green;
    }

    public int blue()
    {
        return blue;
    }

    public String key()
    {
        return key;
    }

    public String analysisType()
    {
        return analysisType;
    }

    public String getName()
    {
        return "KeyTag";
    }

    public byte[] getValue()
    {
        return new byte[4];
    }

    public static final String NAME = "KeyTag";
    private final int red;
    private final int green;
    private final int blue;
    private final String key;
    private final String analysisType;
}
