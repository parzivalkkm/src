// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import java.io.IOException;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfStream, PdfNumber, PdfArray, PdfDictionary, 
//            PdfWriter, PdfIndirectObject, PdfName, PdfIndirectReference

public class PdfFunction
{

    protected PdfFunction(PdfWriter pdfwriter)
    {
        writer = pdfwriter;
    }

    PdfIndirectReference getReference()
    {
        try
        {
            if(reference == null)
                reference = writer.addToBody(dictionary).getIndirectReference();
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
        return reference;
    }

    public static PdfFunction type0(PdfWriter pdfwriter, float af[], float af1[], int ai[], int i, int j, float af2[], float af3[], 
            byte abyte0[])
    {
        PdfFunction pdffunction = new PdfFunction(pdfwriter);
        pdffunction.dictionary = new PdfStream(abyte0);
        ((PdfStream)pdffunction.dictionary).flateCompress(pdfwriter.getCompressionLevel());
        pdffunction.dictionary.put(PdfName.FUNCTIONTYPE, new PdfNumber(0));
        pdffunction.dictionary.put(PdfName.DOMAIN, new PdfArray(af));
        pdffunction.dictionary.put(PdfName.RANGE, new PdfArray(af1));
        pdffunction.dictionary.put(PdfName.SIZE, new PdfArray(ai));
        pdffunction.dictionary.put(PdfName.BITSPERSAMPLE, new PdfNumber(i));
        if(j != 1)
            pdffunction.dictionary.put(PdfName.ORDER, new PdfNumber(j));
        if(af2 != null)
            pdffunction.dictionary.put(PdfName.ENCODE, new PdfArray(af2));
        if(af3 != null)
            pdffunction.dictionary.put(PdfName.DECODE, new PdfArray(af3));
        return pdffunction;
    }

    public static PdfFunction type2(PdfWriter pdfwriter, float af[], float af1[], float af2[], float af3[], float f)
    {
        PdfFunction pdffunction = new PdfFunction(pdfwriter);
        pdffunction.dictionary = new PdfDictionary();
        pdffunction.dictionary.put(PdfName.FUNCTIONTYPE, new PdfNumber(2));
        pdffunction.dictionary.put(PdfName.DOMAIN, new PdfArray(af));
        if(af1 != null)
            pdffunction.dictionary.put(PdfName.RANGE, new PdfArray(af1));
        if(af2 != null)
            pdffunction.dictionary.put(PdfName.C0, new PdfArray(af2));
        if(af3 != null)
            pdffunction.dictionary.put(PdfName.C1, new PdfArray(af3));
        pdffunction.dictionary.put(PdfName.N, new PdfNumber(f));
        return pdffunction;
    }

    public static PdfFunction type3(PdfWriter pdfwriter, float af[], float af1[], PdfFunction apdffunction[], float af2[], float af3[])
    {
        PdfFunction pdffunction = new PdfFunction(pdfwriter);
        pdffunction.dictionary = new PdfDictionary();
        pdffunction.dictionary.put(PdfName.FUNCTIONTYPE, new PdfNumber(3));
        pdffunction.dictionary.put(PdfName.DOMAIN, new PdfArray(af));
        if(af1 != null)
            pdffunction.dictionary.put(PdfName.RANGE, new PdfArray(af1));
        PdfArray pdfarray = new PdfArray();
        for(int i = 0; i < apdffunction.length; i++)
            pdfarray.add(apdffunction[i].getReference());

        pdffunction.dictionary.put(PdfName.FUNCTIONS, pdfarray);
        pdffunction.dictionary.put(PdfName.BOUNDS, new PdfArray(af2));
        pdffunction.dictionary.put(PdfName.ENCODE, new PdfArray(af3));
        return pdffunction;
    }

    public static PdfFunction type4(PdfWriter pdfwriter, float af[], float af1[], String s)
    {
        byte abyte0[] = new byte[s.length()];
        for(int i = 0; i < abyte0.length; i++)
            abyte0[i] = (byte)s.charAt(i);

        PdfFunction pdffunction = new PdfFunction(pdfwriter);
        pdffunction.dictionary = new PdfStream(abyte0);
        ((PdfStream)pdffunction.dictionary).flateCompress(pdfwriter.getCompressionLevel());
        pdffunction.dictionary.put(PdfName.FUNCTIONTYPE, new PdfNumber(4));
        pdffunction.dictionary.put(PdfName.DOMAIN, new PdfArray(af));
        pdffunction.dictionary.put(PdfName.RANGE, new PdfArray(af1));
        return pdffunction;
    }

    protected PdfWriter writer;
    protected PdfIndirectReference reference;
    protected PdfDictionary dictionary;
}
