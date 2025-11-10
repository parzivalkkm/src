// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.awt.Color;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfArray, PdfNumber

class PdfColor extends PdfArray
{

    PdfColor(int i, int j, int k)
    {
        super(new PdfNumber((double)(i & 0xff) / 255D));
        add(new PdfNumber((double)(j & 0xff) / 255D));
        add(new PdfNumber((double)(k & 0xff) / 255D));
    }

    PdfColor(Color color)
    {
        this(color.getRed(), color.getGreen(), color.getBlue());
    }
}
