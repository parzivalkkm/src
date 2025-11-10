// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            PdfIndirectReference

interface PdfPageElement
{

    public abstract void setParent(PdfIndirectReference pdfindirectreference);

    public abstract boolean isParent();
}
