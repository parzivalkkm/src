// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.internal;

import com.lowagie.text.pdf.*;
import com.lowagie.text.pdf.interfaces.PdfXConformance;
import java.awt.Color;

public class PdfXConformanceImp
    implements PdfXConformance
{

    public PdfXConformanceImp()
    {
        pdfxConformance = 0;
    }

    public void setPDFXConformance(int i)
    {
        pdfxConformance = i;
    }

    public int getPDFXConformance()
    {
        return pdfxConformance;
    }

    public boolean isPdfX()
    {
        return pdfxConformance != 0;
    }

    public boolean isPdfX1A2001()
    {
        return pdfxConformance == 1;
    }

    public boolean isPdfX32002()
    {
        return pdfxConformance == 2;
    }

    public boolean isPdfA1()
    {
        return pdfxConformance == 3 || pdfxConformance == 4;
    }

    public boolean isPdfA1A()
    {
        return pdfxConformance == 3;
    }

    public void completeInfoDictionary(PdfDictionary pdfdictionary)
    {
        if(isPdfX() && !isPdfA1())
        {
            if(pdfdictionary.get(PdfName.GTS_PDFXVERSION) == null)
                if(isPdfX1A2001())
                {
                    pdfdictionary.put(PdfName.GTS_PDFXVERSION, new PdfString("PDF/X-1:2001"));
                    pdfdictionary.put(new PdfName("GTS_PDFXConformance"), new PdfString("PDF/X-1a:2001"));
                } else
                if(isPdfX32002())
                    pdfdictionary.put(PdfName.GTS_PDFXVERSION, new PdfString("PDF/X-3:2002"));
            if(pdfdictionary.get(PdfName.TITLE) == null)
                pdfdictionary.put(PdfName.TITLE, new PdfString("Pdf document"));
            if(pdfdictionary.get(PdfName.CREATOR) == null)
                pdfdictionary.put(PdfName.CREATOR, new PdfString("Unknown"));
            if(pdfdictionary.get(PdfName.TRAPPED) == null)
                pdfdictionary.put(PdfName.TRAPPED, new PdfName("False"));
        }
    }

    public void completeExtraCatalog(PdfDictionary pdfdictionary)
    {
        if(isPdfX() && !isPdfA1() && pdfdictionary.get(PdfName.OUTPUTINTENTS) == null)
        {
            PdfDictionary pdfdictionary1 = new PdfDictionary(PdfName.OUTPUTINTENT);
            pdfdictionary1.put(PdfName.OUTPUTCONDITION, new PdfString("SWOP CGATS TR 001-1995"));
            pdfdictionary1.put(PdfName.OUTPUTCONDITIONIDENTIFIER, new PdfString("CGATS TR 001"));
            pdfdictionary1.put(PdfName.REGISTRYNAME, new PdfString("http://www.color.org"));
            pdfdictionary1.put(PdfName.INFO, new PdfString(""));
            pdfdictionary1.put(PdfName.S, PdfName.GTS_PDFX);
            pdfdictionary.put(PdfName.OUTPUTINTENTS, new PdfArray(pdfdictionary1));
        }
    }

    public static void checkPDFXConformance(PdfWriter pdfwriter, int i, Object obj)
    {
        if(pdfwriter == null || !pdfwriter.isPdfX())
            return;
        int j = pdfwriter.getPDFXConformance();
label0:
        switch(i)
        {
        case 2: // '\002'
        default:
            break;

        case 1: // '\001'
            switch(j)
            {
            case 1: // '\001'
                if(obj instanceof ExtendedColor)
                {
                    ExtendedColor extendedcolor = (ExtendedColor)obj;
                    switch(extendedcolor.getType())
                    {
                    case 1: // '\001'
                    case 2: // '\002'
                        return;

                    case 0: // '\0'
                        throw new PdfXConformanceException("Colorspace RGB is not allowed.");

                    case 3: // '\003'
                        SpotColor spotcolor = (SpotColor)extendedcolor;
                        checkPDFXConformance(pdfwriter, 1, spotcolor.getPdfSpotColor().getAlternativeCS());
                        break;

                    case 5: // '\005'
                        ShadingColor shadingcolor = (ShadingColor)extendedcolor;
                        checkPDFXConformance(pdfwriter, 1, shadingcolor.getPdfShadingPattern().getShading().getColorSpace());
                        break;

                    case 4: // '\004'
                        PatternColor patterncolor = (PatternColor)extendedcolor;
                        checkPDFXConformance(pdfwriter, 1, patterncolor.getPainter().getDefaultColor());
                        break;
                    }
                } else
                if(obj instanceof Color)
                    throw new PdfXConformanceException("Colorspace RGB is not allowed.");
                break;
            }
            break;

        case 3: // '\003'
            if(j == 1)
                throw new PdfXConformanceException("Colorspace RGB is not allowed.");
            break;

        case 4: // '\004'
            if(!((BaseFont)obj).isEmbedded())
                throw new PdfXConformanceException("All the fonts must be embedded.");
            break;

        case 5: // '\005'
            PdfImage pdfimage = (PdfImage)obj;
            if(pdfimage.get(PdfName.SMASK) != null)
                throw new PdfXConformanceException("The /SMask key is not allowed in images.");
            switch(j)
            {
            default:
                break;

            case 1: // '\001'
                PdfObject pdfobject = pdfimage.get(PdfName.COLORSPACE);
                if(pdfobject == null)
                    return;
                if(pdfobject.isName())
                {
                    if(PdfName.DEVICERGB.equals(pdfobject))
                        throw new PdfXConformanceException("Colorspace RGB is not allowed.");
                    break label0;
                }
                if(pdfobject.isArray() && PdfName.CALRGB.equals(((PdfArray)pdfobject).getPdfObject(0)))
                    throw new PdfXConformanceException("Colorspace CalRGB is not allowed.");
                break;
            }
            break;

        case 6: // '\006'
            PdfDictionary pdfdictionary = (PdfDictionary)obj;
            PdfObject pdfobject1 = pdfdictionary.get(PdfName.BM);
            if(pdfobject1 != null && !PdfGState.BM_NORMAL.equals(pdfobject1) && !PdfGState.BM_COMPATIBLE.equals(pdfobject1))
                throw new PdfXConformanceException("Blend mode " + pdfobject1.toString() + " not allowed.");
            pdfobject1 = pdfdictionary.get(PdfName.CA);
            double d = 0.0D;
            if(pdfobject1 != null && (d = ((PdfNumber)pdfobject1).doubleValue()) != 1.0D)
                throw new PdfXConformanceException("Transparency is not allowed: /CA = " + d);
            pdfobject1 = pdfdictionary.get(PdfName.ca);
            d = 0.0D;
            if(pdfobject1 != null && (d = ((PdfNumber)pdfobject1).doubleValue()) != 1.0D)
                throw new PdfXConformanceException("Transparency is not allowed: /ca = " + d);
            break;

        case 7: // '\007'
            throw new PdfXConformanceException("Layers are not allowed.");
        }
    }

    public static final int PDFXKEY_COLOR = 1;
    public static final int PDFXKEY_CMYK = 2;
    public static final int PDFXKEY_RGB = 3;
    public static final int PDFXKEY_FONT = 4;
    public static final int PDFXKEY_IMAGE = 5;
    public static final int PDFXKEY_GSTATE = 6;
    public static final int PDFXKEY_LAYER = 7;
    protected int pdfxConformance;
}
