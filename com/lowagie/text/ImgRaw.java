// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.net.URL;

// Referenced classes of package com.lowagie.text:
//            Image, BadElementException

public class ImgRaw extends Image
{

    ImgRaw(Image image)
    {
        super(image);
    }

    public ImgRaw(int i, int j, int k, int l, byte abyte0[])
        throws BadElementException
    {
        super((URL)null);
        type = 34;
        scaledHeight = j;
        setTop(scaledHeight);
        scaledWidth = i;
        setRight(scaledWidth);
        if(k != 1 && k != 3 && k != 4)
            throw new BadElementException("Components must be 1, 3, or 4.");
        if(l != 1 && l != 2 && l != 4 && l != 8)
        {
            throw new BadElementException("Bits-per-component must be 1, 2, 4, or 8.");
        } else
        {
            colorspace = k;
            bpc = l;
            rawData = abyte0;
            plainWidth = getWidth();
            plainHeight = getHeight();
            return;
        }
    }
}
