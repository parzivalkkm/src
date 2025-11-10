// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.collection;

import com.lowagie.text.pdf.*;
import java.util.Calendar;

// Referenced classes of package com.lowagie.text.pdf.collection:
//            PdfCollectionField, PdfCollectionSchema

public class PdfCollectionItem extends PdfDictionary
{

    public PdfCollectionItem(PdfCollectionSchema pdfcollectionschema)
    {
        super(PdfName.COLLECTIONITEM);
        schema = pdfcollectionschema;
    }

    public void addItem(String s, String s1)
    {
        PdfName pdfname = new PdfName(s);
        PdfCollectionField pdfcollectionfield = (PdfCollectionField)schema.get(pdfname);
        put(pdfname, pdfcollectionfield.getValue(s1));
    }

    public void addItem(String s, PdfString pdfstring)
    {
        PdfName pdfname = new PdfName(s);
        PdfCollectionField pdfcollectionfield = (PdfCollectionField)schema.get(pdfname);
        if(pdfcollectionfield.fieldType == 0)
            put(pdfname, pdfstring);
    }

    public void addItem(String s, PdfDate pdfdate)
    {
        PdfName pdfname = new PdfName(s);
        PdfCollectionField pdfcollectionfield = (PdfCollectionField)schema.get(pdfname);
        if(pdfcollectionfield.fieldType == 1)
            put(pdfname, pdfdate);
    }

    public void addItem(String s, PdfNumber pdfnumber)
    {
        PdfName pdfname = new PdfName(s);
        PdfCollectionField pdfcollectionfield = (PdfCollectionField)schema.get(pdfname);
        if(pdfcollectionfield.fieldType == 2)
            put(pdfname, pdfnumber);
    }

    public void addItem(String s, Calendar calendar)
    {
        addItem(s, new PdfDate(calendar));
    }

    public void addItem(String s, int i)
    {
        addItem(s, new PdfNumber(i));
    }

    public void addItem(String s, float f)
    {
        addItem(s, new PdfNumber(f));
    }

    public void addItem(String s, double d)
    {
        addItem(s, new PdfNumber(d));
    }

    public void setPrefix(String s, String s1)
    {
        PdfName pdfname = new PdfName(s);
        com.lowagie.text.pdf.PdfObject pdfobject = get(pdfname);
        if(pdfobject == null)
        {
            throw new IllegalArgumentException("You must set a value before adding a prefix.");
        } else
        {
            PdfDictionary pdfdictionary = new PdfDictionary(PdfName.COLLECTIONSUBITEM);
            pdfdictionary.put(PdfName.D, pdfobject);
            pdfdictionary.put(PdfName.P, new PdfString(s1, "UnicodeBig"));
            put(pdfname, pdfdictionary);
            return;
        }
    }

    PdfCollectionSchema schema;
}
