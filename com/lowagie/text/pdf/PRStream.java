// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.Document;
import com.lowagie.text.ExceptionConverter;
import java.io.*;
import java.util.HashMap;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfStream, PdfNumber, PdfName, PdfReader, 
//            PdfWriter, PdfEncryption, PdfDictionary

public class PRStream extends PdfStream
{

    public PRStream(PRStream prstream, PdfDictionary pdfdictionary)
    {
        objNum = 0;
        objGen = 0;
        reader = prstream.reader;
        offset = prstream.offset;
        length = prstream.length;
        compressed = prstream.compressed;
        compressionLevel = prstream.compressionLevel;
        streamBytes = prstream.streamBytes;
        bytes = prstream.bytes;
        objNum = prstream.objNum;
        objGen = prstream.objGen;
        if(pdfdictionary != null)
            putAll(pdfdictionary);
        else
            hashMap.putAll(prstream.hashMap);
    }

    public PRStream(PRStream prstream, PdfDictionary pdfdictionary, PdfReader pdfreader)
    {
        this(prstream, pdfdictionary);
        reader = pdfreader;
    }

    public PRStream(PdfReader pdfreader, int i)
    {
        objNum = 0;
        objGen = 0;
        reader = pdfreader;
        offset = i;
    }

    public PRStream(PdfReader pdfreader, byte abyte0[])
    {
        this(pdfreader, abyte0, -1);
    }

    public PRStream(PdfReader pdfreader, byte abyte0[], int i)
    {
        objNum = 0;
        objGen = 0;
        reader = pdfreader;
        offset = -1;
        if(Document.compress)
        {
            try
            {
                ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
                Deflater deflater = new Deflater(i);
                DeflaterOutputStream deflateroutputstream = new DeflaterOutputStream(bytearrayoutputstream, deflater);
                deflateroutputstream.write(abyte0);
                deflateroutputstream.close();
                deflater.end();
                bytes = bytearrayoutputstream.toByteArray();
            }
            catch(IOException ioexception)
            {
                throw new ExceptionConverter(ioexception);
            }
            put(PdfName.FILTER, PdfName.FLATEDECODE);
        } else
        {
            bytes = abyte0;
        }
        setLength(bytes.length);
    }

    public void setData(byte abyte0[], boolean flag)
    {
        setData(abyte0, flag, -1);
    }

    public void setData(byte abyte0[], boolean flag, int i)
    {
        remove(PdfName.FILTER);
        offset = -1;
        if(Document.compress && flag)
        {
            try
            {
                ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
                Deflater deflater = new Deflater(i);
                DeflaterOutputStream deflateroutputstream = new DeflaterOutputStream(bytearrayoutputstream, deflater);
                deflateroutputstream.write(abyte0);
                deflateroutputstream.close();
                deflater.end();
                bytes = bytearrayoutputstream.toByteArray();
                compressionLevel = i;
            }
            catch(IOException ioexception)
            {
                throw new ExceptionConverter(ioexception);
            }
            put(PdfName.FILTER, PdfName.FLATEDECODE);
        } else
        {
            bytes = abyte0;
        }
        setLength(bytes.length);
    }

    public void setData(byte abyte0[])
    {
        setData(abyte0, true);
    }

    public void setLength(int i)
    {
        length = i;
        put(PdfName.LENGTH, new PdfNumber(i));
    }

    public int getOffset()
    {
        return offset;
    }

    public int getLength()
    {
        return length;
    }

    public PdfReader getReader()
    {
        return reader;
    }

    public byte[] getBytes()
    {
        return bytes;
    }

    public void setObjNum(int i, int j)
    {
        objNum = i;
        objGen = j;
    }

    int getObjNum()
    {
        return objNum;
    }

    int getObjGen()
    {
        return objGen;
    }

    public void toPdf(PdfWriter pdfwriter, OutputStream outputstream)
        throws IOException
    {
        byte abyte0[] = PdfReader.getStreamBytesRaw(this);
        PdfEncryption pdfencryption = null;
        if(pdfwriter != null)
            pdfencryption = pdfwriter.getEncryption();
        PdfObject pdfobject = get(PdfName.LENGTH);
        int i = abyte0.length;
        if(pdfencryption != null)
            i = pdfencryption.calculateStreamSize(i);
        put(PdfName.LENGTH, new PdfNumber(i));
        superToPdf(pdfwriter, outputstream);
        put(PdfName.LENGTH, pdfobject);
        outputstream.write(STARTSTREAM);
        if(length > 0)
        {
            if(pdfencryption != null && !pdfencryption.isEmbeddedFilesOnly())
                abyte0 = pdfencryption.encryptByteArray(abyte0);
            outputstream.write(abyte0);
        }
        outputstream.write(ENDSTREAM);
    }

    protected PdfReader reader;
    protected int offset;
    protected int length;
    protected int objNum;
    protected int objGen;
}
