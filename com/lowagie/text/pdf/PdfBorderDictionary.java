// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfNumber, PdfName, PdfDashPattern

public class PdfBorderDictionary extends PdfDictionary
{

    public PdfBorderDictionary(float f, int i, PdfDashPattern pdfdashpattern)
    {
        put(PdfName.W, new PdfNumber(f));
        switch(i)
        {
        case 0: // '\0'
            put(PdfName.S, PdfName.S);
            break;

        case 1: // '\001'
            if(pdfdashpattern != null)
                put(PdfName.D, pdfdashpattern);
            put(PdfName.S, PdfName.D);
            break;

        case 2: // '\002'
            put(PdfName.S, PdfName.B);
            break;

        case 3: // '\003'
            put(PdfName.S, PdfName.I);
            break;

        case 4: // '\004'
            put(PdfName.S, PdfName.U);
            break;

        default:
            throw new IllegalArgumentException("Invalid border style.");
        }
    }

    public PdfBorderDictionary(float f, int i)
    {
        this(f, i, null);
    }

    public static final int STYLE_SOLID = 0;
    public static final int STYLE_DASHED = 1;
    public static final int STYLE_BEVELED = 2;
    public static final int STYLE_INSET = 3;
    public static final int STYLE_UNDERLINE = 4;
}
