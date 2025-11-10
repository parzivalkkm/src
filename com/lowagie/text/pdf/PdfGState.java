// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfNumber, PdfName, PdfBoolean

public class PdfGState extends PdfDictionary
{

    public PdfGState()
    {
    }

    public void setOverPrintStroking(boolean flag)
    {
        put(PdfName.OP, flag ? ((PdfObject) (PdfBoolean.PDFTRUE)) : ((PdfObject) (PdfBoolean.PDFFALSE)));
    }

    public void setOverPrintNonStroking(boolean flag)
    {
        put(PdfName.op, flag ? ((PdfObject) (PdfBoolean.PDFTRUE)) : ((PdfObject) (PdfBoolean.PDFFALSE)));
    }

    public void setOverPrintMode(int i)
    {
        put(PdfName.OPM, new PdfNumber(i != 0 ? 1 : 0));
    }

    public void setStrokeOpacity(float f)
    {
        put(PdfName.CA, new PdfNumber(f));
    }

    public void setFillOpacity(float f)
    {
        put(PdfName.ca, new PdfNumber(f));
    }

    public void setAlphaIsShape(boolean flag)
    {
        put(PdfName.AIS, flag ? ((PdfObject) (PdfBoolean.PDFTRUE)) : ((PdfObject) (PdfBoolean.PDFFALSE)));
    }

    public void setTextKnockout(boolean flag)
    {
        put(PdfName.TK, flag ? ((PdfObject) (PdfBoolean.PDFTRUE)) : ((PdfObject) (PdfBoolean.PDFFALSE)));
    }

    public void setBlendMode(PdfName pdfname)
    {
        put(PdfName.BM, pdfname);
    }

    public static final PdfName BM_NORMAL = new PdfName("Normal");
    public static final PdfName BM_COMPATIBLE = new PdfName("Compatible");
    public static final PdfName BM_MULTIPLY = new PdfName("Multiply");
    public static final PdfName BM_SCREEN = new PdfName("Screen");
    public static final PdfName BM_OVERLAY = new PdfName("Overlay");
    public static final PdfName BM_DARKEN = new PdfName("Darken");
    public static final PdfName BM_LIGHTEN = new PdfName("Lighten");
    public static final PdfName BM_COLORDODGE = new PdfName("ColorDodge");
    public static final PdfName BM_COLORBURN = new PdfName("ColorBurn");
    public static final PdfName BM_HARDLIGHT = new PdfName("HardLight");
    public static final PdfName BM_SOFTLIGHT = new PdfName("SoftLight");
    public static final PdfName BM_DIFFERENCE = new PdfName("Difference");
    public static final PdfName BM_EXCLUSION = new PdfName("Exclusion");

}
