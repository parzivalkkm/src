// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.awt.Color;

// Referenced classes of package com.lowagie.text.pdf:
//            ExtendedColor, PdfSpotColor

public class SpotColor extends ExtendedColor
{

    public SpotColor(PdfSpotColor pdfspotcolor, float f)
    {
        super(3, ((float)pdfspotcolor.getAlternativeCS().getRed() / 255F - 1.0F) * f + 1.0F, ((float)pdfspotcolor.getAlternativeCS().getGreen() / 255F - 1.0F) * f + 1.0F, ((float)pdfspotcolor.getAlternativeCS().getBlue() / 255F - 1.0F) * f + 1.0F);
        spot = pdfspotcolor;
        tint = f;
    }

    public SpotColor(PdfSpotColor pdfspotcolor)
    {
        this(pdfspotcolor, pdfspotcolor.getTint());
    }

    public PdfSpotColor getPdfSpotColor()
    {
        return spot;
    }

    public float getTint()
    {
        return tint;
    }

    public boolean equals(Object obj)
    {
        return this == obj;
    }

    public int hashCode()
    {
        return spot.hashCode() ^ Float.floatToIntBits(tint);
    }

    private static final long serialVersionUID = 0xa92aa77bcd25fcb1L;
    PdfSpotColor spot;
    float tint;
}
