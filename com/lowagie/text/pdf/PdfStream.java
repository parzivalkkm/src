// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import java.io.*;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfNumber, PdfArray, OutputStreamCounter, 
//            PdfName, PdfWriter, PdfReader, PdfObject, 
//            PdfEncryption, OutputStreamEncryption, PdfIndirectReference

public class PdfStream extends PdfDictionary
{

    public PdfStream(byte abyte0[])
    {
        compressed = false;
        compressionLevel = 0;
        streamBytes = null;
        inputStreamLength = -1;
        type = 7;
        bytes = abyte0;
        rawLength = abyte0.length;
        put(PdfName.LENGTH, new PdfNumber(abyte0.length));
    }

    public PdfStream(InputStream inputstream, PdfWriter pdfwriter)
    {
        compressed = false;
        compressionLevel = 0;
        streamBytes = null;
        inputStreamLength = -1;
        type = 7;
        inputStream = inputstream;
        writer = pdfwriter;
        ref = pdfwriter.getPdfIndirectReference();
        put(PdfName.LENGTH, ref);
    }

    protected PdfStream()
    {
        compressed = false;
        compressionLevel = 0;
        streamBytes = null;
        inputStreamLength = -1;
        type = 7;
    }

    public void writeLength()
        throws IOException
    {
        if(inputStream == null)
            throw new UnsupportedOperationException("writeLength() can only be called in a contructed PdfStream(InputStream,PdfWriter).");
        if(inputStreamLength == -1)
        {
            throw new IOException("writeLength() can only be called after output of the stream body.");
        } else
        {
            writer.addToBody(new PdfNumber(inputStreamLength), ref, false);
            return;
        }
    }

    public int getRawLength()
    {
        return rawLength;
    }

    public void flateCompress()
    {
        flateCompress(-1);
    }

    public void flateCompress(int i)
    {
        if(!Document.compress)
            return;
        if(compressed)
            return;
        compressionLevel = i;
        if(inputStream != null)
        {
            compressed = true;
            return;
        }
        PdfObject pdfobject = PdfReader.getPdfObject(get(PdfName.FILTER));
        if(pdfobject != null)
            if(pdfobject.isName())
            {
                if(PdfName.FLATEDECODE.equals(pdfobject))
                    return;
            } else
            if(pdfobject.isArray())
            {
                if(((PdfArray)pdfobject).contains(PdfName.FLATEDECODE))
                    return;
            } else
            {
                throw new RuntimeException("Stream could not be compressed: filter is not a name or array.");
            }
        try
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            Deflater deflater = new Deflater(i);
            DeflaterOutputStream deflateroutputstream = new DeflaterOutputStream(bytearrayoutputstream, deflater);
            if(streamBytes != null)
                streamBytes.writeTo(deflateroutputstream);
            else
                deflateroutputstream.write(bytes);
            deflateroutputstream.close();
            deflater.end();
            streamBytes = bytearrayoutputstream;
            bytes = null;
            put(PdfName.LENGTH, new PdfNumber(streamBytes.size()));
            if(pdfobject == null)
            {
                put(PdfName.FILTER, PdfName.FLATEDECODE);
            } else
            {
                PdfArray pdfarray = new PdfArray(pdfobject);
                pdfarray.add(PdfName.FLATEDECODE);
                put(PdfName.FILTER, pdfarray);
            }
            compressed = true;
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    protected void superToPdf(PdfWriter pdfwriter, OutputStream outputstream)
        throws IOException
    {
        super.toPdf(pdfwriter, outputstream);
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
                    PdfArray pdfarray = (PdfArray)pdfobject;
                    if(!pdfarray.isEmpty() && PdfName.CRYPT.equals(pdfarray.getPdfObject(0)))
                        pdfencryption = null;
                }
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
            if(pdfencryption != null && !pdfencryption.isEmbeddedFilesOnly())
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
        if(pdfencryption != null && !pdfencryption.isEmbeddedFilesOnly())
        {
            byte abyte0[];
            if(streamBytes != null)
                abyte0 = pdfencryption.encryptByteArray(streamBytes.toByteArray());
            else
                abyte0 = pdfencryption.encryptByteArray(bytes);
            outputstream.write(abyte0);
        } else
        if(streamBytes != null)
            streamBytes.writeTo(outputstream);
        else
            outputstream.write(bytes);
        outputstream.write(ENDSTREAM);
    }

    public void writeContent(OutputStream outputstream)
        throws IOException
    {
        if(streamBytes != null)
            streamBytes.writeTo(outputstream);
        else
        if(bytes != null)
            outputstream.write(bytes);
    }

    public String toString()
    {
        if(get(PdfName.TYPE) == null)
            return "Stream";
        else
            return "Stream of type: " + get(PdfName.TYPE);
    }

    public static final int DEFAULT_COMPRESSION = -1;
    public static final int NO_COMPRESSION = 0;
    public static final int BEST_SPEED = 1;
    public static final int BEST_COMPRESSION = 9;
    protected boolean compressed;
    protected int compressionLevel;
    protected ByteArrayOutputStream streamBytes;
    protected InputStream inputStream;
    protected PdfIndirectReference ref;
    protected int inputStreamLength;
    protected PdfWriter writer;
    protected int rawLength;
    static final byte STARTSTREAM[];
    static final byte ENDSTREAM[];
    static final int SIZESTREAM;

    static 
    {
        STARTSTREAM = DocWriter.getISOBytes("stream\n");
        ENDSTREAM = DocWriter.getISOBytes("\nendstream");
        SIZESTREAM = STARTSTREAM.length + ENDSTREAM.length;
    }
}
