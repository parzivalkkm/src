// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.lang.ref.WeakReference;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfObject

public class PdfIndirectReference extends PdfObject
{

    protected PdfIndirectReference()
    {
        super(0);
        generation = 0;
    }

    PdfIndirectReference(int i, int j, int k)
    {
        super(0, j + " " + k + " R");
        generation = 0;
        number = j;
        generation = k;
    }

    PdfIndirectReference(int i, int j)
    {
        this(i, j, 0);
    }

    public int getNumber()
    {
        return number;
    }

    public int getGeneration()
    {
        return generation;
    }

    public String toString()
    {
        return number + " " + generation + " R";
    }

    public void setDirectObject(PdfObject pdfobject)
    {
        reffedObj = new WeakReference(pdfobject);
    }

    public PdfObject getDirectObject()
    {
        if(reffedObj != null)
            return (PdfObject)reffedObj.get();
        else
            return null;
    }

    protected int number;
    protected int generation;
    protected WeakReference reffedObj;
}
