// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfStream, BadPdfFormatException, PdfNumber, PdfContentByte, 
//            PdfWriter, ByteBuffer, PdfName

class PdfContents extends PdfStream
{

    PdfContents(PdfContentByte pdfcontentbyte, PdfContentByte pdfcontentbyte1, PdfContentByte pdfcontentbyte2, PdfContentByte pdfcontentbyte3, Rectangle rectangle)
        throws BadPdfFormatException
    {
        try
        {
            Object obj = null;
            Deflater deflater = null;
            streamBytes = new ByteArrayOutputStream();
            if(Document.compress)
            {
                compressed = true;
                compressionLevel = pdfcontentbyte2.getPdfWriter().getCompressionLevel();
                deflater = new Deflater(compressionLevel);
                obj = new DeflaterOutputStream(streamBytes, deflater);
            } else
            {
                obj = streamBytes;
            }
            int i = rectangle.getRotation();
            switch(i)
            {
            case 90: // 'Z'
                ((OutputStream) (obj)).write(ROTATE90);
                ((OutputStream) (obj)).write(DocWriter.getISOBytes(ByteBuffer.formatDouble(rectangle.getTop())));
                ((OutputStream) (obj)).write(32);
                ((OutputStream) (obj)).write(48);
                ((OutputStream) (obj)).write(ROTATEFINAL);
                break;

            case 180: 
                ((OutputStream) (obj)).write(ROTATE180);
                ((OutputStream) (obj)).write(DocWriter.getISOBytes(ByteBuffer.formatDouble(rectangle.getRight())));
                ((OutputStream) (obj)).write(32);
                ((OutputStream) (obj)).write(DocWriter.getISOBytes(ByteBuffer.formatDouble(rectangle.getTop())));
                ((OutputStream) (obj)).write(ROTATEFINAL);
                break;

            case 270: 
                ((OutputStream) (obj)).write(ROTATE270);
                ((OutputStream) (obj)).write(48);
                ((OutputStream) (obj)).write(32);
                ((OutputStream) (obj)).write(DocWriter.getISOBytes(ByteBuffer.formatDouble(rectangle.getRight())));
                ((OutputStream) (obj)).write(ROTATEFINAL);
                break;
            }
            if(pdfcontentbyte.size() > 0)
            {
                ((OutputStream) (obj)).write(SAVESTATE);
                pdfcontentbyte.getInternalBuffer().writeTo(((OutputStream) (obj)));
                ((OutputStream) (obj)).write(RESTORESTATE);
            }
            if(pdfcontentbyte1.size() > 0)
            {
                ((OutputStream) (obj)).write(SAVESTATE);
                pdfcontentbyte1.getInternalBuffer().writeTo(((OutputStream) (obj)));
                ((OutputStream) (obj)).write(RESTORESTATE);
            }
            if(pdfcontentbyte2 != null)
            {
                ((OutputStream) (obj)).write(SAVESTATE);
                pdfcontentbyte2.getInternalBuffer().writeTo(((OutputStream) (obj)));
                ((OutputStream) (obj)).write(RESTORESTATE);
            }
            if(pdfcontentbyte3.size() > 0)
                pdfcontentbyte3.getInternalBuffer().writeTo(((OutputStream) (obj)));
            ((OutputStream) (obj)).close();
            if(deflater != null)
                deflater.end();
        }
        catch(Exception exception)
        {
            throw new BadPdfFormatException(exception.getMessage());
        }
        put(PdfName.LENGTH, new PdfNumber(streamBytes.size()));
        if(compressed)
            put(PdfName.FILTER, PdfName.FLATEDECODE);
    }

    static final byte SAVESTATE[] = DocWriter.getISOBytes("q\n");
    static final byte RESTORESTATE[] = DocWriter.getISOBytes("Q\n");
    static final byte ROTATE90[] = DocWriter.getISOBytes("0 1 -1 0 ");
    static final byte ROTATE180[] = DocWriter.getISOBytes("-1 0 0 -1 ");
    static final byte ROTATE270[] = DocWriter.getISOBytes("0 -1 1 0 ");
    static final byte ROTATEFINAL[] = DocWriter.getISOBytes(" cm\n");

}
