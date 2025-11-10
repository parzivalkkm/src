// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.collection;

import com.lowagie.text.pdf.PdfDictionary;
import com.lowagie.text.pdf.PdfName;

// Referenced classes of package com.lowagie.text.pdf.collection:
//            PdfCollectionField

public class PdfCollectionSchema extends PdfDictionary
{

    public PdfCollectionSchema()
    {
        super(PdfName.COLLECTIONSCHEMA);
    }

    public void addField(String s, PdfCollectionField pdfcollectionfield)
    {
        put(new PdfName(s), pdfcollectionfield);
    }
}
