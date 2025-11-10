// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.collection;

import com.lowagie.text.pdf.*;

// Referenced classes of package com.lowagie.text.pdf.collection:
//            PdfCollectionSchema, PdfCollectionSort

public class PdfCollection extends PdfDictionary
{

    public PdfCollection(int i)
    {
        super(PdfName.COLLECTION);
        switch(i)
        {
        case 1: // '\001'
            put(PdfName.VIEW, PdfName.T);
            break;

        case 2: // '\002'
            put(PdfName.VIEW, PdfName.H);
            break;

        default:
            put(PdfName.VIEW, PdfName.D);
            break;
        }
    }

    public void setInitialDocument(String s)
    {
        put(PdfName.D, new PdfString(s, null));
    }

    public void setSchema(PdfCollectionSchema pdfcollectionschema)
    {
        put(PdfName.SCHEMA, pdfcollectionschema);
    }

    public PdfCollectionSchema getSchema()
    {
        return (PdfCollectionSchema)get(PdfName.SCHEMA);
    }

    public void setSort(PdfCollectionSort pdfcollectionsort)
    {
        put(PdfName.SORT, pdfcollectionsort);
    }

    public static final int DETAILS = 0;
    public static final int TILE = 1;
    public static final int HIDDEN = 2;
}
