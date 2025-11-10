// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.awt.Color;
import java.io.IOException;

// Referenced classes of package com.lowagie.text.pdf:
//            SpotColor, GrayColor, CMYKColor, PdfDictionary, 
//            PdfNumber, PdfArray, PdfName, ExtendedColor, 
//            PdfWriter, ColorDetails, PdfFunction, PdfBoolean, 
//            PdfIndirectReference

public class PdfShading
{

    protected PdfShading(PdfWriter pdfwriter)
    {
        antiAlias = false;
        writer = pdfwriter;
    }

    protected void setColorSpace(Color color)
    {
        cspace = color;
        int i = ExtendedColor.getType(color);
        Object obj = null;
        switch(i)
        {
        case 1: // '\001'
            obj = PdfName.DEVICEGRAY;
            break;

        case 2: // '\002'
            obj = PdfName.DEVICECMYK;
            break;

        case 3: // '\003'
            SpotColor spotcolor = (SpotColor)color;
            colorDetails = writer.addSimple(spotcolor.getPdfSpotColor());
            obj = colorDetails.getIndirectReference();
            break;

        case 4: // '\004'
        case 5: // '\005'
            throwColorSpaceError();
            // fall through

        default:
            obj = PdfName.DEVICERGB;
            break;
        }
        shading.put(PdfName.COLORSPACE, ((PdfObject) (obj)));
    }

    public Color getColorSpace()
    {
        return cspace;
    }

    public static void throwColorSpaceError()
    {
        throw new IllegalArgumentException("A tiling or shading pattern cannot be used as a color space in a shading pattern");
    }

    public static void checkCompatibleColors(Color color, Color color1)
    {
        int i = ExtendedColor.getType(color);
        int j = ExtendedColor.getType(color1);
        if(i != j)
            throw new IllegalArgumentException("Both colors must be of the same type.");
        if(i == 3 && ((SpotColor)color).getPdfSpotColor() != ((SpotColor)color1).getPdfSpotColor())
            throw new IllegalArgumentException("The spot color must be the same, only the tint can vary.");
        if(i == 4 || i == 5)
            throwColorSpaceError();
    }

    public static float[] getColorArray(Color color)
    {
        int i = ExtendedColor.getType(color);
        switch(i)
        {
        case 1: // '\001'
            return (new float[] {
                ((GrayColor)color).getGray()
            });

        case 2: // '\002'
            CMYKColor cmykcolor = (CMYKColor)color;
            return (new float[] {
                cmykcolor.getCyan(), cmykcolor.getMagenta(), cmykcolor.getYellow(), cmykcolor.getBlack()
            });

        case 3: // '\003'
            return (new float[] {
                ((SpotColor)color).getTint()
            });

        case 0: // '\0'
            return (new float[] {
                (float)color.getRed() / 255F, (float)color.getGreen() / 255F, (float)color.getBlue() / 255F
            });
        }
        throwColorSpaceError();
        return null;
    }

    public static PdfShading type1(PdfWriter pdfwriter, Color color, float af[], float af1[], PdfFunction pdffunction)
    {
        PdfShading pdfshading = new PdfShading(pdfwriter);
        pdfshading.shading = new PdfDictionary();
        pdfshading.shadingType = 1;
        pdfshading.shading.put(PdfName.SHADINGTYPE, new PdfNumber(pdfshading.shadingType));
        pdfshading.setColorSpace(color);
        if(af != null)
            pdfshading.shading.put(PdfName.DOMAIN, new PdfArray(af));
        if(af1 != null)
            pdfshading.shading.put(PdfName.MATRIX, new PdfArray(af1));
        pdfshading.shading.put(PdfName.FUNCTION, pdffunction.getReference());
        return pdfshading;
    }

    public static PdfShading type2(PdfWriter pdfwriter, Color color, float af[], float af1[], PdfFunction pdffunction, boolean aflag[])
    {
        PdfShading pdfshading = new PdfShading(pdfwriter);
        pdfshading.shading = new PdfDictionary();
        pdfshading.shadingType = 2;
        pdfshading.shading.put(PdfName.SHADINGTYPE, new PdfNumber(pdfshading.shadingType));
        pdfshading.setColorSpace(color);
        pdfshading.shading.put(PdfName.COORDS, new PdfArray(af));
        if(af1 != null)
            pdfshading.shading.put(PdfName.DOMAIN, new PdfArray(af1));
        pdfshading.shading.put(PdfName.FUNCTION, pdffunction.getReference());
        if(aflag != null && (aflag[0] || aflag[1]))
        {
            PdfArray pdfarray = new PdfArray(aflag[0] ? ((PdfObject) (PdfBoolean.PDFTRUE)) : ((PdfObject) (PdfBoolean.PDFFALSE)));
            pdfarray.add(aflag[1] ? ((PdfObject) (PdfBoolean.PDFTRUE)) : ((PdfObject) (PdfBoolean.PDFFALSE)));
            pdfshading.shading.put(PdfName.EXTEND, pdfarray);
        }
        return pdfshading;
    }

    public static PdfShading type3(PdfWriter pdfwriter, Color color, float af[], float af1[], PdfFunction pdffunction, boolean aflag[])
    {
        PdfShading pdfshading = type2(pdfwriter, color, af, af1, pdffunction, aflag);
        pdfshading.shadingType = 3;
        pdfshading.shading.put(PdfName.SHADINGTYPE, new PdfNumber(pdfshading.shadingType));
        return pdfshading;
    }

    public static PdfShading simpleAxial(PdfWriter pdfwriter, float f, float f1, float f2, float f3, Color color, Color color1, boolean flag, 
            boolean flag1)
    {
        checkCompatibleColors(color, color1);
        PdfFunction pdffunction = PdfFunction.type2(pdfwriter, new float[] {
            0.0F, 1.0F
        }, null, getColorArray(color), getColorArray(color1), 1.0F);
        return type2(pdfwriter, color, new float[] {
            f, f1, f2, f3
        }, null, pdffunction, new boolean[] {
            flag, flag1
        });
    }

    public static PdfShading simpleAxial(PdfWriter pdfwriter, float f, float f1, float f2, float f3, Color color, Color color1)
    {
        return simpleAxial(pdfwriter, f, f1, f2, f3, color, color1, true, true);
    }

    public static PdfShading simpleRadial(PdfWriter pdfwriter, float f, float f1, float f2, float f3, float f4, float f5, Color color, 
            Color color1, boolean flag, boolean flag1)
    {
        checkCompatibleColors(color, color1);
        PdfFunction pdffunction = PdfFunction.type2(pdfwriter, new float[] {
            0.0F, 1.0F
        }, null, getColorArray(color), getColorArray(color1), 1.0F);
        return type3(pdfwriter, color, new float[] {
            f, f1, f2, f3, f4, f5
        }, null, pdffunction, new boolean[] {
            flag, flag1
        });
    }

    public static PdfShading simpleRadial(PdfWriter pdfwriter, float f, float f1, float f2, float f3, float f4, float f5, Color color, 
            Color color1)
    {
        return simpleRadial(pdfwriter, f, f1, f2, f3, f4, f5, color, color1, true, true);
    }

    PdfName getShadingName()
    {
        return shadingName;
    }

    PdfIndirectReference getShadingReference()
    {
        if(shadingReference == null)
            shadingReference = writer.getPdfIndirectReference();
        return shadingReference;
    }

    void setName(int i)
    {
        shadingName = new PdfName("Sh" + i);
    }

    void addToBody()
        throws IOException
    {
        if(bBox != null)
            shading.put(PdfName.BBOX, new PdfArray(bBox));
        if(antiAlias)
            shading.put(PdfName.ANTIALIAS, PdfBoolean.PDFTRUE);
        writer.addToBody(shading, getShadingReference());
    }

    PdfWriter getWriter()
    {
        return writer;
    }

    ColorDetails getColorDetails()
    {
        return colorDetails;
    }

    public float[] getBBox()
    {
        return bBox;
    }

    public void setBBox(float af[])
    {
        if(af.length != 4)
        {
            throw new IllegalArgumentException("BBox must be a 4 element array.");
        } else
        {
            bBox = af;
            return;
        }
    }

    public boolean isAntiAlias()
    {
        return antiAlias;
    }

    public void setAntiAlias(boolean flag)
    {
        antiAlias = flag;
    }

    protected PdfDictionary shading;
    protected PdfWriter writer;
    protected int shadingType;
    protected ColorDetails colorDetails;
    protected PdfName shadingName;
    protected PdfIndirectReference shadingReference;
    private Color cspace;
    protected float bBox[];
    protected boolean antiAlias;
}
