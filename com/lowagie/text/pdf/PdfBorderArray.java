// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            PdfArray, PdfNumber, PdfDashPattern

public class PdfBorderArray extends PdfArray
{

    public PdfBorderArray(float f, float f1, float f2)
    {
        this(f, f1, f2, null);
    }

    public PdfBorderArray(float f, float f1, float f2, PdfDashPattern pdfdashpattern)
    {
        super(new PdfNumber(f));
        add(new PdfNumber(f1));
        add(new PdfNumber(f2));
        if(pdfdashpattern != null)
            add(pdfdashpattern);
    }
}
