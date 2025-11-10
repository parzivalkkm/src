// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.*;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfStream, PdfArray, PdfDictionary, PdfNull, 
//            PdfNumber, OutputStreamCounter, PdfName, PdfWriter, 
//            PdfObject, PdfEncryption, OutputStreamEncryption

public class PdfEFStream extends PdfStream
{

    public PdfEFStream(InputStream inputstream, PdfWriter pdfwriter)
    {
        super(inputstream, pdfwriter);
    }

    public PdfEFStream(byte abyte0[])
    {
        super(abyte0);
    }

    public void toPdf(PdfWriter pdfwriter, OutputStream outputstream)
        throws IOException
    {
        if(inputStream != null && compressed)
            put(PdfName.FILTER, PdfName.FLATEDECODE);
        PdfEncryption pdfencryption = null;
        if(pdfwriter != null)
            pdfencryption = pdfwriter.getEncryption();
        if(pdfencryption != null)
        {
            PdfObject pdfobject = get(PdfName.FILTER);
            if(pdfobject != null)
                if(PdfName.CRYPT.equals(pdfobject))
                    pdfencryption = null;
                else
                if(pdfobject.isArray())
                {
                    PdfArray pdfarray1 = (PdfArray)pdfobject;
                    if(!pdfarray1.isEmpty() && PdfName.CRYPT.equals(pdfarray1.getPdfObject(0)))
                        pdfencryption = null;
                }
        }
        if(pdfencryption != null && pdfencryption.isEmbeddedFilesOnly())
        {
            PdfArray pdfarray = new PdfArray();
            PdfArray pdfarray2 = new PdfArray();
            PdfDictionary pdfdictionary = new PdfDictionary();
            pdfdictionary.put(PdfName.NAME, PdfName.STDCF);
            pdfarray.add(PdfName.CRYPT);
            pdfarray2.add(pdfdictionary);
            if(compressed)
            {
                pdfarray.add(PdfName.FLATEDECODE);
                pdfarray2.add(new PdfNull());
            }
            put(PdfName.FILTER, pdfarray);
            put(PdfName.DECODEPARMS, pdfarray2);
        }
        PdfObject pdfobject1 = get(PdfName.LENGTH);
        if(pdfencryption != null && pdfobject1 != null && pdfobject1.isNumber())
        {
            int i = ((PdfNumber)pdfobject1).intValue();
            put(PdfName.LENGTH, new PdfNumber(pdfencryption.calculateStreamSize(i)));
            superToPdf(pdfwriter, outputstream);
            put(PdfName.LENGTH, pdfobject1);
        } else
        {
            superToPdf(pdfwriter, outputstream);
        }
        outputstream.write(STARTSTREAM);
        if(inputStream != null)
        {
            rawLength = 0;
            DeflaterOutputStream deflateroutputstream = null;
            OutputStreamCounter outputstreamcounter = new OutputStreamCounter(outputstream);
            OutputStreamEncryption outputstreamencryption = null;
            Object obj = outputstreamcounter;
            if(pdfencryption != null)
                obj = outputstreamencryption = pdfencryption.getEncryptionStream(((OutputStream) (obj)));
            Deflater deflater = null;
            if(compressed)
            {
                deflater = new Deflater(compressionLevel);
                obj = deflateroutputstream = new DeflaterOutputStream(((OutputStream) (obj)), deflater, 32768);
            }
            byte abyte1[] = new byte[4192];
            do
            {
                int j = inputStream.read(abyte1);
                if(j <= 0)
                    break;
                ((OutputStream) (obj)).write(abyte1, 0, j);
                rawLength += j;
            } while(true);
            if(deflateroutputstream != null)
            {
                deflateroutputstream.finish();
                deflater.end();
            }
            if(outputstreamencryption != null)
                outputstreamencryption.finish();
            inputStreamLength = outputstreamcounter.getCounter();
        } else
        if(pdfencryption == null)
        {
            if(streamBytes != null)
                streamBytes.writeTo(outputstream);
            else
                outputstream.write(bytes);
        } else
        {
            byte abyte0[];
            if(streamBytes != null)
                abyte0 = pdfencryption.encryptByteArray(streamBytes.toByteArray());
            else
                abyte0 = pdfencryption.encryptByteArray(bytes);
            outputstream.write(abyte0);
        }
        outputstream.write(ENDSTREAM);
    }
}
