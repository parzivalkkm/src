// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            ExtendedColor, PdfShadingPattern

public class ShadingColor extends ExtendedColor
{

    public ShadingColor(PdfShadingPattern pdfshadingpattern)
    {
        super(5, 0.5F, 0.5F, 0.5F);
        shadingPattern = pdfshadingpattern;
    }

    public PdfShadingPattern getPdfShadingPattern()
    {
        return shadingPattern;
    }

    public boolean equals(Object obj)
    {
        return this == obj;
    }

    public int hashCode()
    {
        return shadingPattern.hashCode();
    }

    private static final long serialVersionUID = 0x42dcb95012ab551fL;
    PdfShadingPattern shadingPattern;
}
