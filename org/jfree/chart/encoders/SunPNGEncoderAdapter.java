// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SunPNGEncoderAdapter.java

package org.jfree.chart.encoders;

import java.awt.image.BufferedImage;
import java.io.*;
import javax.imageio.ImageIO;

// Referenced classes of package org.jfree.chart.encoders:
//            ImageEncoder

public class SunPNGEncoderAdapter
    implements ImageEncoder
{

    public SunPNGEncoderAdapter()
    {
    }

    public float getQuality()
    {
        return 0.0F;
    }

    public void setQuality(float f)
    {
    }

    public boolean isEncodingAlpha()
    {
        return false;
    }

    public void setEncodingAlpha(boolean flag)
    {
    }

    public byte[] encode(BufferedImage bufferedImage)
        throws IOException
    {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        encode(bufferedImage, ((OutputStream) (outputStream)));
        return outputStream.toByteArray();
    }

    public void encode(BufferedImage bufferedImage, OutputStream outputStream)
        throws IOException
    {
        if(bufferedImage == null)
            throw new IllegalArgumentException("Null 'image' argument.");
        if(outputStream == null)
        {
            throw new IllegalArgumentException("Null 'outputStream' argument.");
        } else
        {
            ImageIO.write(bufferedImage, "png", outputStream);
            return;
        }
    }
}
