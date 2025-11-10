// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import java.awt.Color;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfTemplate, PdfPattern, PdfWriter, PdfContentByte, 
//            PdfSpotColor

public final class PdfPatternPainter extends PdfTemplate
{

    private PdfPatternPainter()
    {
        stencil = false;
        type = 3;
    }

    PdfPatternPainter(PdfWriter pdfwriter)
    {
        super(pdfwriter);
        stencil = false;
        type = 3;
    }

    PdfPatternPainter(PdfWriter pdfwriter, Color color)
    {
        this(pdfwriter);
        stencil = true;
        if(color == null)
            defaultColor = Color.gray;
        else
            defaultColor = color;
    }

    public void setXStep(float f)
    {
        xstep = f;
    }

    public void setYStep(float f)
    {
        ystep = f;
    }

    public float getXStep()
    {
        return xstep;
    }

    public float getYStep()
    {
        return ystep;
    }

    public boolean isStencil()
    {
        return stencil;
    }

    public void setPatternMatrix(float f, float f1, float f2, float f3, float f4, float f5)
    {
        setMatrix(f, f1, f2, f3, f4, f5);
    }

    PdfPattern getPattern()
    {
        return new PdfPattern(this);
    }

    PdfPattern getPattern(int i)
    {
        return new PdfPattern(this, i);
    }

    public PdfContentByte getDuplicate()
    {
        PdfPatternPainter pdfpatternpainter = new PdfPatternPainter();
        pdfpatternpainter.writer = writer;
        pdfpatternpainter.pdf = pdf;
        pdfpatternpainter.thisReference = thisReference;
        pdfpatternpainter.pageResources = pageResources;
        pdfpatternpainter.bBox = new Rectangle(bBox);
        pdfpatternpainter.xstep = xstep;
        pdfpatternpainter.ystep = ystep;
        pdfpatternpainter.matrix = matrix;
        pdfpatternpainter.stencil = stencil;
        pdfpatternpainter.defaultColor = defaultColor;
        return pdfpatternpainter;
    }

    public Color getDefaultColor()
    {
        return defaultColor;
    }

    public void setGrayFill(float f)
    {
        checkNoColor();
        super.setGrayFill(f);
    }

    public void resetGrayFill()
    {
        checkNoColor();
        super.resetGrayFill();
    }

    public void setGrayStroke(float f)
    {
        checkNoColor();
        super.setGrayStroke(f);
    }

    public void resetGrayStroke()
    {
        checkNoColor();
        super.resetGrayStroke();
    }

    public void setRGBColorFillF(float f, float f1, float f2)
    {
        checkNoColor();
        super.setRGBColorFillF(f, f1, f2);
    }

    public void resetRGBColorFill()
    {
        checkNoColor();
        super.resetRGBColorFill();
    }

    public void setRGBColorStrokeF(float f, float f1, float f2)
    {
        checkNoColor();
        super.setRGBColorStrokeF(f, f1, f2);
    }

    public void resetRGBColorStroke()
    {
        checkNoColor();
        super.resetRGBColorStroke();
    }

    public void setCMYKColorFillF(float f, float f1, float f2, float f3)
    {
        checkNoColor();
        super.setCMYKColorFillF(f, f1, f2, f3);
    }

    public void resetCMYKColorFill()
    {
        checkNoColor();
        super.resetCMYKColorFill();
    }

    public void setCMYKColorStrokeF(float f, float f1, float f2, float f3)
    {
        checkNoColor();
        super.setCMYKColorStrokeF(f, f1, f2, f3);
    }

    public void resetCMYKColorStroke()
    {
        checkNoColor();
        super.resetCMYKColorStroke();
    }

    public void addImage(Image image, float f, float f1, float f2, float f3, float f4, float f5)
        throws DocumentException
    {
        if(stencil && !image.isMask())
            checkNoColor();
        super.addImage(image, f, f1, f2, f3, f4, f5);
    }

    public void setCMYKColorFill(int i, int j, int k, int l)
    {
        checkNoColor();
        super.setCMYKColorFill(i, j, k, l);
    }

    public void setCMYKColorStroke(int i, int j, int k, int l)
    {
        checkNoColor();
        super.setCMYKColorStroke(i, j, k, l);
    }

    public void setRGBColorFill(int i, int j, int k)
    {
        checkNoColor();
        super.setRGBColorFill(i, j, k);
    }

    public void setRGBColorStroke(int i, int j, int k)
    {
        checkNoColor();
        super.setRGBColorStroke(i, j, k);
    }

    public void setColorStroke(Color color)
    {
        checkNoColor();
        super.setColorStroke(color);
    }

    public void setColorFill(Color color)
    {
        checkNoColor();
        super.setColorFill(color);
    }

    public void setColorFill(PdfSpotColor pdfspotcolor, float f)
    {
        checkNoColor();
        super.setColorFill(pdfspotcolor, f);
    }

    public void setColorStroke(PdfSpotColor pdfspotcolor, float f)
    {
        checkNoColor();
        super.setColorStroke(pdfspotcolor, f);
    }

    public void setPatternFill(PdfPatternPainter pdfpatternpainter)
    {
        checkNoColor();
        super.setPatternFill(pdfpatternpainter);
    }

    public void setPatternFill(PdfPatternPainter pdfpatternpainter, Color color, float f)
    {
        checkNoColor();
        super.setPatternFill(pdfpatternpainter, color, f);
    }

    public void setPatternStroke(PdfPatternPainter pdfpatternpainter, Color color, float f)
    {
        checkNoColor();
        super.setPatternStroke(pdfpatternpainter, color, f);
    }

    public void setPatternStroke(PdfPatternPainter pdfpatternpainter)
    {
        checkNoColor();
        super.setPatternStroke(pdfpatternpainter);
    }

    void checkNoColor()
    {
        if(stencil)
            throw new RuntimeException("Colors are not allowed in uncolored tile patterns.");
        else
            return;
    }

    float xstep;
    float ystep;
    boolean stencil;
    Color defaultColor;
}
