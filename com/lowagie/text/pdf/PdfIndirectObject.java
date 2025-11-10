// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocWriter;
import java.io.IOException;
import java.io.OutputStream;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfIndirectReference, PdfWriter, PdfEncryption, PdfObject

public class PdfIndirectObject
{

    PdfIndirectObject(int i, PdfObject pdfobject, PdfWriter pdfwriter)
    {
        this(i, 0, pdfobject, pdfwriter);
    }

    PdfIndirectObject(PdfIndirectReference pdfindirectreference, PdfObject pdfobject, PdfWriter pdfwriter)
    {
        this(pdfindirectreference.getNumber(), pdfindirectreference.getGeneration(), pdfobject, pdfwriter);
    }

    PdfIndirectObject(int i, int j, PdfObject pdfobject, PdfWriter pdfwriter)
    {
        generation = 0;
        writer = pdfwriter;
        number = i;
        generation = j;
        object = pdfobject;
        PdfEncryption pdfencryption = null;
        if(pdfwriter != null)
            pdfencryption = pdfwriter.getEncryption();
        if(pdfencryption != null)
            pdfencryption.setHashKey(i, j);
    }

    public PdfIndirectReference getIndirectReference()
    {
        PdfIndirectReference pdfindirectreference = object.getIndRef();
        if(pdfindirectreference == null)
            object.setIndRef(new PdfIndirectReference(object.type(), number, generation));
        return object.getIndRef();
    }

    void writeTo(OutputStream outputstream)
        throws IOException
    {
        outputstream.write(DocWriter.getISOBytes(String.valueOf(number)));
        outputstream.write(32);
        outputstream.write(DocWriter.getISOBytes(String.valueOf(generation)));
        outputstream.write(STARTOBJ);
        object.toPdf(writer, outputstream);
        outputstream.write(ENDOBJ);
    }

    protected int number;
    protected int generation;
    static final byte STARTOBJ[];
    static final byte ENDOBJ[];
    static final int SIZEOBJ;
    PdfObject object;
    PdfWriter writer;

    static 
    {
        STARTOBJ = DocWriter.getISOBytes(" obj\n");
        ENDOBJ = DocWriter.getISOBytes("\nendobj\n");
        SIZEOBJ = STARTOBJ.length + ENDOBJ.length;
    }
}
