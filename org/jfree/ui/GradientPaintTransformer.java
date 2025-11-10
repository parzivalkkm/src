// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GradientPaintTransformer.java

package org.jfree.ui;

import java.awt.GradientPaint;
import java.awt.Shape;

public interface GradientPaintTransformer
{

    public abstract GradientPaint transform(GradientPaint gradientpaint, Shape shape);
}
