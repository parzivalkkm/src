// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImageEncoder.java

package org.jfree.chart.encoders;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.OutputStream;

public interface ImageEncoder
{

    public abstract byte[] encode(BufferedImage bufferedimage)
        throws IOException;

    public abstract void encode(BufferedImage bufferedimage, OutputStream outputstream)
        throws IOException;

    public abstract float getQuality();

    public abstract void setQuality(float f);

    public abstract boolean isEncodingAlpha();

    public abstract void setEncodingAlpha(boolean flag);
}
