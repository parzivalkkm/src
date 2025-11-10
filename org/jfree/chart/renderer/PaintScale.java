// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PaintScale.java

package org.jfree.chart.renderer;

import java.awt.Paint;

public interface PaintScale
{

    public abstract double getLowerBound();

    public abstract double getUpperBound();

    public abstract Paint getPaint(double d);
}
