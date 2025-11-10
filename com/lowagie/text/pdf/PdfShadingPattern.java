// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfNumber, PdfName, PdfArray, 
//            PdfShading, PdfWriter, PdfIndirectReference, ColorDetails

public class PdfShadingPattern extends PdfDictionary
{

    public PdfShadingPattern(PdfShading pdfshading)
    {
        writer = pdfshading.getWriter();
        put(PdfName.PATTERNTYPE, new PdfNumber(2));
        shading = pdfshading;
    }

    PdfName getPatternName()
    {
        return patternName;
    }

    PdfName getShadingName()
    {
        return shading.getShadingName();
    }

    PdfIndirectReference getPatternReference()
    {
        if(patternReference == null)
            patternReference = writer.getPdfIndirectReference();
        return patternReference;
    }

    PdfIndirectReference getShadingReference()
    {
        return shading.getShadingReference();
    }

    void setName(int i)
    {
        patternName = new PdfName("P" + i);
    }

    void addToBody()
        throws IOException
    {
        put(PdfName.SHADING, getShadingReference());
        put(PdfName.MATRIX, new PdfArray(matrix));
        writer.addToBody(this, getPatternReference());
    }

    public void setMatrix(float af[])
    {
        if(af.length != 6)
        {
            throw new RuntimeException("The matrix size must be 6.");
        } else
        {
            matrix = af;
            return;
        }
    }

    public float[] getMatrix()
    {
        return matrix;
    }

    public PdfShading getShading()
    {
        return shading;
    }

    ColorDetails getColorDetails()
    {
        return shading.getColorDetails();
    }

    protected PdfShading shading;
    protected PdfWriter writer;
    protected float matrix[] = {
        1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F
    };
    protected PdfName patternName;
    protected PdfIndirectReference patternReference;
}
