// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.Image;
import java.io.*;
import java.net.URL;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfStream, PdfName, PdfNumber, PdfLiteral, 
//            PdfDictionary, BadPdfFormatException, PdfOCG, PdfBoolean, 
//            PdfIndirectReference

public class PdfImage extends PdfStream
{

    public PdfImage(Image image, String s, PdfIndirectReference pdfindirectreference)
        throws BadPdfFormatException
    {
        name = null;
        name = new PdfName(s);
        put(PdfName.TYPE, PdfName.XOBJECT);
        put(PdfName.SUBTYPE, PdfName.IMAGE);
        put(PdfName.WIDTH, new PdfNumber(image.getWidth()));
        put(PdfName.HEIGHT, new PdfNumber(image.getHeight()));
        if(image.getLayer() != null)
            put(PdfName.OC, image.getLayer().getRef());
        if(image.isMask() && (image.getBpc() == 1 || image.getBpc() > 255))
            put(PdfName.IMAGEMASK, PdfBoolean.PDFTRUE);
        if(pdfindirectreference != null)
            if(image.isSmask())
                put(PdfName.SMASK, pdfindirectreference);
            else
                put(PdfName.MASK, pdfindirectreference);
        if(image.isMask() && image.isInverted())
            put(PdfName.DECODE, new PdfLiteral("[1 0]"));
        if(image.isInterpolation())
            put(PdfName.INTERPOLATE, PdfBoolean.PDFTRUE);
        Object obj = null;
        String s1;
        try
        {
            if(image.isImgRaw())
            {
                int i = image.getColorspace();
                int ai[] = image.getTransparency();
                if(ai != null && !image.isMask() && pdfindirectreference == null)
                {
                    String s2 = "[";
                    for(int k = 0; k < ai.length; k++)
                        s2 = s2 + ai[k] + " ";

                    s2 = s2 + "]";
                    put(PdfName.MASK, new PdfLiteral(s2));
                }
                bytes = image.getRawData();
                put(PdfName.LENGTH, new PdfNumber(bytes.length));
                int j = image.getBpc();
                if(j > 255)
                {
                    if(!image.isMask())
                        put(PdfName.COLORSPACE, PdfName.DEVICEGRAY);
                    put(PdfName.BITSPERCOMPONENT, new PdfNumber(1));
                    put(PdfName.FILTER, PdfName.CCITTFAXDECODE);
                    int l = j - 257;
                    PdfDictionary pdfdictionary1 = new PdfDictionary();
                    if(l != 0)
                        pdfdictionary1.put(PdfName.K, new PdfNumber(l));
                    if((i & 1) != 0)
                        pdfdictionary1.put(PdfName.BLACKIS1, PdfBoolean.PDFTRUE);
                    if((i & 2) != 0)
                        pdfdictionary1.put(PdfName.ENCODEDBYTEALIGN, PdfBoolean.PDFTRUE);
                    if((i & 4) != 0)
                        pdfdictionary1.put(PdfName.ENDOFLINE, PdfBoolean.PDFTRUE);
                    if((i & 8) != 0)
                        pdfdictionary1.put(PdfName.ENDOFBLOCK, PdfBoolean.PDFFALSE);
                    pdfdictionary1.put(PdfName.COLUMNS, new PdfNumber(image.getWidth()));
                    pdfdictionary1.put(PdfName.ROWS, new PdfNumber(image.getHeight()));
                    put(PdfName.DECODEPARMS, pdfdictionary1);
                } else
                {
                    switch(i)
                    {
                    case 1: // '\001'
                        put(PdfName.COLORSPACE, PdfName.DEVICEGRAY);
                        if(image.isInverted())
                            put(PdfName.DECODE, new PdfLiteral("[1 0]"));
                        break;

                    case 3: // '\003'
                        put(PdfName.COLORSPACE, PdfName.DEVICERGB);
                        if(image.isInverted())
                            put(PdfName.DECODE, new PdfLiteral("[1 0 1 0 1 0]"));
                        break;

                    case 2: // '\002'
                    case 4: // '\004'
                    default:
                        put(PdfName.COLORSPACE, PdfName.DEVICECMYK);
                        if(image.isInverted())
                            put(PdfName.DECODE, new PdfLiteral("[1 0 1 0 1 0 1 0]"));
                        break;
                    }
                    PdfDictionary pdfdictionary = image.getAdditional();
                    if(pdfdictionary != null)
                        putAll(pdfdictionary);
                    if(image.isMask() && (image.getBpc() == 1 || image.getBpc() > 8))
                        remove(PdfName.COLORSPACE);
                    put(PdfName.BITSPERCOMPONENT, new PdfNumber(image.getBpc()));
                    if(image.isDeflated())
                        put(PdfName.FILTER, PdfName.FLATEDECODE);
                    else
                        flateCompress(image.getCompressionLevel());
                }
                return;
            }
        }
        catch(IOException ioexception)
        {
            throw new BadPdfFormatException(ioexception.getMessage());
        }
        finally
        {
            if(obj != null)
                try
                {
                    ((InputStream) (obj)).close();
                }
                catch(Exception exception1) { }
        }
        if(image.getRawData() == null)
        {
            obj = image.getUrl().openStream();
            s1 = image.getUrl().toString();
        } else
        {
            obj = new ByteArrayInputStream(image.getRawData());
            s1 = "Byte array";
        }
        image.type();
        JVM INSTR tableswitch 32 36: default 1341
    //                   32 904
    //                   33 1081
    //                   34 1341
    //                   35 1341
    //                   36 1244;
           goto _L1 _L2 _L3 _L1 _L1 _L4
_L2:
        put(PdfName.FILTER, PdfName.DCTDECODE);
        switch(image.getColorspace())
        {
        case 1: // '\001'
            put(PdfName.COLORSPACE, PdfName.DEVICEGRAY);
            break;

        case 3: // '\003'
            put(PdfName.COLORSPACE, PdfName.DEVICERGB);
            break;

        default:
            put(PdfName.COLORSPACE, PdfName.DEVICECMYK);
            if(image.isInverted())
                put(PdfName.DECODE, new PdfLiteral("[1 0 1 0 1 0 1 0]"));
            break;
        }
        put(PdfName.BITSPERCOMPONENT, new PdfNumber(8));
        if(image.getRawData() != null)
        {
            bytes = image.getRawData();
            put(PdfName.LENGTH, new PdfNumber(bytes.length));
            return;
        }
        streamBytes = new ByteArrayOutputStream();
        transferBytes(((InputStream) (obj)), streamBytes, -1);
        break MISSING_BLOCK_LABEL_1369;
_L3:
        put(PdfName.FILTER, PdfName.JPXDECODE);
        if(image.getColorspace() > 0)
        {
            switch(image.getColorspace())
            {
            case 1: // '\001'
                put(PdfName.COLORSPACE, PdfName.DEVICEGRAY);
                break;

            case 3: // '\003'
                put(PdfName.COLORSPACE, PdfName.DEVICERGB);
                break;

            default:
                put(PdfName.COLORSPACE, PdfName.DEVICECMYK);
                break;
            }
            put(PdfName.BITSPERCOMPONENT, new PdfNumber(image.getBpc()));
        }
        if(image.getRawData() != null)
        {
            bytes = image.getRawData();
            put(PdfName.LENGTH, new PdfNumber(bytes.length));
            return;
        }
        streamBytes = new ByteArrayOutputStream();
        transferBytes(((InputStream) (obj)), streamBytes, -1);
        break MISSING_BLOCK_LABEL_1369;
_L4:
        put(PdfName.FILTER, PdfName.JBIG2DECODE);
        put(PdfName.COLORSPACE, PdfName.DEVICEGRAY);
        put(PdfName.BITSPERCOMPONENT, new PdfNumber(1));
        if(image.getRawData() != null)
        {
            bytes = image.getRawData();
            put(PdfName.LENGTH, new PdfNumber(bytes.length));
            return;
        }
        streamBytes = new ByteArrayOutputStream();
        transferBytes(((InputStream) (obj)), streamBytes, -1);
        break MISSING_BLOCK_LABEL_1369;
_L1:
        throw new BadPdfFormatException(s1 + " is an unknown Image format.");
        put(PdfName.LENGTH, new PdfNumber(streamBytes.size()));
    }

    public PdfName name()
    {
        return name;
    }

    static void transferBytes(InputStream inputstream, OutputStream outputstream, int i)
        throws IOException
    {
        byte abyte0[] = new byte[4096];
        if(i < 0)
            i = 0x7ffffff;
        int j;
        for(; i != 0; i -= j)
        {
            j = inputstream.read(abyte0, 0, Math.min(i, 4096));
            if(j < 0)
                return;
            outputstream.write(abyte0, 0, j);
        }

    }

    protected void importAll(PdfImage pdfimage)
    {
        name = pdfimage.name;
        compressed = pdfimage.compressed;
        compressionLevel = pdfimage.compressionLevel;
        streamBytes = pdfimage.streamBytes;
        bytes = pdfimage.bytes;
        hashMap = pdfimage.hashMap;
    }

    static final int TRANSFERSIZE = 4096;
    protected PdfName name;
}
