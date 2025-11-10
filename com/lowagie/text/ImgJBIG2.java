// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.net.URL;
import java.security.MessageDigest;

// Referenced classes of package com.lowagie.text:
//            Image

public class ImgJBIG2 extends Image
{

    ImgJBIG2(Image image)
    {
        super(image);
    }

    public ImgJBIG2()
    {
        super((Image)null);
    }

    public ImgJBIG2(int i, int j, byte abyte0[], byte abyte1[])
    {
        super((URL)null);
        type = 36;
        originalType = 9;
        scaledHeight = j;
        setTop(scaledHeight);
        scaledWidth = i;
        setRight(scaledWidth);
        bpc = 1;
        colorspace = 1;
        rawData = abyte0;
        plainWidth = getWidth();
        plainHeight = getHeight();
        if(abyte1 != null)
        {
            global = abyte1;
            try
            {
                MessageDigest messagedigest = MessageDigest.getInstance("MD5");
                messagedigest.update(global);
                globalHash = messagedigest.digest();
            }
            catch(Exception exception)
            {
                exception.printStackTrace();
            }
        }
    }

    public byte[] getGlobalBytes()
    {
        return global;
    }

    public byte[] getGlobalHash()
    {
        return globalHash;
    }

    private byte global[];
    private byte globalHash[];
}
