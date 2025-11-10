// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.awt.Color;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfName, PdfArray, ExtendedColor, GrayColor, 
//            CMYKColor, PdfFunction, PdfWriter, PdfObject

public class PdfSpotColor
{

    public PdfSpotColor(String s, float f, Color color)
    {
        name = new PdfName(s);
        tint = f;
        altcs = color;
    }

    public float getTint()
    {
        return tint;
    }

    public Color getAlternativeCS()
    {
        return altcs;
    }

    protected PdfObject getSpotObject(PdfWriter pdfwriter)
    {
        PdfArray pdfarray = new PdfArray(PdfName.SEPARATION);
        pdfarray.add(name);
        PdfFunction pdffunction = null;
        if(altcs instanceof ExtendedColor)
        {
            int i = ((ExtendedColor)altcs).type;
            switch(i)
            {
            case 1: // '\001'
                pdfarray.add(PdfName.DEVICEGRAY);
                pdffunction = PdfFunction.type2(pdfwriter, new float[] {
                    0.0F, 1.0F
                }, null, new float[] {
                    0.0F
                }, new float[] {
                    ((GrayColor)altcs).getGray()
                }, 1.0F);
                break;

            case 2: // '\002'
                pdfarray.add(PdfName.DEVICECMYK);
                CMYKColor cmykcolor = (CMYKColor)altcs;
                pdffunction = PdfFunction.type2(pdfwriter, new float[] {
                    0.0F, 1.0F
                }, null, new float[] {
                    0.0F, 0.0F, 0.0F, 0.0F
                }, new float[] {
                    cmykcolor.getCyan(), cmykcolor.getMagenta(), cmykcolor.getYellow(), cmykcolor.getBlack()
                }, 1.0F);
                break;

            default:
                throw new RuntimeException("Only RGB, Gray and CMYK are supported as alternative color spaces.");
            }
        } else
        {
            pdfarray.add(PdfName.DEVICERGB);
            pdffunction = PdfFunction.type2(pdfwriter, new float[] {
                0.0F, 1.0F
            }, null, new float[] {
                1.0F, 1.0F, 1.0F
            }, new float[] {
                (float)altcs.getRed() / 255F, (float)altcs.getGreen() / 255F, (float)altcs.getBlue() / 255F
            }, 1.0F);
        }
        pdfarray.add(pdffunction.getReference());
        return pdfarray;
    }

    protected float tint;
    public PdfName name;
    public Color altcs;
}
