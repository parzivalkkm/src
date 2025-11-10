// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KeypointPNGEncoderAdapter.java

package org.jfree.chart.encoders;

import com.keypoint.PngEncoder;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.OutputStream;

// Referenced classes of package org.jfree.chart.encoders:
//            ImageEncoder

public class KeypointPNGEncoderAdapter
    implements ImageEncoder
{

    public KeypointPNGEncoderAdapter()
    {
        quality = 9;
        encodingAlpha = false;
    }

    public float getQuality()
    {
        return (float)quality;
    }

    public void setQuality(float quality)
    {
        this.quality = (int)quality;
    }

    public boolean isEncodingAlpha()
    {
        return encodingAlpha;
    }

    public void setEncodingAlpha(boolean encodingAlpha)
    {
        this.encodingAlpha = encodingAlpha;
    }

    public byte[] encode(BufferedImage bufferedImage)
        throws IOException
    {
        if(bufferedImage == null)
        {
            throw new IllegalArgumentException("Null 'image' argument.");
        } else
        {
            PngEncoder encoder = new PngEncoder(bufferedImage, encodingAlpha, 0, quality);
            return encoder.pngEncode();
        }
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
            PngEncoder encoder = new PngEncoder(bufferedImage, encodingAlpha, 0, quality);
            outputStream.write(encoder.pngEncode());
            return;
        }
    }

    private int quality;
    private boolean encodingAlpha;
}
