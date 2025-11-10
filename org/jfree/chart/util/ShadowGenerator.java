// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShadowGenerator.java

package org.jfree.chart.util;

import java.awt.image.BufferedImage;

public interface ShadowGenerator
{

    public abstract BufferedImage createDropShadow(BufferedImage bufferedimage);

    public abstract int calculateOffsetX();

    public abstract int calculateOffsetY();
}
