// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DialFrame.java

package org.jfree.chart.plot.dial;

import java.awt.Shape;
import java.awt.geom.Rectangle2D;

// Referenced classes of package org.jfree.chart.plot.dial:
//            DialLayer

public interface DialFrame
    extends DialLayer
{

    public abstract Shape getWindow(Rectangle2D rectangle2d);
}
