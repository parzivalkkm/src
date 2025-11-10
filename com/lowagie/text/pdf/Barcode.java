// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.Image;
import com.lowagie.text.Rectangle;
import java.awt.Color;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfContentByte, PdfTemplate, BaseFont

public abstract class Barcode
{

    public Barcode()
    {
        code = "";
        inkSpreading = 0.0F;
    }

    public float getX()
    {
        return x;
    }

    public void setX(float f)
    {
        x = f;
    }

    public float getN()
    {
        return n;
    }

    public void setN(float f)
    {
        n = f;
    }

    public BaseFont getFont()
    {
        return font;
    }

    public void setFont(BaseFont basefont)
    {
        font = basefont;
    }

    public float getSize()
    {
        return size;
    }

    public void setSize(float f)
    {
        size = f;
    }

    public float getBaseline()
    {
        return baseline;
    }

    public void setBaseline(float f)
    {
        baseline = f;
    }

    public float getBarHeight()
    {
        return barHeight;
    }

    public void setBarHeight(float f)
    {
        barHeight = f;
    }

    public int getTextAlignment()
    {
        return textAlignment;
    }

    public void setTextAlignment(int i)
    {
        textAlignment = i;
    }

    public boolean isGenerateChecksum()
    {
        return generateChecksum;
    }

    public void setGenerateChecksum(boolean flag)
    {
        generateChecksum = flag;
    }

    public boolean isChecksumText()
    {
        return checksumText;
    }

    public void setChecksumText(boolean flag)
    {
        checksumText = flag;
    }

    public boolean isStartStopText()
    {
        return startStopText;
    }

    public void setStartStopText(boolean flag)
    {
        startStopText = flag;
    }

    public boolean isExtended()
    {
        return extended;
    }

    public void setExtended(boolean flag)
    {
        extended = flag;
    }

    public String getCode()
    {
        return code;
    }

    public void setCode(String s)
    {
        code = s;
    }

    public boolean isGuardBars()
    {
        return guardBars;
    }

    public void setGuardBars(boolean flag)
    {
        guardBars = flag;
    }

    public int getCodeType()
    {
        return codeType;
    }

    public void setCodeType(int i)
    {
        codeType = i;
    }

    public abstract Rectangle getBarcodeSize();

    public abstract Rectangle placeBarcode(PdfContentByte pdfcontentbyte, Color color, Color color1);

    public PdfTemplate createTemplateWithBarcode(PdfContentByte pdfcontentbyte, Color color, Color color1)
    {
        PdfTemplate pdftemplate = pdfcontentbyte.createTemplate(0.0F, 0.0F);
        Rectangle rectangle = placeBarcode(pdftemplate, color, color1);
        pdftemplate.setBoundingBox(rectangle);
        return pdftemplate;
    }

    public Image createImageWithBarcode(PdfContentByte pdfcontentbyte, Color color, Color color1)
    {
        try
        {
            return Image.getInstance(createTemplateWithBarcode(pdfcontentbyte, color, color1));
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public abstract java.awt.Image createAwtImage(Color color, Color color1);

    public float getInkSpreading()
    {
        return inkSpreading;
    }

    public void setInkSpreading(float f)
    {
        inkSpreading = f;
    }

    public String getAltText()
    {
        return altText;
    }

    public void setAltText(String s)
    {
        altText = s;
    }

    public static final int EAN13 = 1;
    public static final int EAN8 = 2;
    public static final int UPCA = 3;
    public static final int UPCE = 4;
    public static final int SUPP2 = 5;
    public static final int SUPP5 = 6;
    public static final int POSTNET = 7;
    public static final int PLANET = 8;
    public static final int CODE128 = 9;
    public static final int CODE128_UCC = 10;
    public static final int CODE128_RAW = 11;
    public static final int CODABAR = 12;
    protected float x;
    protected float n;
    protected BaseFont font;
    protected float size;
    protected float baseline;
    protected float barHeight;
    protected int textAlignment;
    protected boolean generateChecksum;
    protected boolean checksumText;
    protected boolean startStopText;
    protected boolean extended;
    protected String code;
    protected boolean guardBars;
    protected int codeType;
    protected float inkSpreading;
    protected String altText;
}
