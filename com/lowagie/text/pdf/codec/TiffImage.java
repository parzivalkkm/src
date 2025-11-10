// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.codec;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import java.awt.color.ICC_Profile;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.*;

// Referenced classes of package com.lowagie.text.pdf.codec:
//            TIFFDirectory, CCITTG4Encoder, TIFFFaxDecoder, TIFFLZWDecoder, 
//            TIFFField

public class TiffImage
{

    public TiffImage()
    {
    }

    public static int getNumberOfPages(RandomAccessFileOrArray randomaccessfileorarray)
    {
        try
        {
            return TIFFDirectory.getNumDirectories(randomaccessfileorarray);
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    static int getDpi(TIFFField tifffield, int i)
    {
        if(tifffield == null)
            return 0;
        long al[] = tifffield.getAsRational(0);
        float f = (float)al[0] / (float)al[1];
        int j = 0;
        switch(i)
        {
        case 1: // '\001'
        case 2: // '\002'
            j = (int)((double)f + 0.5D);
            break;

        case 3: // '\003'
            j = (int)((double)f * 2.54D + 0.5D);
            break;
        }
        return j;
    }

    public static Image getTiffImage(RandomAccessFileOrArray randomaccessfileorarray, int i)
    {
        return getTiffImage(randomaccessfileorarray, i, false);
    }

    public static Image getTiffImage(RandomAccessFileOrArray randomaccessfileorarray, int i, boolean flag)
    {
        if(i < 1)
            throw new IllegalArgumentException("The page number must be >= 1.");
        TIFFDirectory tiffdirectory;
        int j;
        float f;
        int k;
        Image image;
        long l;
        long l1;
        int i1;
        int j1;
        int k1;
        int i2;
        int j2;
        float f1;
        int k2;
        int l2;
        long al[];
        long al1[];
        boolean flag1;
        TIFFField tifffield;
        int i3;
        long l3;
        TIFFField tifffield1;
        byte abyte0[];
        int j3;
        RuntimeException runtimeexception;
        Object obj;
        int k3;
        byte abyte1[];
        byte abyte2[];
        int i4;
        TIFFFaxDecoder tifffaxdecoder;
        byte abyte3[];
        RuntimeException runtimeexception1;
        RuntimeException runtimeexception2;
        try
        {
            tiffdirectory = new TIFFDirectory(randomaccessfileorarray, i - 1);
            if(tiffdirectory.isTagPresent(322))
                throw new IllegalArgumentException("Tiles are not supported.");
            j = (int)tiffdirectory.getFieldAsLong(259);
            switch(j)
            {
            default:
                return getTiffImageColor(tiffdirectory, randomaccessfileorarray);

            case 2: // '\002'
            case 3: // '\003'
            case 4: // '\004'
            case 32771: 
                break;
            }
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        f = 0.0F;
        if(tiffdirectory.isTagPresent(274))
        {
            k = (int)tiffdirectory.getFieldAsLong(274);
            if(k == 3 || k == 4)
                f = 3.141593F;
            else
            if(k == 5 || k == 8)
                f = 1.570796F;
            else
            if(k == 6 || k == 7)
                f = -1.570796F;
        }
        image = null;
        l = 0L;
        l1 = 0L;
        i1 = 1;
        j1 = (int)tiffdirectory.getFieldAsLong(257);
        k1 = (int)tiffdirectory.getFieldAsLong(256);
        i2 = 0;
        j2 = 0;
        f1 = 0.0F;
        k2 = 2;
        if(tiffdirectory.isTagPresent(296))
            k2 = (int)tiffdirectory.getFieldAsLong(296);
        i2 = getDpi(tiffdirectory.getField(282), k2);
        j2 = getDpi(tiffdirectory.getField(283), k2);
        if(k2 == 1)
        {
            if(j2 != 0)
                f1 = (float)i2 / (float)j2;
            i2 = 0;
            j2 = 0;
        }
        l2 = j1;
        if(tiffdirectory.isTagPresent(278))
            l2 = (int)tiffdirectory.getFieldAsLong(278);
        if(l2 <= 0 || l2 > j1)
            l2 = j1;
        al = getArrayLongShort(tiffdirectory, 273);
        al1 = getArrayLongShort(tiffdirectory, 279);
        if((al1 == null || al1.length == 1 && (al1[0] == 0L || al1[0] + al[0] > (long)randomaccessfileorarray.length())) && j1 == l2)
            al1 = (new long[] {
                (long)(randomaccessfileorarray.length() - (int)al[0])
            });
        flag1 = false;
        tifffield = tiffdirectory.getField(266);
        if(tifffield != null)
            i1 = tifffield.getAsInt(0);
        flag1 = i1 == 2;
        i3 = 0;
        if(tiffdirectory.isTagPresent(262))
        {
            l3 = tiffdirectory.getFieldAsLong(262);
            if(l3 == 1L)
                i3 |= 1;
        }
        l3 = 0;
        switch(j)
        {
        case 2: // '\002'
        case 32771: 
            l3 = 257;
            i3 |= 0xa;
            break;

        case 3: // '\003'
            l3 = 257;
            i3 |= 0xc;
            tifffield1 = tiffdirectory.getField(292);
            if(tifffield1 != null)
            {
                l = tifffield1.getAsLong(0);
                if((l & 1L) != 0L)
                    l3 = 258;
                if((l & 4L) != 0L)
                    i3 |= 2;
            }
            break;

        case 4: // '\004'
            l3 = 256;
            obj = tiffdirectory.getField(293);
            if(obj != null)
                l1 = ((TIFFField) (obj)).getAsLong(0);
            break;
        }
        if(flag && l2 == j1)
        {
            abyte0 = new byte[(int)al1[0]];
            randomaccessfileorarray.seek(al[0]);
            randomaccessfileorarray.readFully(abyte0);
            image = Image.getInstance(k1, j1, false, l3, i3, abyte0);
            image.setInverted(true);
        } else
        {
            j3 = j1;
            obj = new CCITTG4Encoder(k1);
            for(k3 = 0; k3 < al.length; k3++)
            {
                abyte2 = new byte[(int)al1[k3]];
                randomaccessfileorarray.seek(al[k3]);
                randomaccessfileorarray.readFully(abyte2);
                i4 = Math.min(l2, j3);
                tifffaxdecoder = new TIFFFaxDecoder(i1, k1, i4);
                abyte3 = new byte[((k1 + 7) / 8) * i4];
                switch(j)
                {
                default:
                    break;

                case 2: // '\002'
                case 32771: 
                    tifffaxdecoder.decode1D(abyte3, abyte2, 0, i4);
                    ((CCITTG4Encoder) (obj)).fax4Encode(abyte3, i4);
                    break;

                case 3: // '\003'
                    try
                    {
                        tifffaxdecoder.decode2D(abyte3, abyte2, 0, i4, l);
                    }
                    // Misplaced declaration of an exception variable
                    catch(RuntimeException runtimeexception1)
                    {
                        l ^= 4L;
                        try
                        {
                            tifffaxdecoder.decode2D(abyte3, abyte2, 0, i4, l);
                        }
                        // Misplaced declaration of an exception variable
                        catch(RuntimeException runtimeexception2)
                        {
                            throw runtimeexception1;
                        }
                    }
                    ((CCITTG4Encoder) (obj)).fax4Encode(abyte3, i4);
                    break;

                case 4: // '\004'
                    tifffaxdecoder.decodeT6(abyte3, abyte2, 0, i4, l1);
                    ((CCITTG4Encoder) (obj)).fax4Encode(abyte3, i4);
                    break;
                }
                j3 -= l2;
            }

            abyte1 = ((CCITTG4Encoder) (obj)).close();
            image = Image.getInstance(k1, j1, false, 256, i3 & 1, abyte1);
        }
        image.setDpi(i2, j2);
        image.setXYRatio(f1);
        if(tiffdirectory.isTagPresent(34675))
            try
            {
                j3 = tiffdirectory.getField(34675);
                obj = ICC_Profile.getInstance(j3.getAsBytes());
                if(((ICC_Profile) (obj)).getNumComponents() == 1)
                    image.tagICC(((ICC_Profile) (obj)));
            }
            // Misplaced declaration of an exception variable
            catch(RuntimeException runtimeexception) { }
        image.setOriginalType(5);
        if(f != 0.0F)
            image.setInitialRotation(f);
        return image;
    }

    protected static Image getTiffImageColor(TIFFDirectory tiffdirectory, RandomAccessFileOrArray randomaccessfileorarray)
    {
        try
        {
            int i = (int)tiffdirectory.getFieldAsLong(259);
            int j = 1;
            TIFFLZWDecoder tifflzwdecoder = null;
            int k;
            switch(i)
            {
            default:
                throw new IllegalArgumentException("The compression " + i + " is not supported.");

            case 1: // '\001'
            case 5: // '\005'
            case 6: // '\006'
            case 7: // '\007'
            case 8: // '\b'
            case 32773: 
            case 32946: 
                k = (int)tiffdirectory.getFieldAsLong(262);
                break;
            }
            float f;
            switch(k)
            {
            case 4: // '\004'
            default:
                if(i != 6 && i != 7)
                    throw new IllegalArgumentException("The photometric " + k + " is not supported.");
                // fall through

            case 0: // '\0'
            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
            case 5: // '\005'
                f = 0.0F;
                break;
            }
            if(tiffdirectory.isTagPresent(274))
            {
                int l = (int)tiffdirectory.getFieldAsLong(274);
                if(l == 3 || l == 4)
                    f = 3.141593F;
                else
                if(l == 5 || l == 8)
                    f = 1.570796F;
                else
                if(l == 6 || l == 7)
                    f = -1.570796F;
            }
            if(tiffdirectory.isTagPresent(284) && tiffdirectory.getFieldAsLong(284) == 2L)
                throw new IllegalArgumentException("Planar images are not supported.");
            if(tiffdirectory.isTagPresent(338))
                throw new IllegalArgumentException("Extra samples are not supported.");
            int i1 = 1;
            if(tiffdirectory.isTagPresent(277))
                i1 = (int)tiffdirectory.getFieldAsLong(277);
            int j1 = 1;
            if(tiffdirectory.isTagPresent(258))
                j1 = (int)tiffdirectory.getFieldAsLong(258);
            Object obj;
            switch(j1)
            {
            case 3: // '\003'
            case 5: // '\005'
            case 6: // '\006'
            case 7: // '\007'
            default:
                throw new IllegalArgumentException("Bits per sample " + j1 + " is not supported.");

            case 1: // '\001'
            case 2: // '\002'
            case 4: // '\004'
            case 8: // '\b'
                obj = null;
                break;
            }
            int k1 = (int)tiffdirectory.getFieldAsLong(257);
            int l1 = (int)tiffdirectory.getFieldAsLong(256);
            int i2 = 0;
            int j2 = 0;
            int k2 = 2;
            if(tiffdirectory.isTagPresent(296))
                k2 = (int)tiffdirectory.getFieldAsLong(296);
            i2 = getDpi(tiffdirectory.getField(282), k2);
            j2 = getDpi(tiffdirectory.getField(283), k2);
            int l2 = 1;
            boolean flag = false;
            TIFFField tifffield = tiffdirectory.getField(266);
            if(tifffield != null)
                l2 = tifffield.getAsInt(0);
            flag = l2 == 2;
            int i3 = k1;
            if(tiffdirectory.isTagPresent(278))
                i3 = (int)tiffdirectory.getFieldAsLong(278);
            if(i3 <= 0 || i3 > k1)
                i3 = k1;
            long al[] = getArrayLongShort(tiffdirectory, 273);
            long al1[] = getArrayLongShort(tiffdirectory, 279);
            if((al1 == null || al1.length == 1 && (al1[0] == 0L || al1[0] + al[0] > (long)randomaccessfileorarray.length())) && k1 == i3)
                al1 = (new long[] {
                    (long)(randomaccessfileorarray.length() - (int)al[0])
                });
            if(i == 5)
            {
                TIFFField tifffield1 = tiffdirectory.getField(317);
                if(tifffield1 != null)
                {
                    j = tifffield1.getAsInt(0);
                    if(j != 1 && j != 2)
                        throw new RuntimeException("Illegal value for Predictor in TIFF file.");
                    if(j == 2 && j1 != 8)
                        throw new RuntimeException(j1 + "-bit samples are not supported for Horizontal differencing Predictor.");
                }
                tifflzwdecoder = new TIFFLZWDecoder(l1, j, i1);
            }
            int j3 = k1;
            ByteArrayOutputStream bytearrayoutputstream = null;
            DeflaterOutputStream deflateroutputstream = null;
            CCITTG4Encoder ccittg4encoder = null;
            if(j1 == 1 && i1 == 1)
            {
                ccittg4encoder = new CCITTG4Encoder(l1);
            } else
            {
                bytearrayoutputstream = new ByteArrayOutputStream();
                if(i != 6 && i != 7)
                    deflateroutputstream = new DeflaterOutputStream(bytearrayoutputstream);
            }
            if(i == 6)
            {
                if(!tiffdirectory.isTagPresent(513))
                    throw new IOException("Missing tag(s) for OJPEG compression.");
                int k3 = (int)tiffdirectory.getFieldAsLong(513);
                int i4 = randomaccessfileorarray.length() - k3;
                if(tiffdirectory.isTagPresent(514))
                    i4 = (int)tiffdirectory.getFieldAsLong(514) + (int)al1[0];
                byte abyte2[] = new byte[Math.min(i4, randomaccessfileorarray.length() - k3)];
                int k4 = randomaccessfileorarray.getFilePointer();
                k4 += k3;
                randomaccessfileorarray.seek(k4);
                randomaccessfileorarray.readFully(abyte2);
                obj = new Jpeg(abyte2);
            } else
            if(i == 7)
            {
                if(al1.length > 1)
                    throw new IOException("Compression JPEG is only supported with a single strip. This image has " + al1.length + " strips.");
                byte abyte0[] = new byte[(int)al1[0]];
                randomaccessfileorarray.seek(al[0]);
                randomaccessfileorarray.readFully(abyte0);
                obj = new Jpeg(abyte0);
            } else
            {
                for(int l3 = 0; l3 < al.length; l3++)
                {
                    byte abyte1[] = new byte[(int)al1[l3]];
                    randomaccessfileorarray.seek(al[l3]);
                    randomaccessfileorarray.readFully(abyte1);
                    int j4 = Math.min(i3, j3);
                    byte abyte4[] = null;
                    if(i != 1)
                        abyte4 = new byte[((l1 * j1 * i1 + 7) / 8) * j4];
                    if(flag)
                        TIFFFaxDecoder.reverseBits(abyte1);
                    switch(i)
                    {
                    case 8: // '\b'
                    case 32946: 
                        inflate(abyte1, abyte4);
                        break;

                    case 1: // '\001'
                        abyte4 = abyte1;
                        break;

                    case 32773: 
                        decodePackbits(abyte1, abyte4);
                        break;

                    case 5: // '\005'
                        tifflzwdecoder.decode(abyte1, abyte4, j4);
                        break;
                    }
                    if(j1 == 1 && i1 == 1)
                        ccittg4encoder.fax4Encode(abyte4, j4);
                    else
                        deflateroutputstream.write(abyte4);
                    j3 -= i3;
                }

                if(j1 == 1 && i1 == 1)
                {
                    obj = Image.getInstance(l1, k1, false, 256, k != 1 ? 0 : 1, ccittg4encoder.close());
                } else
                {
                    deflateroutputstream.close();
                    obj = Image.getInstance(l1, k1, i1, j1, bytearrayoutputstream.toByteArray());
                    ((Image) (obj)).setDeflated(true);
                }
            }
            ((Image) (obj)).setDpi(i2, j2);
            if(i != 6 && i != 7)
            {
                if(tiffdirectory.isTagPresent(34675))
                    try
                    {
                        TIFFField tifffield2 = tiffdirectory.getField(34675);
                        ICC_Profile icc_profile = ICC_Profile.getInstance(tifffield2.getAsBytes());
                        if(i1 == icc_profile.getNumComponents())
                            ((Image) (obj)).tagICC(icc_profile);
                    }
                    catch(RuntimeException runtimeexception) { }
                if(tiffdirectory.isTagPresent(320))
                {
                    TIFFField tifffield3 = tiffdirectory.getField(320);
                    char ac[] = tifffield3.getAsChars();
                    byte abyte3[] = new byte[ac.length];
                    int l4 = ac.length / 3;
                    int i5 = l4 * 2;
                    for(int j5 = 0; j5 < l4; j5++)
                    {
                        abyte3[j5 * 3] = (byte)(ac[j5] >>> 8);
                        abyte3[j5 * 3 + 1] = (byte)(ac[j5 + l4] >>> 8);
                        abyte3[j5 * 3 + 2] = (byte)(ac[j5 + i5] >>> 8);
                    }

                    PdfArray pdfarray = new PdfArray();
                    pdfarray.add(PdfName.INDEXED);
                    pdfarray.add(PdfName.DEVICERGB);
                    pdfarray.add(new PdfNumber(l4 - 1));
                    pdfarray.add(new PdfString(abyte3));
                    PdfDictionary pdfdictionary = new PdfDictionary();
                    pdfdictionary.put(PdfName.COLORSPACE, pdfarray);
                    ((Image) (obj)).setAdditional(pdfdictionary);
                }
                ((Image) (obj)).setOriginalType(5);
            }
            if(k == 0)
                ((Image) (obj)).setInverted(true);
            if(f != 0.0F)
                ((Image) (obj)).setInitialRotation(f);
            return ((Image) (obj));
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    static long[] getArrayLongShort(TIFFDirectory tiffdirectory, int i)
    {
        TIFFField tifffield = tiffdirectory.getField(i);
        if(tifffield == null)
            return null;
        long al[];
        if(tifffield.getType() == 4)
        {
            al = tifffield.getAsLongs();
        } else
        {
            char ac[] = tifffield.getAsChars();
            al = new long[ac.length];
            for(int j = 0; j < ac.length; j++)
                al[j] = ac[j];

        }
        return al;
    }

    public static void decodePackbits(byte abyte0[], byte abyte1[])
    {
        int i = 0;
        int j = 0;
        try
        {
            while(j < abyte1.length) 
            {
                byte byte1 = abyte0[i++];
                if(byte1 >= 0 && byte1 <= 127)
                {
                    int k = 0;
                    while(k < byte1 + 1) 
                    {
                        abyte1[j++] = abyte0[i++];
                        k++;
                    }
                } else
                if(byte1 <= -1 && byte1 >= -127)
                {
                    byte byte0 = abyte0[i++];
                    int l = 0;
                    while(l < -byte1 + 1) 
                    {
                        abyte1[j++] = byte0;
                        l++;
                    }
                } else
                {
                    i++;
                }
            }
        }
        catch(Exception exception) { }
    }

    public static void inflate(byte abyte0[], byte abyte1[])
    {
        Inflater inflater = new Inflater();
        inflater.setInput(abyte0);
        try
        {
            inflater.inflate(abyte1);
        }
        catch(DataFormatException dataformatexception)
        {
            throw new ExceptionConverter(dataformatexception);
        }
    }
}
