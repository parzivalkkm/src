// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapePaint.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.Color;
import java.awt.Paint;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            ShapePaint

public abstract class ShapeColorPaint extends ShapePaint
{

    public abstract Paint paint(double d, Color color);

    public ShapeColorPaint()
    {
    }
}
