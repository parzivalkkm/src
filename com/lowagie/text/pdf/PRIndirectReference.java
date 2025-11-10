// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfIndirectReference, PdfObject, PdfWriter, PdfEncodings, 
//            PdfReader

public class PRIndirectReference extends PdfIndirectReference
{

    PRIndirectReference(PdfReader pdfreader, int i, int j)
    {
        type = 10;
        number = i;
        generation = j;
        reader = pdfreader;
    }

    PRIndirectReference(PdfReader pdfreader, int i)
    {
        this(pdfreader, i, 0);
    }

    public void toPdf(PdfWriter pdfwriter, OutputStream outputstream)
        throws IOException
    {
        int i = pdfwriter.getNewObjectNumber(reader, number, generation);
        outputstream.write(PdfEncodings.convertToBytes(i + " 0 R", null));
    }

    public PdfReader getReader()
    {
        return reader;
    }

    public void setNumber(int i, int j)
    {
        number = i;
        generation = j;
        hardReference = null;
        reffedObj = null;
    }

    public PdfObject getDirectObject()
    {
        PdfObject pdfobject = getInternalObject();
        if(pdfobject == null)
        {
            pdfobject = reader.getPdfObject(number);
            if(reader.isPartial())
            {
                reffedObj = new WeakReference(pdfobject);
                reader.releaseLastXrefPartial();
                hardReference = null;
            } else
            {
                reffedObj = null;
                hardReference = pdfobject;
            }
        }
        return pdfobject;
    }

    private PdfObject getInternalObject()
    {
        if(hardReference == null && (reffedObj == null || reffedObj.get() == null))
            return null;
        else
            return hardReference == null ? (PdfObject)reffedObj.get() : hardReference;
    }

    public void setDirectObject(PdfObject pdfobject)
    {
    }

    protected PdfReader reader;
    protected PdfObject hardReference;
}
