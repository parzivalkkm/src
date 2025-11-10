// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.codec;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import java.io.*;
import java.net.URL;
import java.util.HashMap;

public class BmpImage
{

    BmpImage(InputStream inputstream, boolean flag, int i)
        throws IOException
    {
        properties = new HashMap();
        bitmapFileSize = i;
        bitmapOffset = 0L;
        process(inputstream, flag);
    }

    public static Image getImage(URL url)
        throws IOException
    {
        InputStream inputstream = null;
        Image image1;
        inputstream = url.openStream();
        Image image = getImage(inputstream);
        image.setUrl(url);
        image1 = image;
        if(inputstream != null)
            inputstream.close();
        return image1;
        Exception exception;
        exception;
        if(inputstream != null)
            inputstream.close();
        throw exception;
    }

    public static Image getImage(InputStream inputstream)
        throws IOException
    {
        return getImage(inputstream, false, 0);
    }

    public static Image getImage(InputStream inputstream, boolean flag, int i)
        throws IOException
    {
        BmpImage bmpimage = new BmpImage(inputstream, flag, i);
        try
        {
            Image image = bmpimage.getImage();
            image.setDpi((int)((double)bmpimage.xPelsPerMeter * 0.025399999999999999D + 0.5D), (int)((double)bmpimage.yPelsPerMeter * 0.025399999999999999D + 0.5D));
            image.setOriginalType(4);
            return image;
        }
        catch(BadElementException badelementexception)
        {
            throw new ExceptionConverter(badelementexception);
        }
    }

    public static Image getImage(String s)
        throws IOException
    {
        return getImage(Utilities.toURL(s));
    }

    public static Image getImage(byte abyte0[])
        throws IOException
    {
        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte0);
        Image image = getImage(((InputStream) (bytearrayinputstream)));
        image.setOriginalData(abyte0);
        return image;
    }

    protected void process(InputStream inputstream, boolean flag)
        throws IOException
    {
        if(flag || (inputstream instanceof BufferedInputStream))
            inputStream = inputstream;
        else
            inputStream = new BufferedInputStream(inputstream);
        if(!flag)
        {
            if(readUnsignedByte(inputStream) != 66 || readUnsignedByte(inputStream) != 77)
                throw new RuntimeException("Invalid magic value for BMP file.");
            bitmapFileSize = readDWord(inputStream);
            readWord(inputStream);
            readWord(inputStream);
            bitmapOffset = readDWord(inputStream);
        }
        long l = readDWord(inputStream);
        if(l == 12L)
        {
            width = readWord(inputStream);
            height = readWord(inputStream);
        } else
        {
            width = readLong(inputStream);
            height = readLong(inputStream);
        }
        int i = readWord(inputStream);
        bitsPerPixel = readWord(inputStream);
        properties.put("color_planes", new Integer(i));
        properties.put("bits_per_pixel", new Integer(bitsPerPixel));
        numBands = 3;
        if(bitmapOffset == 0L)
            bitmapOffset = l;
        if(l == 12L)
        {
            properties.put("bmp_version", "BMP v. 2.x");
            if(bitsPerPixel == 1)
                imageType = 0;
            else
            if(bitsPerPixel == 4)
                imageType = 1;
            else
            if(bitsPerPixel == 8)
                imageType = 2;
            else
            if(bitsPerPixel == 24)
                imageType = 3;
            int j = (int)((bitmapOffset - 14L - l) / 3L);
            int k = j * 3;
            if(bitmapOffset == l)
            {
                switch(imageType)
                {
                case 0: // '\0'
                    k = 6;
                    break;

                case 1: // '\001'
                    k = 48;
                    break;

                case 2: // '\002'
                    k = 768;
                    break;

                case 3: // '\003'
                    k = 0;
                    break;
                }
                bitmapOffset = l + (long)k;
            }
            readPalette(k);
        } else
        {
            compression = readDWord(inputStream);
            imageSize = readDWord(inputStream);
            xPelsPerMeter = readLong(inputStream);
            yPelsPerMeter = readLong(inputStream);
            long l1 = readDWord(inputStream);
            long l2 = readDWord(inputStream);
            switch((int)compression)
            {
            case 0: // '\0'
                properties.put("compression", "BI_RGB");
                break;

            case 1: // '\001'
                properties.put("compression", "BI_RLE8");
                break;

            case 2: // '\002'
                properties.put("compression", "BI_RLE4");
                break;

            case 3: // '\003'
                properties.put("compression", "BI_BITFIELDS");
                break;
            }
            properties.put("x_pixels_per_meter", new Long(xPelsPerMeter));
            properties.put("y_pixels_per_meter", new Long(yPelsPerMeter));
            properties.put("colors_used", new Long(l1));
            properties.put("colors_important", new Long(l2));
            if(l == 40L)
                switch((int)compression)
                {
                case 0: // '\0'
                case 1: // '\001'
                case 2: // '\002'
                    if(bitsPerPixel == 1)
                        imageType = 4;
                    else
                    if(bitsPerPixel == 4)
                        imageType = 5;
                    else
                    if(bitsPerPixel == 8)
                        imageType = 6;
                    else
                    if(bitsPerPixel == 24)
                        imageType = 7;
                    else
                    if(bitsPerPixel == 16)
                    {
                        imageType = 8;
                        redMask = 31744;
                        greenMask = 992;
                        blueMask = 31;
                        properties.put("red_mask", new Integer(redMask));
                        properties.put("green_mask", new Integer(greenMask));
                        properties.put("blue_mask", new Integer(blueMask));
                    } else
                    if(bitsPerPixel == 32)
                    {
                        imageType = 9;
                        redMask = 0xff0000;
                        greenMask = 65280;
                        blueMask = 255;
                        properties.put("red_mask", new Integer(redMask));
                        properties.put("green_mask", new Integer(greenMask));
                        properties.put("blue_mask", new Integer(blueMask));
                    }
                    int k1 = (int)((bitmapOffset - 14L - l) / 4L);
                    int k2 = k1 * 4;
                    if(bitmapOffset == l)
                    {
                        switch(imageType)
                        {
                        case 4: // '\004'
                            k2 = (int)(l1 != 0L ? l1 : 2L) * 4;
                            break;

                        case 5: // '\005'
                            k2 = (int)(l1 != 0L ? l1 : 16L) * 4;
                            break;

                        case 6: // '\006'
                            k2 = (int)(l1 != 0L ? l1 : 256L) * 4;
                            break;

                        default:
                            k2 = 0;
                            break;
                        }
                        bitmapOffset = l + (long)k2;
                    }
                    readPalette(k2);
                    properties.put("bmp_version", "BMP v. 3.x");
                    break;

                case 3: // '\003'
                    if(bitsPerPixel == 16)
                        imageType = 8;
                    else
                    if(bitsPerPixel == 32)
                        imageType = 9;
                    redMask = (int)readDWord(inputStream);
                    greenMask = (int)readDWord(inputStream);
                    blueMask = (int)readDWord(inputStream);
                    properties.put("red_mask", new Integer(redMask));
                    properties.put("green_mask", new Integer(greenMask));
                    properties.put("blue_mask", new Integer(blueMask));
                    if(l1 != 0L)
                    {
                        int i3 = (int)l1 * 4;
                        readPalette(i3);
                    }
                    properties.put("bmp_version", "BMP v. 3.x NT");
                    break;

                default:
                    throw new RuntimeException("Invalid compression specified in BMP file.");
                }
            else
            if(l == 108L)
            {
                properties.put("bmp_version", "BMP v. 4.x");
                redMask = (int)readDWord(inputStream);
                greenMask = (int)readDWord(inputStream);
                blueMask = (int)readDWord(inputStream);
                alphaMask = (int)readDWord(inputStream);
                long l3 = readDWord(inputStream);
                int i4 = readLong(inputStream);
                int j4 = readLong(inputStream);
                int k4 = readLong(inputStream);
                int l4 = readLong(inputStream);
                int i5 = readLong(inputStream);
                int j5 = readLong(inputStream);
                int k5 = readLong(inputStream);
                int l5 = readLong(inputStream);
                int i6 = readLong(inputStream);
                long l6 = readDWord(inputStream);
                long l7 = readDWord(inputStream);
                long l8 = readDWord(inputStream);
                if(bitsPerPixel == 1)
                    imageType = 10;
                else
                if(bitsPerPixel == 4)
                    imageType = 11;
                else
                if(bitsPerPixel == 8)
                    imageType = 12;
                else
                if(bitsPerPixel == 16)
                {
                    imageType = 13;
                    if((int)compression == 0)
                    {
                        redMask = 31744;
                        greenMask = 992;
                        blueMask = 31;
                    }
                } else
                if(bitsPerPixel == 24)
                    imageType = 14;
                else
                if(bitsPerPixel == 32)
                {
                    imageType = 15;
                    if((int)compression == 0)
                    {
                        redMask = 0xff0000;
                        greenMask = 65280;
                        blueMask = 255;
                    }
                }
                properties.put("red_mask", new Integer(redMask));
                properties.put("green_mask", new Integer(greenMask));
                properties.put("blue_mask", new Integer(blueMask));
                properties.put("alpha_mask", new Integer(alphaMask));
                int j6 = (int)((bitmapOffset - 14L - l) / 4L);
                int k6 = j6 * 4;
                if(bitmapOffset == l)
                {
                    switch(imageType)
                    {
                    case 10: // '\n'
                        k6 = (int)(l1 != 0L ? l1 : 2L) * 4;
                        break;

                    case 11: // '\013'
                        k6 = (int)(l1 != 0L ? l1 : 16L) * 4;
                        break;

                    case 12: // '\f'
                        k6 = (int)(l1 != 0L ? l1 : 256L) * 4;
                        break;

                    default:
                        k6 = 0;
                        break;
                    }
                    bitmapOffset = l + (long)k6;
                }
                readPalette(k6);
                switch((int)l3)
                {
                case 0: // '\0'
                    properties.put("color_space", "LCS_CALIBRATED_RGB");
                    properties.put("redX", new Integer(i4));
                    properties.put("redY", new Integer(j4));
                    properties.put("redZ", new Integer(k4));
                    properties.put("greenX", new Integer(l4));
                    properties.put("greenY", new Integer(i5));
                    properties.put("greenZ", new Integer(j5));
                    properties.put("blueX", new Integer(k5));
                    properties.put("blueY", new Integer(l5));
                    properties.put("blueZ", new Integer(i6));
                    properties.put("gamma_red", new Long(l6));
                    properties.put("gamma_green", new Long(l7));
                    properties.put("gamma_blue", new Long(l8));
                    throw new RuntimeException("Not implemented yet.");

                case 1: // '\001'
                    properties.put("color_space", "LCS_sRGB");
                    break;

                case 2: // '\002'
                    properties.put("color_space", "LCS_CMYK");
                    throw new RuntimeException("Not implemented yet.");
                }
            } else
            {
                properties.put("bmp_version", "BMP v. 5.x");
                throw new RuntimeException("BMP version 5 not implemented yet.");
            }
        }
        if(height > 0)
        {
            isBottomUp = true;
        } else
        {
            isBottomUp = false;
            height = Math.abs(height);
        }
        if(bitsPerPixel == 1 || bitsPerPixel == 4 || bitsPerPixel == 8)
        {
            numBands = 1;
            if(imageType == 0 || imageType == 1 || imageType == 2)
            {
                int i1 = palette.length / 3;
                if(i1 > 256)
                    i1 = 256;
                byte abyte0[] = new byte[i1];
                byte abyte2[] = new byte[i1];
                byte abyte4[] = new byte[i1];
                for(int j3 = 0; j3 < i1; j3++)
                {
                    int i2 = 3 * j3;
                    abyte4[j3] = palette[i2];
                    abyte2[j3] = palette[i2 + 1];
                    abyte0[j3] = palette[i2 + 2];
                }

            } else
            {
                int j1 = palette.length / 4;
                if(j1 > 256)
                    j1 = 256;
                byte abyte1[] = new byte[j1];
                byte abyte3[] = new byte[j1];
                byte abyte5[] = new byte[j1];
                for(int k3 = 0; k3 < j1; k3++)
                {
                    int j2 = 4 * k3;
                    abyte5[k3] = palette[j2];
                    abyte3[k3] = palette[j2 + 1];
                    abyte1[k3] = palette[j2 + 2];
                }

            }
        } else
        if(bitsPerPixel == 16)
            numBands = 3;
        else
        if(bitsPerPixel == 32)
            numBands = alphaMask != 0 ? 4 : 3;
        else
            numBands = 3;
    }

    private byte[] getPalette(int i)
    {
        if(palette == null)
            return null;
        byte abyte0[] = new byte[(palette.length / i) * 3];
        int j = palette.length / i;
        for(int k = 0; k < j; k++)
        {
            int l = k * i;
            int i1 = k * 3;
            abyte0[i1 + 2] = palette[l++];
            abyte0[i1 + 1] = palette[l++];
            abyte0[i1] = palette[l];
        }

        return abyte0;
    }

    private Image getImage()
        throws IOException, BadElementException
    {
        Object obj = null;
        switch(imageType)
        {
        case 0: // '\0'
            return read1Bit(3);

        case 1: // '\001'
            return read4Bit(3);

        case 2: // '\002'
            return read8Bit(3);

        case 3: // '\003'
            byte abyte0[] = new byte[width * height * 3];
            read24Bit(abyte0);
            return new ImgRaw(width, height, 3, 8, abyte0);

        case 4: // '\004'
            return read1Bit(4);

        case 5: // '\005'
            switch((int)compression)
            {
            case 0: // '\0'
                return read4Bit(4);

            case 2: // '\002'
                return readRLE4();
            }
            throw new RuntimeException("Invalid compression specified for BMP file.");

        case 6: // '\006'
            switch((int)compression)
            {
            case 0: // '\0'
                return read8Bit(4);

            case 1: // '\001'
                return readRLE8();
            }
            throw new RuntimeException("Invalid compression specified for BMP file.");

        case 7: // '\007'
            byte abyte1[] = new byte[width * height * 3];
            read24Bit(abyte1);
            return new ImgRaw(width, height, 3, 8, abyte1);

        case 8: // '\b'
            return read1632Bit(false);

        case 9: // '\t'
            return read1632Bit(true);

        case 10: // '\n'
            return read1Bit(4);

        case 11: // '\013'
            switch((int)compression)
            {
            case 0: // '\0'
                return read4Bit(4);

            case 2: // '\002'
                return readRLE4();
            }
            throw new RuntimeException("Invalid compression specified for BMP file.");

        case 12: // '\f'
            switch((int)compression)
            {
            case 0: // '\0'
                return read8Bit(4);

            case 1: // '\001'
                return readRLE8();
            }
            throw new RuntimeException("Invalid compression specified for BMP file.");

        case 13: // '\r'
            return read1632Bit(false);

        case 14: // '\016'
            byte abyte2[] = new byte[width * height * 3];
            read24Bit(abyte2);
            return new ImgRaw(width, height, 3, 8, abyte2);

        case 15: // '\017'
            return read1632Bit(true);
        }
        return null;
    }

    private Image indexedModel(byte abyte0[], int i, int j)
        throws BadElementException
    {
        ImgRaw imgraw = new ImgRaw(width, height, 1, i, abyte0);
        PdfArray pdfarray = new PdfArray();
        pdfarray.add(PdfName.INDEXED);
        pdfarray.add(PdfName.DEVICERGB);
        byte abyte1[] = getPalette(j);
        int k = abyte1.length;
        pdfarray.add(new PdfNumber(k / 3 - 1));
        pdfarray.add(new PdfString(abyte1));
        PdfDictionary pdfdictionary = new PdfDictionary();
        pdfdictionary.put(PdfName.COLORSPACE, pdfarray);
        imgraw.setAdditional(pdfdictionary);
        return imgraw;
    }

    private void readPalette(int i)
        throws IOException
    {
        if(i == 0)
            return;
        palette = new byte[i];
        int k;
        for(int j = 0; j < i; j += k)
        {
            k = inputStream.read(palette, j, i - j);
            if(k < 0)
                throw new RuntimeException("incomplete palette");
        }

        properties.put("palette", palette);
    }

    private Image read1Bit(int i)
        throws IOException, BadElementException
    {
        byte abyte0[] = new byte[((width + 7) / 8) * height];
        int j = 0;
        int k = (int)Math.ceil((double)width / 8D);
        int l = k % 4;
        if(l != 0)
            j = 4 - l;
        int i1 = (k + j) * height;
        byte abyte1[] = new byte[i1];
        for(int j1 = 0; j1 < i1; j1 += inputStream.read(abyte1, j1, i1 - j1));
        if(isBottomUp)
        {
            for(int k1 = 0; k1 < height; k1++)
                System.arraycopy(abyte1, i1 - (k1 + 1) * (k + j), abyte0, k1 * k, k);

        } else
        {
            for(int l1 = 0; l1 < height; l1++)
                System.arraycopy(abyte1, l1 * (k + j), abyte0, l1 * k, k);

        }
        return indexedModel(abyte0, 1, i);
    }

    private Image read4Bit(int i)
        throws IOException, BadElementException
    {
        byte abyte0[] = new byte[((width + 1) / 2) * height];
        int j = 0;
        int k = (int)Math.ceil((double)width / 2D);
        int l = k % 4;
        if(l != 0)
            j = 4 - l;
        int i1 = (k + j) * height;
        byte abyte1[] = new byte[i1];
        for(int j1 = 0; j1 < i1; j1 += inputStream.read(abyte1, j1, i1 - j1));
        if(isBottomUp)
        {
            for(int k1 = 0; k1 < height; k1++)
                System.arraycopy(abyte1, i1 - (k1 + 1) * (k + j), abyte0, k1 * k, k);

        } else
        {
            for(int l1 = 0; l1 < height; l1++)
                System.arraycopy(abyte1, l1 * (k + j), abyte0, l1 * k, k);

        }
        return indexedModel(abyte0, 4, i);
    }

    private Image read8Bit(int i)
        throws IOException, BadElementException
    {
        byte abyte0[] = new byte[width * height];
        int j = 0;
        int k = width * 8;
        if(k % 32 != 0)
        {
            j = (k / 32 + 1) * 32 - k;
            j = (int)Math.ceil((double)j / 8D);
        }
        int l = (width + j) * height;
        byte abyte1[] = new byte[l];
        for(int i1 = 0; i1 < l; i1 += inputStream.read(abyte1, i1, l - i1));
        if(isBottomUp)
        {
            for(int j1 = 0; j1 < height; j1++)
                System.arraycopy(abyte1, l - (j1 + 1) * (width + j), abyte0, j1 * width, width);

        } else
        {
            for(int k1 = 0; k1 < height; k1++)
                System.arraycopy(abyte1, k1 * (width + j), abyte0, k1 * width, width);

        }
        return indexedModel(abyte0, 8, i);
    }

    private void read24Bit(byte abyte0[])
    {
        int i = 0;
        int j = width * 24;
        if(j % 32 != 0)
        {
            i = (j / 32 + 1) * 32 - j;
            i = (int)Math.ceil((double)i / 8D);
        }
        int k = ((width * 3 + 3) / 4) * 4 * height;
        byte abyte1[] = new byte[k];
        try
        {
            int l = 0;
            do
            {
                if(l >= k)
                    break;
                int j1 = inputStream.read(abyte1, l, k - l);
                if(j1 < 0)
                    break;
                l += j1;
            } while(true);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
        int i1 = 0;
        if(isBottomUp)
        {
            int i2 = width * height * 3 - 1;
            int k1 = -i;
            for(int k2 = 0; k2 < height; k2++)
            {
                i1 = (i2 - (k2 + 1) * width * 3) + 1;
                k1 += i;
                for(int i3 = 0; i3 < width; i3++)
                {
                    abyte0[i1 + 2] = abyte1[k1++];
                    abyte0[i1 + 1] = abyte1[k1++];
                    abyte0[i1] = abyte1[k1++];
                    i1 += 3;
                }

            }

        } else
        {
            int l1 = -i;
            for(int j2 = 0; j2 < height; j2++)
            {
                l1 += i;
                for(int l2 = 0; l2 < width; l2++)
                {
                    abyte0[i1 + 2] = abyte1[l1++];
                    abyte0[i1 + 1] = abyte1[l1++];
                    abyte0[i1] = abyte1[l1++];
                    i1 += 3;
                }

            }

        }
    }

    private int findMask(int i)
    {
        for(int j = 0; j < 32 && (i & 1) != 1; j++)
            i >>>= 1;

        return i;
    }

    private int findShift(int i)
    {
        int j;
        for(j = 0; j < 32 && (i & 1) != 1; j++)
            i >>>= 1;

        return j;
    }

    private Image read1632Bit(boolean flag)
        throws IOException, BadElementException
    {
        int i = findMask(redMask);
        int j = findShift(redMask);
        int k = i + 1;
        int l = findMask(greenMask);
        int i1 = findShift(greenMask);
        int j1 = l + 1;
        int k1 = findMask(blueMask);
        int l1 = findShift(blueMask);
        int i2 = k1 + 1;
        byte abyte0[] = new byte[width * height * 3];
        int j2 = 0;
        if(!flag)
        {
            int k2 = width * 16;
            if(k2 % 32 != 0)
            {
                j2 = (k2 / 32 + 1) * 32 - k2;
                j2 = (int)Math.ceil((double)j2 / 8D);
            }
        }
        int l2 = (int)imageSize;
        if(l2 == 0)
            l2 = (int)(bitmapFileSize - bitmapOffset);
        int i3 = 0;
        if(isBottomUp)
        {
            for(int l3 = height - 1; l3 >= 0; l3--)
            {
                i3 = width * 3 * l3;
                for(int j4 = 0; j4 < width; j4++)
                {
                    int j3;
                    if(flag)
                        j3 = (int)readDWord(inputStream);
                    else
                        j3 = readWord(inputStream);
                    abyte0[i3++] = (byte)(((j3 >>> j & i) * 256) / k);
                    abyte0[i3++] = (byte)(((j3 >>> i1 & l) * 256) / j1);
                    abyte0[i3++] = (byte)(((j3 >>> l1 & k1) * 256) / i2);
                }

                for(int k4 = 0; k4 < j2; k4++)
                    inputStream.read();

            }

        } else
        {
            for(int i4 = 0; i4 < height; i4++)
            {
                for(int l4 = 0; l4 < width; l4++)
                {
                    int k3;
                    if(flag)
                        k3 = (int)readDWord(inputStream);
                    else
                        k3 = readWord(inputStream);
                    abyte0[i3++] = (byte)(((k3 >>> j & i) * 256) / k);
                    abyte0[i3++] = (byte)(((k3 >>> i1 & l) * 256) / j1);
                    abyte0[i3++] = (byte)(((k3 >>> l1 & k1) * 256) / i2);
                }

                for(int i5 = 0; i5 < j2; i5++)
                    inputStream.read();

            }

        }
        return new ImgRaw(width, height, 3, 8, abyte0);
    }

    private Image readRLE8()
        throws IOException, BadElementException
    {
        int i = (int)imageSize;
        if(i == 0)
            i = (int)(bitmapFileSize - bitmapOffset);
        byte abyte0[] = new byte[i];
        for(int j = 0; j < i; j += inputStream.read(abyte0, j, i - j));
        byte abyte1[] = decodeRLE(true, abyte0);
        i = width * height;
        if(isBottomUp)
        {
            byte abyte2[] = new byte[abyte1.length];
            int k = width;
            for(int l = 0; l < height; l++)
                System.arraycopy(abyte1, i - (l + 1) * k, abyte2, l * k, k);

            abyte1 = abyte2;
        }
        return indexedModel(abyte1, 8, 4);
    }

    private Image readRLE4()
        throws IOException, BadElementException
    {
        int i = (int)imageSize;
        if(i == 0)
            i = (int)(bitmapFileSize - bitmapOffset);
        byte abyte0[] = new byte[i];
        for(int j = 0; j < i; j += inputStream.read(abyte0, j, i - j));
        byte abyte1[] = decodeRLE(false, abyte0);
        if(isBottomUp)
        {
            byte abyte2[] = abyte1;
            abyte1 = new byte[width * height];
            int l = 0;
            for(int i2 = height - 1; i2 >= 0; i2--)
            {
                int i1 = i2 * width;
                for(int k1 = l + width; l != k1;)
                    abyte1[l++] = abyte2[i1++];

            }

        }
        int k = (width + 1) / 2;
        byte abyte3[] = new byte[k * height];
        int j1 = 0;
        int l1 = 0;
        for(int j2 = 0; j2 < height; j2++)
        {
            for(int k2 = 0; k2 < width; k2++)
                if((k2 & 1) == 0)
                    abyte3[l1 + k2 / 2] = (byte)(abyte1[j1++] << 4);
                else
                    abyte3[l1 + k2 / 2] |= (byte)(abyte1[j1++] & 0xf);

            l1 += k;
        }

        return indexedModel(abyte3, 4, 4);
    }

    private byte[] decodeRLE(boolean flag, byte abyte0[])
    {
        byte abyte1[] = new byte[width * height];
        try
        {
            int i = 0;
            int j = 0;
            int k = 0;
            int l = 0;
            do
            {
                if(l >= height || i >= abyte0.length)
                    break;
                int i1 = abyte0[i++] & 0xff;
                if(i1 != 0)
                {
                    int j1 = abyte0[i++] & 0xff;
                    if(flag)
                    {
                        for(int i2 = i1; i2 != 0; i2--)
                            abyte1[k++] = (byte)j1;

                    } else
                    {
                        for(int j2 = 0; j2 < i1; j2++)
                            abyte1[k++] = (byte)((j2 & 1) != 1 ? j1 >>> 4 & 0xf : j1 & 0xf);

                    }
                    j += i1;
                    continue;
                }
                i1 = abyte0[i++] & 0xff;
                if(i1 == 1)
                    break;
                switch(i1)
                {
                case 0: // '\0'
                    j = 0;
                    k = ++l * width;
                    break;

                case 2: // '\002'
                    j += abyte0[i++] & 0xff;
                    l += abyte0[i++] & 0xff;
                    k = l * width + j;
                    break;

                default:
                    if(flag)
                    {
                        for(int k1 = i1; k1 != 0; k1--)
                            abyte1[k++] = (byte)(abyte0[i++] & 0xff);

                    } else
                    {
                        int l1 = 0;
                        for(int k2 = 0; k2 < i1; k2++)
                        {
                            if((k2 & 1) == 0)
                                l1 = abyte0[i++] & 0xff;
                            abyte1[k++] = (byte)((k2 & 1) != 1 ? l1 >>> 4 & 0xf : l1 & 0xf);
                        }

                    }
                    j += i1;
                    if(flag)
                    {
                        if((i1 & 1) == 1)
                            i++;
                        break;
                    }
                    if((i1 & 3) == 1 || (i1 & 3) == 2)
                        i++;
                    break;
                }
            } while(true);
        }
        catch(RuntimeException runtimeexception) { }
        return abyte1;
    }

    private int readUnsignedByte(InputStream inputstream)
        throws IOException
    {
        return inputstream.read() & 0xff;
    }

    private int readUnsignedShort(InputStream inputstream)
        throws IOException
    {
        int i = readUnsignedByte(inputstream);
        int j = readUnsignedByte(inputstream);
        return (j << 8 | i) & 0xffff;
    }

    private int readShort(InputStream inputstream)
        throws IOException
    {
        int i = readUnsignedByte(inputstream);
        int j = readUnsignedByte(inputstream);
        return j << 8 | i;
    }

    private int readWord(InputStream inputstream)
        throws IOException
    {
        return readUnsignedShort(inputstream);
    }

    private long readUnsignedInt(InputStream inputstream)
        throws IOException
    {
        int i = readUnsignedByte(inputstream);
        int j = readUnsignedByte(inputstream);
        int k = readUnsignedByte(inputstream);
        int l = readUnsignedByte(inputstream);
        long l1 = l << 24 | k << 16 | j << 8 | i;
        return l1 & -1L;
    }

    private int readInt(InputStream inputstream)
        throws IOException
    {
        int i = readUnsignedByte(inputstream);
        int j = readUnsignedByte(inputstream);
        int k = readUnsignedByte(inputstream);
        int l = readUnsignedByte(inputstream);
        return l << 24 | k << 16 | j << 8 | i;
    }

    private long readDWord(InputStream inputstream)
        throws IOException
    {
        return readUnsignedInt(inputstream);
    }

    private int readLong(InputStream inputstream)
        throws IOException
    {
        return readInt(inputstream);
    }

    private InputStream inputStream;
    private long bitmapFileSize;
    private long bitmapOffset;
    private long compression;
    private long imageSize;
    private byte palette[];
    private int imageType;
    private int numBands;
    private boolean isBottomUp;
    private int bitsPerPixel;
    private int redMask;
    private int greenMask;
    private int blueMask;
    private int alphaMask;
    public HashMap properties;
    private long xPelsPerMeter;
    private long yPelsPerMeter;
    private static final int VERSION_2_1_BIT = 0;
    private static final int VERSION_2_4_BIT = 1;
    private static final int VERSION_2_8_BIT = 2;
    private static final int VERSION_2_24_BIT = 3;
    private static final int VERSION_3_1_BIT = 4;
    private static final int VERSION_3_4_BIT = 5;
    private static final int VERSION_3_8_BIT = 6;
    private static final int VERSION_3_24_BIT = 7;
    private static final int VERSION_3_NT_16_BIT = 8;
    private static final int VERSION_3_NT_32_BIT = 9;
    private static final int VERSION_4_1_BIT = 10;
    private static final int VERSION_4_4_BIT = 11;
    private static final int VERSION_4_8_BIT = 12;
    private static final int VERSION_4_16_BIT = 13;
    private static final int VERSION_4_24_BIT = 14;
    private static final int VERSION_4_32_BIT = 15;
    private static final int LCS_CALIBRATED_RGB = 0;
    private static final int LCS_sRGB = 1;
    private static final int LCS_CMYK = 2;
    private static final int BI_RGB = 0;
    private static final int BI_RLE8 = 1;
    private static final int BI_RLE4 = 2;
    private static final int BI_BITFIELDS = 3;
    int width;
    int height;
}
