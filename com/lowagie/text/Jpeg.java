// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.awt.color.ICC_Profile;
import java.io.*;
import java.net.URL;

// Referenced classes of package com.lowagie.text:
//            Image, BadElementException, Utilities

public class Jpeg extends Image
{

    Jpeg(Image image)
    {
        super(image);
    }

    public Jpeg(URL url)
        throws BadElementException, IOException
    {
        super(url);
        processParameters();
    }

    public Jpeg(byte abyte0[])
        throws BadElementException, IOException
    {
        super((URL)null);
        rawData = abyte0;
        originalData = abyte0;
        processParameters();
    }

    public Jpeg(byte abyte0[], float f, float f1)
        throws BadElementException, IOException
    {
        this(abyte0);
        scaledWidth = f;
        scaledHeight = f1;
    }

    private static final int getShort(InputStream inputstream)
        throws IOException
    {
        return (inputstream.read() << 8) + inputstream.read();
    }

    private static final int marker(int i)
    {
        for(int j = 0; j < VALID_MARKERS.length; j++)
            if(i == VALID_MARKERS[j])
                return 0;

        for(int k = 0; k < NOPARAM_MARKERS.length; k++)
            if(i == NOPARAM_MARKERS[k])
                return 2;

        for(int l = 0; l < UNSUPPORTED_MARKERS.length; l++)
            if(i == UNSUPPORTED_MARKERS[l])
                return 1;

        return -1;
    }

    private void processParameters()
        throws BadElementException, IOException
    {
        Object obj;
        type = 32;
        originalType = 1;
        obj = null;
        String s;
        if(rawData == null)
        {
            obj = url.openStream();
            s = url.toString();
        } else
        {
            obj = new ByteArrayInputStream(rawData);
            s = "Byte array";
        }
        if(((InputStream) (obj)).read() != 255 || ((InputStream) (obj)).read() != 216)
            throw new BadElementException(s + " is not a valid JPEG-file.");
        boolean flag = true;
        do
        {
            int k1;
            do
            {
                k1 = ((InputStream) (obj)).read();
                if(k1 < 0)
                    throw new IOException("Premature EOF while reading JPG.");
            } while(k1 != 255);
            int l1 = ((InputStream) (obj)).read();
            if(flag && l1 == 224)
            {
                flag = false;
                int k = getShort(((InputStream) (obj)));
                if(k < 16)
                {
                    Utilities.skip(((InputStream) (obj)), k - 2);
                } else
                {
                    byte abyte1[] = new byte[JFIF_ID.length];
                    int j2 = ((InputStream) (obj)).read(abyte1);
                    if(j2 != abyte1.length)
                        throw new BadElementException(s + " corrupted JFIF marker.");
                    boolean flag1 = true;
                    int j3 = 0;
                    do
                    {
                        if(j3 >= abyte1.length)
                            break;
                        if(abyte1[j3] != JFIF_ID[j3])
                        {
                            flag1 = false;
                            break;
                        }
                        j3++;
                    } while(true);
                    if(!flag1)
                    {
                        Utilities.skip(((InputStream) (obj)), k - 2 - abyte1.length);
                    } else
                    {
                        Utilities.skip(((InputStream) (obj)), 2);
                        int k3 = ((InputStream) (obj)).read();
                        int i4 = getShort(((InputStream) (obj)));
                        int j4 = getShort(((InputStream) (obj)));
                        if(k3 == 1)
                        {
                            dpiX = i4;
                            dpiY = j4;
                        } else
                        if(k3 == 2)
                        {
                            dpiX = (int)((float)i4 * 2.54F + 0.5F);
                            dpiY = (int)((float)j4 * 2.54F + 0.5F);
                        }
                        Utilities.skip(((InputStream) (obj)), k - 2 - abyte1.length - 7);
                    }
                }
                continue;
            }
            if(l1 == 238)
            {
                int l = getShort(((InputStream) (obj))) - 2;
                byte abyte2[] = new byte[l];
                for(int k2 = 0; k2 < l; k2++)
                    abyte2[k2] = (byte)((InputStream) (obj)).read();

                if(abyte2.length >= 12)
                {
                    String s1 = new String(abyte2, 0, 5, "ISO-8859-1");
                    if(s1.equals("Adobe"))
                        invert = true;
                }
                continue;
            }
            if(l1 == 226)
            {
                int i1 = getShort(((InputStream) (obj))) - 2;
                byte abyte3[] = new byte[i1];
                for(int l2 = 0; l2 < i1; l2++)
                    abyte3[l2] = (byte)((InputStream) (obj)).read();

                if(abyte3.length >= 14)
                {
                    String s2 = new String(abyte3, 0, 11, "ISO-8859-1");
                    if(s2.equals("ICC_PROFILE"))
                    {
                        int i3 = abyte3[12] & 0xff;
                        int l3 = abyte3[13] & 0xff;
                        if(icc == null)
                            icc = new byte[l3][];
                        icc[i3 - 1] = abyte3;
                    }
                }
                continue;
            }
            flag = false;
            int i2 = marker(l1);
            if(i2 == 0)
            {
                Utilities.skip(((InputStream) (obj)), 2);
                if(((InputStream) (obj)).read() != 8)
                    throw new BadElementException(s + " must have 8 bits per component.");
                scaledHeight = getShort(((InputStream) (obj)));
                setTop(scaledHeight);
                scaledWidth = getShort(((InputStream) (obj)));
                setRight(scaledWidth);
                colorspace = ((InputStream) (obj)).read();
                bpc = 8;
                break;
            }
            if(i2 == 1)
                throw new BadElementException(s + ": unsupported JPEG marker: " + l1);
            if(i2 != 2)
                Utilities.skip(((InputStream) (obj)), getShort(((InputStream) (obj))) - 2);
        } while(true);
        if(obj != null)
            ((InputStream) (obj)).close();
        break MISSING_BLOCK_LABEL_793;
        Exception exception;
        exception;
        if(obj != null)
            ((InputStream) (obj)).close();
        throw exception;
        plainWidth = getWidth();
        plainHeight = getHeight();
        if(icc != null)
        {
            int i = 0;
            for(int j = 0; j < icc.length; j++)
            {
                if(icc[j] == null)
                {
                    icc = (byte[][])null;
                    return;
                }
                i += icc[j].length - 14;
            }

            byte abyte0[] = new byte[i];
            i = 0;
            for(int j1 = 0; j1 < icc.length; j1++)
            {
                System.arraycopy(icc[j1], 14, abyte0, i, icc[j1].length - 14);
                i += icc[j1].length - 14;
            }

            ICC_Profile icc_profile = ICC_Profile.getInstance(abyte0);
            tagICC(icc_profile);
            icc = (byte[][])null;
        }
        return;
    }

    public static final int NOT_A_MARKER = -1;
    public static final int VALID_MARKER = 0;
    public static final int VALID_MARKERS[] = {
        192, 193, 194
    };
    public static final int UNSUPPORTED_MARKER = 1;
    public static final int UNSUPPORTED_MARKERS[] = {
        195, 197, 198, 199, 200, 201, 202, 203, 205, 206, 
        207
    };
    public static final int NOPARAM_MARKER = 2;
    public static final int NOPARAM_MARKERS[] = {
        208, 209, 210, 211, 212, 213, 214, 215, 216, 1
    };
    public static final int M_APP0 = 224;
    public static final int M_APP2 = 226;
    public static final int M_APPE = 238;
    public static final byte JFIF_ID[] = {
        74, 70, 73, 70, 0
    };
    private byte icc[][];

}
