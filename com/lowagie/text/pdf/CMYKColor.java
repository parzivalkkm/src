// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            ExtendedColor

public class CMYKColor extends ExtendedColor
{

    public CMYKColor(int i, int j, int k, int l)
    {
        this((float)i / 255F, (float)j / 255F, (float)k / 255F, (float)l / 255F);
    }

    public CMYKColor(float f, float f1, float f2, float f3)
    {
        super(2, 1.0F - f - f3, 1.0F - f1 - f3, 1.0F - f2 - f3);
        cyan = normalize(f);
        magenta = normalize(f1);
        yellow = normalize(f2);
        black = normalize(f3);
    }

    public float getCyan()
    {
        return cyan;
    }

    public float getMagenta()
    {
        return magenta;
    }

    public float getYellow()
    {
        return yellow;
    }

    public float getBlack()
    {
        return black;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof CMYKColor))
        {
            return false;
        } else
        {
            CMYKColor cmykcolor = (CMYKColor)obj;
            return cyan == cmykcolor.cyan && magenta == cmykcolor.magenta && yellow == cmykcolor.yellow && black == cmykcolor.black;
        }
    }

    public int hashCode()
    {
        return Float.floatToIntBits(cyan) ^ Float.floatToIntBits(magenta) ^ Float.floatToIntBits(yellow) ^ Float.floatToIntBits(black);
    }

    private static final long serialVersionUID = 0x527077067e7016e4L;
    float cyan;
    float magenta;
    float yellow;
    float black;
}
