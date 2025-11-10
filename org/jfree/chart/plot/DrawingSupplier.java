// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DrawingSupplier.java

package org.jfree.chart.plot;

import java.awt.*;

public interface DrawingSupplier
{

    public abstract Paint getNextPaint();

    public abstract Paint getNextOutlinePaint();

    public abstract Paint getNextFillPaint();

    public abstract Stroke getNextStroke();

    public abstract Stroke getNextOutlineStroke();

    public abstract Shape getNextShape();
}
