// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.collection;

import com.lowagie.text.pdf.*;

public class PdfCollectionSort extends PdfDictionary
{

    public PdfCollectionSort(String s)
    {
        super(PdfName.COLLECTIONSORT);
        put(PdfName.S, new PdfName(s));
    }

    public PdfCollectionSort(String as[])
    {
        super(PdfName.COLLECTIONSORT);
        PdfArray pdfarray = new PdfArray();
        for(int i = 0; i < as.length; i++)
            pdfarray.add(new PdfName(as[i]));

        put(PdfName.S, pdfarray);
    }

    public void setSortOrder(boolean flag)
    {
        com.lowagie.text.pdf.PdfObject pdfobject = get(PdfName.S);
        if(pdfobject instanceof PdfName)
            put(PdfName.A, new PdfBoolean(flag));
        else
            throw new IllegalArgumentException("You have to define a boolean array for this collection sort dictionary.");
    }

    public void setSortOrder(boolean aflag[])
    {
        com.lowagie.text.pdf.PdfObject pdfobject = get(PdfName.S);
        if(pdfobject instanceof PdfArray)
        {
            if(((PdfArray)pdfobject).size() != aflag.length)
                throw new IllegalArgumentException("The number of booleans in this array doesn't correspond with the number of fields.");
            PdfArray pdfarray = new PdfArray();
            for(int i = 0; i < aflag.length; i++)
                pdfarray.add(new PdfBoolean(aflag[i]));

            put(PdfName.A, pdfarray);
        } else
        {
            throw new IllegalArgumentException("You need a single boolean for this collection sort dictionary.");
        }
    }
}
