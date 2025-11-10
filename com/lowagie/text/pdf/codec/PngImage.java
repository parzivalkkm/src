// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.codec;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import java.awt.color.ICC_Profile;
import java.io.*;
import java.net.URL;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

public class PngImage
{
    static class NewByteArrayOutputStream extends ByteArrayOutputStream
    {

        public byte[] getBuf()
        {
            return buf;
        }

        NewByteArrayOutputStream()
        {
        }
    }


    PngImage(InputStream inputstream)
    {
        additional = new PdfDictionary();
        idat = new NewByteArrayOutputStream();
        transRedGray = -1;
        transGreen = -1;
        transBlue = -1;
        gamma = 1.0F;
        hasCHRM = false;
        is = inputstream;
    }

    public static Image getImage(URL url)
        throws IOException
    {
        InputStream inputstream = null;
        Image image2;
        inputstream = url.openStream();
        Image image1 = getImage(inputstream);
        image1.setUrl(url);
        image2 = image1;
        if(inputstream != null)
            inputstream.close();
        return image2;
        Exception exception;
        exception;
        if(inputstream != null)
            inputstream.close();
        throw exception;
    }

    public static Image getImage(InputStream inputstream)
        throws IOException
    {
        PngImage pngimage = new PngImage(inputstream);
        return pngimage.getImage();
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
        Image image1 = getImage(((InputStream) (bytearrayinputstream)));
        image1.setOriginalData(abyte0);
        return image1;
    }

    boolean checkMarker(String s)
    {
        if(s.length() != 4)
            return false;
        for(int i = 0; i < 4; i++)
        {
            char c = s.charAt(i);
            if((c < 'a' || c > 'z') && (c < 'A' || c > 'Z'))
                return false;
        }

        return true;
    }

    void readPng()
        throws IOException
    {
        for(int i = 0; i < PNGID.length; i++)
            if(PNGID[i] != is.read())
                throw new IOException("File is not a valid PNG.");

        byte abyte0[] = new byte[4096];
        do
        {
            int j = getInt(is);
            String s = getString(is);
            if(j < 0 || !checkMarker(s))
                throw new IOException("Corrupted PNG file.");
            if("IDAT".equals(s))
            {
                int k;
                for(; j != 0; j -= k)
                {
                    k = is.read(abyte0, 0, Math.min(j, 4096));
                    if(k < 0)
                        return;
                    idat.write(abyte0, 0, k);
                }

            } else
            if("tRNS".equals(s))
            {
                switch(colorType)
                {
                case 1: // '\001'
                default:
                    break;

                case 0: // '\0'
                    if(j >= 2)
                    {
                        j -= 2;
                        int l = getWord(is);
                        if(bitDepth == 16)
                            transRedGray = l;
                        else
                            additional.put(PdfName.MASK, new PdfLiteral("[" + l + " " + l + "]"));
                    }
                    break;

                case 2: // '\002'
                    if(j < 6)
                        break;
                    j -= 6;
                    int i1 = getWord(is);
                    int j2 = getWord(is);
                    int i3 = getWord(is);
                    if(bitDepth == 16)
                    {
                        transRedGray = i1;
                        transGreen = j2;
                        transBlue = i3;
                    } else
                    {
                        additional.put(PdfName.MASK, new PdfLiteral("[" + i1 + " " + i1 + " " + j2 + " " + j2 + " " + i3 + " " + i3 + "]"));
                    }
                    break;

                case 3: // '\003'
                    if(j <= 0)
                        break;
                    trans = new byte[j];
                    for(int j1 = 0; j1 < j; j1++)
                        trans[j1] = (byte)is.read();

                    j = 0;
                    break;
                }
                Utilities.skip(is, j);
            } else
            if("IHDR".equals(s))
            {
                width = getInt(is);
                height = getInt(is);
                bitDepth = is.read();
                colorType = is.read();
                compressionMethod = is.read();
                filterMethod = is.read();
                interlaceMethod = is.read();
            } else
            if("PLTE".equals(s))
            {
                if(colorType == 3)
                {
                    PdfArray pdfarray = new PdfArray();
                    pdfarray.add(PdfName.INDEXED);
                    pdfarray.add(getColorspace());
                    pdfarray.add(new PdfNumber(j / 3 - 1));
                    ByteBuffer bytebuffer = new ByteBuffer();
                    while(j-- > 0) 
                        bytebuffer.append_i(is.read());
                    pdfarray.add(new PdfString(colorTable = bytebuffer.toByteArray()));
                    additional.put(PdfName.COLORSPACE, pdfarray);
                } else
                {
                    Utilities.skip(is, j);
                }
            } else
            if("pHYs".equals(s))
            {
                int k1 = getInt(is);
                int k2 = getInt(is);
                int j3 = is.read();
                if(j3 == 1)
                {
                    dpiX = (int)((float)k1 * 0.0254F + 0.5F);
                    dpiY = (int)((float)k2 * 0.0254F + 0.5F);
                } else
                if(k2 != 0)
                    XYRatio = (float)k1 / (float)k2;
            } else
            if("cHRM".equals(s))
            {
                xW = (float)getInt(is) / 100000F;
                yW = (float)getInt(is) / 100000F;
                xR = (float)getInt(is) / 100000F;
                yR = (float)getInt(is) / 100000F;
                xG = (float)getInt(is) / 100000F;
                yG = (float)getInt(is) / 100000F;
                xB = (float)getInt(is) / 100000F;
                yB = (float)getInt(is) / 100000F;
                hasCHRM = Math.abs(xW) >= 0.0001F && Math.abs(yW) >= 0.0001F && Math.abs(xR) >= 0.0001F && Math.abs(yR) >= 0.0001F && Math.abs(xG) >= 0.0001F && Math.abs(yG) >= 0.0001F && Math.abs(xB) >= 0.0001F && Math.abs(yB) >= 0.0001F;
            } else
            if("sRGB".equals(s))
            {
                int l1 = is.read();
                intent = intents[l1];
                gamma = 2.2F;
                xW = 0.3127F;
                yW = 0.329F;
                xR = 0.64F;
                yR = 0.33F;
                xG = 0.3F;
                yG = 0.6F;
                xB = 0.15F;
                yB = 0.06F;
                hasCHRM = true;
            } else
            if("gAMA".equals(s))
            {
                int i2 = getInt(is);
                if(i2 != 0)
                {
                    gamma = 100000F / (float)i2;
                    if(!hasCHRM)
                    {
                        xW = 0.3127F;
                        yW = 0.329F;
                        xR = 0.64F;
                        yR = 0.33F;
                        xG = 0.3F;
                        yG = 0.6F;
                        xB = 0.15F;
                        yB = 0.06F;
                        hasCHRM = true;
                    }
                }
            } else
            if("iCCP".equals(s))
            {
                do
                    j--;
                while(is.read() != 0);
                is.read();
                byte abyte1[] = new byte[--j];
                int l2 = 0;
                int k3;
                for(; j > 0; j -= k3)
                {
                    k3 = is.read(abyte1, l2, j);
                    if(k3 < 0)
                        throw new IOException("Premature end of file.");
                    l2 += k3;
                }

                byte abyte2[] = PdfReader.FlateDecode(abyte1, true);
                abyte1 = null;
                try
                {
                    icc_profile = ICC_Profile.getInstance(abyte2);
                }
                catch(RuntimeException runtimeexception)
                {
                    icc_profile = null;
                }
            } else
            {
                if("IEND".equals(s))
                    break;
                Utilities.skip(is, j);
            }
            Utilities.skip(is, 4);
        } while(true);
    }

    PdfObject getColorspace()
    {
        if(icc_profile != null)
            if((colorType & 2) == 0)
                return PdfName.DEVICEGRAY;
            else
                return PdfName.DEVICERGB;
        if(gamma == 1.0F && !hasCHRM)
            if((colorType & 2) == 0)
                return PdfName.DEVICEGRAY;
            else
                return PdfName.DEVICERGB;
        PdfArray pdfarray = new PdfArray();
        PdfDictionary pdfdictionary = new PdfDictionary();
        if((colorType & 2) == 0)
        {
            if(gamma == 1.0F)
                return PdfName.DEVICEGRAY;
            pdfarray.add(PdfName.CALGRAY);
            pdfdictionary.put(PdfName.GAMMA, new PdfNumber(gamma));
            pdfdictionary.put(PdfName.WHITEPOINT, new PdfLiteral("[1 1 1]"));
            pdfarray.add(pdfdictionary);
        } else
        {
            Object obj = new PdfLiteral("[1 1 1]");
            pdfarray.add(PdfName.CALRGB);
            if(gamma != 1.0F)
            {
                PdfArray pdfarray1 = new PdfArray();
                PdfNumber pdfnumber = new PdfNumber(gamma);
                pdfarray1.add(pdfnumber);
                pdfarray1.add(pdfnumber);
                pdfarray1.add(pdfnumber);
                pdfdictionary.put(PdfName.GAMMA, pdfarray1);
            }
            if(hasCHRM)
            {
                float f = yW * (((xG - xB) * yR - (xR - xB) * yG) + (xR - xG) * yB);
                float f1 = (yR * (((xG - xB) * yW - (xW - xB) * yG) + (xW - xG) * yB)) / f;
                float f2 = (f1 * xR) / yR;
                float f3 = f1 * ((1.0F - xR) / yR - 1.0F);
                float f4 = (-yG * (((xR - xB) * yW - (xW - xB) * yR) + (xW - xR) * yB)) / f;
                float f5 = (f4 * xG) / yG;
                float f6 = f4 * ((1.0F - xG) / yG - 1.0F);
                float f7 = (yB * (((xR - xG) * yW - (xW - xG) * yW) + (xW - xR) * yG)) / f;
                float f8 = (f7 * xB) / yB;
                float f9 = f7 * ((1.0F - xB) / yB - 1.0F);
                float f10 = f2 + f5 + f8;
                float f11 = 1.0F;
                float f12 = f3 + f6 + f9;
                PdfArray pdfarray2 = new PdfArray();
                pdfarray2.add(new PdfNumber(f10));
                pdfarray2.add(new PdfNumber(f11));
                pdfarray2.add(new PdfNumber(f12));
                obj = pdfarray2;
                PdfArray pdfarray3 = new PdfArray();
                pdfarray3.add(new PdfNumber(f2));
                pdfarray3.add(new PdfNumber(f1));
                pdfarray3.add(new PdfNumber(f3));
                pdfarray3.add(new PdfNumber(f5));
                pdfarray3.add(new PdfNumber(f4));
                pdfarray3.add(new PdfNumber(f6));
                pdfarray3.add(new PdfNumber(f8));
                pdfarray3.add(new PdfNumber(f7));
                pdfarray3.add(new PdfNumber(f9));
                pdfdictionary.put(PdfName.MATRIX, pdfarray3);
            }
            pdfdictionary.put(PdfName.WHITEPOINT, ((PdfObject) (obj)));
            pdfarray.add(pdfdictionary);
        }
        return pdfarray;
    }

    Image getImage()
        throws IOException
    {
        readPng();
        try
        {
            int i = 0;
            int j = 0;
            palShades = false;
            if(trans != null)
            {
                int k = 0;
                do
                {
                    if(k >= trans.length)
                        break;
                    int l = trans[k] & 0xff;
                    if(l == 0)
                    {
                        i++;
                        j = k;
                    }
                    if(l != 0 && l != 255)
                    {
                        palShades = true;
                        break;
                    }
                    k++;
                } while(true);
            }
            if((colorType & 4) != 0)
                palShades = true;
            genBWMask = !palShades && (i > 1 || transRedGray >= 0);
            if(!palShades && !genBWMask && i == 1)
                additional.put(PdfName.MASK, new PdfLiteral("[" + j + " " + j + "]"));
            boolean flag = interlaceMethod == 1 || bitDepth == 16 || (colorType & 4) != 0 || palShades || genBWMask;
            switch(colorType)
            {
            case 0: // '\0'
                inputBands = 1;
                break;

            case 2: // '\002'
                inputBands = 3;
                break;

            case 3: // '\003'
                inputBands = 1;
                break;

            case 4: // '\004'
                inputBands = 2;
                break;

            case 6: // '\006'
                inputBands = 4;
                break;
            }
            if(flag)
                decodeIdat();
            int i1 = inputBands;
            if((colorType & 4) != 0)
                i1--;
            int j1 = bitDepth;
            if(j1 == 16)
                j1 = 8;
            Object obj;
            if(image != null)
            {
                if(colorType == 3)
                    obj = new ImgRaw(width, height, i1, j1, image);
                else
                    obj = Image.getInstance(width, height, i1, j1, image);
            } else
            {
                obj = new ImgRaw(width, height, i1, j1, idat.toByteArray());
                ((Image) (obj)).setDeflated(true);
                PdfDictionary pdfdictionary = new PdfDictionary();
                pdfdictionary.put(PdfName.BITSPERCOMPONENT, new PdfNumber(bitDepth));
                pdfdictionary.put(PdfName.PREDICTOR, new PdfNumber(15));
                pdfdictionary.put(PdfName.COLUMNS, new PdfNumber(width));
                pdfdictionary.put(PdfName.COLORS, new PdfNumber(colorType != 3 && (colorType & 2) != 0 ? 3 : 1));
                additional.put(PdfName.DECODEPARMS, pdfdictionary);
            }
            if(additional.get(PdfName.COLORSPACE) == null)
                additional.put(PdfName.COLORSPACE, getColorspace());
            if(intent != null)
                additional.put(PdfName.INTENT, intent);
            if(additional.size() > 0)
                ((Image) (obj)).setAdditional(additional);
            if(icc_profile != null)
                ((Image) (obj)).tagICC(icc_profile);
            if(palShades)
            {
                Image image1 = Image.getInstance(width, height, 1, 8, smask);
                image1.makeMask();
                ((Image) (obj)).setImageMask(image1);
            }
            if(genBWMask)
            {
                Image image2 = Image.getInstance(width, height, 1, 1, smask);
                image2.makeMask();
                ((Image) (obj)).setImageMask(image2);
            }
            ((Image) (obj)).setDpi(dpiX, dpiY);
            ((Image) (obj)).setXYRatio(XYRatio);
            ((Image) (obj)).setOriginalType(2);
            return ((Image) (obj));
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    void decodeIdat()
    {
        int i = bitDepth;
        if(i == 16)
            i = 8;
        int j = -1;
        bytesPerPixel = bitDepth != 16 ? 1 : 2;
        switch(colorType)
        {
        case 0: // '\0'
            j = ((i * width + 7) / 8) * height;
            break;

        case 2: // '\002'
            j = width * 3 * height;
            bytesPerPixel *= 3;
            break;

        case 3: // '\003'
            if(interlaceMethod == 1)
                j = ((i * width + 7) / 8) * height;
            bytesPerPixel = 1;
            break;

        case 4: // '\004'
            j = width * height;
            bytesPerPixel *= 2;
            break;

        case 6: // '\006'
            j = width * 3 * height;
            bytesPerPixel *= 4;
            break;
        }
        if(j >= 0)
            image = new byte[j];
        if(palShades)
            smask = new byte[width * height];
        else
        if(genBWMask)
            smask = new byte[((width + 7) / 8) * height];
        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(idat.getBuf(), 0, idat.size());
        InflaterInputStream inflaterinputstream = new InflaterInputStream(bytearrayinputstream, new Inflater());
        dataStream = new DataInputStream(inflaterinputstream);
        if(interlaceMethod != 1)
        {
            decodePass(0, 0, 1, 1, width, height);
        } else
        {
            decodePass(0, 0, 8, 8, (width + 7) / 8, (height + 7) / 8);
            decodePass(4, 0, 8, 8, (width + 3) / 8, (height + 7) / 8);
            decodePass(0, 4, 4, 8, (width + 3) / 4, (height + 3) / 8);
            decodePass(2, 0, 4, 4, (width + 1) / 4, (height + 3) / 4);
            decodePass(0, 2, 2, 4, (width + 1) / 2, (height + 1) / 4);
            decodePass(1, 0, 2, 2, width / 2, (height + 1) / 2);
            decodePass(0, 1, 1, 2, width, height / 2);
        }
    }

    void decodePass(int i, int j, int k, int l, int i1, int j1)
    {
        if(i1 == 0 || j1 == 0)
            return;
        int k1 = (inputBands * i1 * bitDepth + 7) / 8;
        byte abyte0[] = new byte[k1];
        byte abyte1[] = new byte[k1];
        int l1 = 0;
        for(int i2 = j; l1 < j1; i2 += l)
        {
            int j2 = 0;
            try
            {
                j2 = dataStream.read();
                dataStream.readFully(abyte0, 0, k1);
            }
            catch(Exception exception) { }
            switch(j2)
            {
            case 1: // '\001'
                decodeSubFilter(abyte0, k1, bytesPerPixel);
                break;

            case 2: // '\002'
                decodeUpFilter(abyte0, abyte1, k1);
                break;

            case 3: // '\003'
                decodeAverageFilter(abyte0, abyte1, k1, bytesPerPixel);
                break;

            case 4: // '\004'
                decodePaethFilter(abyte0, abyte1, k1, bytesPerPixel);
                break;

            default:
                throw new RuntimeException("PNG filter unknown.");

            case 0: // '\0'
                break;
            }
            processPixels(abyte0, i, k, i2, i1);
            byte abyte2[] = abyte1;
            abyte1 = abyte0;
            abyte0 = abyte2;
            l1++;
        }

    }

    void processPixels(byte abyte0[], int i, int j, int k, int l)
    {
        int ai[] = getPixel(abyte0);
        byte byte0 = 0;
        switch(colorType)
        {
        case 0: // '\0'
        case 3: // '\003'
        case 4: // '\004'
            byte0 = 1;
            break;

        case 2: // '\002'
        case 6: // '\006'
            byte0 = 3;
            break;
        }
        if(image != null)
        {
            int k2 = i;
            int i4 = (byte0 * width * (bitDepth != 16 ? bitDepth : 8) + 7) / 8;
            for(int i1 = 0; i1 < l; i1++)
            {
                setPixel(image, ai, inputBands * i1, byte0, k2, k, bitDepth, i4);
                k2 += j;
            }

        }
        if(palShades)
        {
            if((colorType & 4) != 0)
            {
                if(bitDepth == 16)
                {
                    for(int j4 = 0; j4 < l; j4++)
                        ai[j4 * inputBands + byte0] >>>= 8;

                }
                int k4 = width;
                int l2 = i;
                for(int j1 = 0; j1 < l; j1++)
                {
                    setPixel(smask, ai, inputBands * j1 + byte0, 1, l2, k, 8, k4);
                    l2 += j;
                }

            } else
            {
                int l4 = width;
                int ai1[] = new int[1];
                int i3 = i;
                for(int k1 = 0; k1 < l; k1++)
                {
                    int l5 = ai[k1];
                    if(l5 < trans.length)
                        ai1[0] = trans[l5];
                    else
                        ai1[0] = 255;
                    setPixel(smask, ai1, 0, 1, i3, k, 8, l4);
                    i3 += j;
                }

            }
        } else
        if(genBWMask)
            switch(colorType)
            {
            case 1: // '\001'
            default:
                break;

            case 3: // '\003'
                int i5 = (width + 7) / 8;
                int ai2[] = new int[1];
                int j3 = i;
                for(int l1 = 0; l1 < l; l1++)
                {
                    int i6 = ai[l1];
                    ai2[0] = i6 >= trans.length || trans[i6] != 0 ? 0 : 1;
                    setPixel(smask, ai2, 0, 1, j3, k, 1, i5);
                    j3 += j;
                }

                break;

            case 0: // '\0'
                int j5 = (width + 7) / 8;
                int ai3[] = new int[1];
                int k3 = i;
                for(int i2 = 0; i2 < l; i2++)
                {
                    int j6 = ai[i2];
                    ai3[0] = j6 != transRedGray ? 0 : 1;
                    setPixel(smask, ai3, 0, 1, k3, k, 1, j5);
                    k3 += j;
                }

                break;

            case 2: // '\002'
                int k5 = (width + 7) / 8;
                int ai4[] = new int[1];
                int l3 = i;
                for(int j2 = 0; j2 < l; j2++)
                {
                    int k6 = inputBands * j2;
                    ai4[0] = ai[k6] != transRedGray || ai[k6 + 1] != transGreen || ai[k6 + 2] != transBlue ? 0 : 1;
                    setPixel(smask, ai4, 0, 1, l3, k, 1, k5);
                    l3 += j;
                }

                break;
            }
    }

    static int getPixel(byte abyte0[], int i, int j, int k, int l)
    {
        if(k == 8)
        {
            int i1 = l * j + i;
            return abyte0[i1] & 0xff;
        } else
        {
            int j1 = l * j + i / (8 / k);
            int k1 = abyte0[j1] >> 8 - k * (i % (8 / k)) - k;
            return k1 & (1 << k) - 1;
        }
    }

    static void setPixel(byte abyte0[], int ai[], int i, int j, int k, int l, int i1, int j1)
    {
        if(i1 == 8)
        {
            int k1 = j1 * l + j * k;
            for(int j2 = 0; j2 < j; j2++)
                abyte0[k1 + j2] = (byte)ai[j2 + i];

        } else
        if(i1 == 16)
        {
            int l1 = j1 * l + j * k;
            for(int k2 = 0; k2 < j; k2++)
                abyte0[l1 + k2] = (byte)(ai[k2 + i] >>> 8);

        } else
        {
            int i2 = j1 * l + k / (8 / i1);
            int l2 = ai[i] << 8 - i1 * (k % (8 / i1)) - i1;
            abyte0[i2] |= l2;
        }
    }

    int[] getPixel(byte abyte0[])
    {
        switch(bitDepth)
        {
        case 8: // '\b'
            int ai[] = new int[abyte0.length];
            for(int i = 0; i < ai.length; i++)
                ai[i] = abyte0[i] & 0xff;

            return ai;

        case 16: // '\020'
            int ai1[] = new int[abyte0.length / 2];
            for(int j = 0; j < ai1.length; j++)
                ai1[j] = ((abyte0[j * 2] & 0xff) << 8) + (abyte0[j * 2 + 1] & 0xff);

            return ai1;
        }
        int ai2[] = new int[(abyte0.length * 8) / bitDepth];
        int k = 0;
        int l = 8 / bitDepth;
        int i1 = (1 << bitDepth) - 1;
        for(int j1 = 0; j1 < abyte0.length; j1++)
        {
            for(int k1 = l - 1; k1 >= 0; k1--)
                ai2[k++] = abyte0[j1] >>> bitDepth * k1 & i1;

        }

        return ai2;
    }

    private static void decodeSubFilter(byte abyte0[], int i, int j)
    {
        for(int k = j; k < i; k++)
        {
            int l = abyte0[k] & 0xff;
            l += abyte0[k - j] & 0xff;
            abyte0[k] = (byte)l;
        }

    }

    private static void decodeUpFilter(byte abyte0[], byte abyte1[], int i)
    {
        for(int j = 0; j < i; j++)
        {
            int k = abyte0[j] & 0xff;
            int l = abyte1[j] & 0xff;
            abyte0[j] = (byte)(k + l);
        }

    }

    private static void decodeAverageFilter(byte abyte0[], byte abyte1[], int i, int j)
    {
        for(int l1 = 0; l1 < j; l1++)
        {
            int k = abyte0[l1] & 0xff;
            int j1 = abyte1[l1] & 0xff;
            abyte0[l1] = (byte)(k + j1 / 2);
        }

        for(int i2 = j; i2 < i; i2++)
        {
            int l = abyte0[i2] & 0xff;
            int i1 = abyte0[i2 - j] & 0xff;
            int k1 = abyte1[i2] & 0xff;
            abyte0[i2] = (byte)(l + (i1 + k1) / 2);
        }

    }

    private static int paethPredictor(int i, int j, int k)
    {
        int l = (i + j) - k;
        int i1 = Math.abs(l - i);
        int j1 = Math.abs(l - j);
        int k1 = Math.abs(l - k);
        if(i1 <= j1 && i1 <= k1)
            return i;
        if(j1 <= k1)
            return j;
        else
            return k;
    }

    private static void decodePaethFilter(byte abyte0[], byte abyte1[], int i, int j)
    {
        for(int i2 = 0; i2 < j; i2++)
        {
            int k = abyte0[i2] & 0xff;
            int j1 = abyte1[i2] & 0xff;
            abyte0[i2] = (byte)(k + j1);
        }

        for(int j2 = j; j2 < i; j2++)
        {
            int l = abyte0[j2] & 0xff;
            int i1 = abyte0[j2 - j] & 0xff;
            int k1 = abyte1[j2] & 0xff;
            int l1 = abyte1[j2 - j] & 0xff;
            abyte0[j2] = (byte)(l + paethPredictor(i1, k1, l1));
        }

    }

    public static final int getInt(InputStream inputstream)
        throws IOException
    {
        return (inputstream.read() << 24) + (inputstream.read() << 16) + (inputstream.read() << 8) + inputstream.read();
    }

    public static final int getWord(InputStream inputstream)
        throws IOException
    {
        return (inputstream.read() << 8) + inputstream.read();
    }

    public static final String getString(InputStream inputstream)
        throws IOException
    {
        StringBuffer stringbuffer = new StringBuffer();
        for(int i = 0; i < 4; i++)
            stringbuffer.append((char)inputstream.read());

        return stringbuffer.toString();
    }

    public static final int PNGID[] = {
        137, 80, 78, 71, 13, 10, 26, 10
    };
    public static final String IHDR = "IHDR";
    public static final String PLTE = "PLTE";
    public static final String IDAT = "IDAT";
    public static final String IEND = "IEND";
    public static final String tRNS = "tRNS";
    public static final String pHYs = "pHYs";
    public static final String gAMA = "gAMA";
    public static final String cHRM = "cHRM";
    public static final String sRGB = "sRGB";
    public static final String iCCP = "iCCP";
    private static final int TRANSFERSIZE = 4096;
    private static final int PNG_FILTER_NONE = 0;
    private static final int PNG_FILTER_SUB = 1;
    private static final int PNG_FILTER_UP = 2;
    private static final int PNG_FILTER_AVERAGE = 3;
    private static final int PNG_FILTER_PAETH = 4;
    private static final PdfName intents[];
    InputStream is;
    DataInputStream dataStream;
    int width;
    int height;
    int bitDepth;
    int colorType;
    int compressionMethod;
    int filterMethod;
    int interlaceMethod;
    PdfDictionary additional;
    byte image[];
    byte smask[];
    byte trans[];
    NewByteArrayOutputStream idat;
    int dpiX;
    int dpiY;
    float XYRatio;
    boolean genBWMask;
    boolean palShades;
    int transRedGray;
    int transGreen;
    int transBlue;
    int inputBands;
    int bytesPerPixel;
    byte colorTable[];
    float gamma;
    boolean hasCHRM;
    float xW;
    float yW;
    float xR;
    float yR;
    float xG;
    float yG;
    float xB;
    float yB;
    PdfName intent;
    ICC_Profile icc_profile;

    static 
    {
        intents = (new PdfName[] {
            PdfName.PERCEPTUAL, PdfName.RELATIVECOLORIMETRIC, PdfName.SATURATION, PdfName.ABSOLUTECOLORIMETRIC
        });
    }
}
