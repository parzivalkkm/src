// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Drawable.java

package org.jfree.ui;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

public interface Drawable
{

    public abstract void draw(Graphics2D graphics2d, Rectangle2D rectangle2d);
}
