// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import com.lowagie.text.pdf.codec.TIFFFaxDecoder;
import java.net.URL;

// Referenced classes of package com.lowagie.text:
//            Image, BadElementException

public class ImgCCITT extends Image
{

    ImgCCITT(Image image)
    {
        super(image);
    }

    public ImgCCITT(int i, int j, boolean flag, int k, int l, byte abyte0[])
        throws BadElementException
    {
        super((URL)null);
        if(k != 256 && k != 257 && k != 258)
            throw new BadElementException("The CCITT compression type must be CCITTG4, CCITTG3_1D or CCITTG3_2D");
        if(flag)
            TIFFFaxDecoder.reverseBits(abyte0);
        type = 34;
        scaledHeight = j;
        setTop(scaledHeight);
        scaledWidth = i;
        setRight(scaledWidth);
        colorspace = l;
        bpc = k;
        rawData = abyte0;
        plainWidth = getWidth();
        plainHeight = getHeight();
    }
}
