// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.codec;

import com.lowagie.text.*;
import com.lowagie.text.pdf.RandomAccessFileOrArray;

// Referenced classes of package com.lowagie.text.pdf.codec:
//            JBIG2SegmentReader

public class JBIG2Image
{

    public JBIG2Image()
    {
    }

    public static byte[] getGlobalSegment(RandomAccessFileOrArray randomaccessfileorarray)
    {
        try
        {
            JBIG2SegmentReader jbig2segmentreader = new JBIG2SegmentReader(randomaccessfileorarray);
            jbig2segmentreader.read();
            return jbig2segmentreader.getGlobal(true);
        }
        catch(Exception exception)
        {
            return null;
        }
    }

    public static Image getJbig2Image(RandomAccessFileOrArray randomaccessfileorarray, int i)
    {
        if(i < 1)
            throw new IllegalArgumentException("The page number must be >= 1.");
        try
        {
            JBIG2SegmentReader jbig2segmentreader = new JBIG2SegmentReader(randomaccessfileorarray);
            jbig2segmentreader.read();
            JBIG2SegmentReader.JBIG2Page jbig2page = jbig2segmentreader.getPage(i);
            ImgJBIG2 imgjbig2 = new ImgJBIG2(jbig2page.pageBitmapWidth, jbig2page.pageBitmapHeight, jbig2page.getData(true), jbig2segmentreader.getGlobal(true));
            return imgjbig2;
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public static int getNumberOfPages(RandomAccessFileOrArray randomaccessfileorarray)
    {
        try
        {
            JBIG2SegmentReader jbig2segmentreader = new JBIG2SegmentReader(randomaccessfileorarray);
            jbig2segmentreader.read();
            return jbig2segmentreader.numberOfPages();
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }
}
