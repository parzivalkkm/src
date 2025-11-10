// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SunJPEGEncoderAdapter.java

package org.jfree.chart.encoders;

import java.awt.image.BufferedImage;
import java.io.*;
import java.util.Iterator;
import javax.imageio.*;
import javax.imageio.stream.ImageOutputStream;

// Referenced classes of package org.jfree.chart.encoders:
//            ImageEncoder

public class SunJPEGEncoderAdapter
    implements ImageEncoder
{

    public SunJPEGEncoderAdapter()
    {
        quality = 0.95F;
    }

    public float getQuality()
    {
        return quality;
    }

    public void setQuality(float quality)
    {
        if(quality < 0.0F || quality > 1.0F)
        {
            throw new IllegalArgumentException("The 'quality' must be in the range 0.0f to 1.0f");
        } else
        {
            this.quality = quality;
            return;
        }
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
            Iterator iterator = ImageIO.getImageWritersByFormatName("jpeg");
            ImageWriter writer = (ImageWriter)iterator.next();
            ImageWriteParam p = writer.getDefaultWriteParam();
            p.setCompressionMode(2);
            p.setCompressionQuality(quality);
            ImageOutputStream ios = ImageIO.createImageOutputStream(outputStream);
            writer.setOutput(ios);
            writer.write(null, new IIOImage(bufferedImage, null, null), p);
            ios.flush();
            writer.dispose();
            ios.close();
            return;
        }
    }

    private float quality;
}
