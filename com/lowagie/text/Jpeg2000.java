// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.io.*;
import java.net.URL;

// Referenced classes of package com.lowagie.text:
//            Image, BadElementException, Utilities

public class Jpeg2000 extends Image
{

    Jpeg2000(Image image)
    {
        super(image);
    }

    public Jpeg2000(URL url)
        throws BadElementException, IOException
    {
        super(url);
        processParameters();
    }

    public Jpeg2000(byte abyte0[])
        throws BadElementException, IOException
    {
        super((URL)null);
        rawData = abyte0;
        originalData = abyte0;
        processParameters();
    }

    public Jpeg2000(byte abyte0[], float f, float f1)
        throws BadElementException, IOException
    {
        this(abyte0);
        scaledWidth = f;
        scaledHeight = f1;
    }

    private int cio_read(int i)
        throws IOException
    {
        int j = 0;
        for(int k = i - 1; k >= 0; k--)
            j += inp.read() << (k << 3);

        return j;
    }

    public void jp2_read_boxhdr()
        throws IOException
    {
        boxLength = cio_read(4);
        boxType = cio_read(4);
        if(boxLength == 1)
        {
            if(cio_read(4) != 0)
                throw new IOException("Cannot handle box sizes higher than 2^32");
            boxLength = cio_read(4);
            if(boxLength == 0)
                throw new IOException("Unsupported box size == 0");
        } else
        if(boxLength == 0)
            throw new IOException("Unsupported box size == 0");
    }

    private void processParameters()
        throws IOException
    {
        type = 33;
        originalType = 8;
        inp = null;
        try
        {
            if(rawData == null)
            {
                inp = url.openStream();
                String s = url.toString();
            } else
            {
                inp = new ByteArrayInputStream(rawData);
                String s1 = "Byte array";
            }
            boxLength = cio_read(4);
            if(boxLength == 12)
            {
                boxType = cio_read(4);
                if(0x6a502020 != boxType)
                    throw new IOException("Expected JP Marker");
                if(0xd0a870a != cio_read(4))
                    throw new IOException("Error with JP Marker");
                jp2_read_boxhdr();
                if(0x66747970 != boxType)
                    throw new IOException("Expected FTYP Marker");
                Utilities.skip(inp, boxLength - 8);
                jp2_read_boxhdr();
                do
                    if(0x6a703268 != boxType)
                    {
                        if(boxType == 0x6a703263)
                            throw new IOException("Expected JP2H Marker");
                        Utilities.skip(inp, boxLength - 8);
                        jp2_read_boxhdr();
                    }
                while(0x6a703268 != boxType);
                jp2_read_boxhdr();
                if(0x69686472 != boxType)
                    throw new IOException("Expected IHDR Marker");
                scaledHeight = cio_read(4);
                setTop(scaledHeight);
                scaledWidth = cio_read(4);
                setRight(scaledWidth);
                bpc = -1;
            } else
            if(boxLength == 0xff4fff51)
            {
                Utilities.skip(inp, 4);
                int i = cio_read(4);
                int j = cio_read(4);
                int k = cio_read(4);
                int l = cio_read(4);
                Utilities.skip(inp, 16);
                colorspace = cio_read(2);
                bpc = 8;
                scaledHeight = j - l;
                setTop(scaledHeight);
                scaledWidth = i - k;
                setRight(scaledWidth);
            } else
            {
                throw new IOException("Not a valid Jpeg2000 file");
            }
        }
        finally
        {
            if(inp != null)
            {
                try
                {
                    inp.close();
                }
                catch(Exception exception1) { }
                inp = null;
            }
        }
        plainWidth = getWidth();
        plainHeight = getHeight();
    }

    public static final int JP2_JP = 0x6a502020;
    public static final int JP2_IHDR = 0x69686472;
    public static final int JPIP_JPIP = 0x6a706970;
    public static final int JP2_FTYP = 0x66747970;
    public static final int JP2_JP2H = 0x6a703268;
    public static final int JP2_COLR = 0x636f6c72;
    public static final int JP2_JP2C = 0x6a703263;
    public static final int JP2_URL = 0x75726c20;
    public static final int JP2_DBTL = 0x6474626c;
    public static final int JP2_BPCC = 0x62706363;
    public static final int JP2_JP2 = 0x6a703220;
    InputStream inp;
    int boxLength;
    int boxType;
}
