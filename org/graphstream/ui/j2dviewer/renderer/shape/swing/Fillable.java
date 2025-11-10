// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeParts.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.*;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            ShapePaint

public interface Fillable
{

    public abstract ShapePaint fillPaint();

    public abstract void fillPaint_$eq(ShapePaint shapepaint);

    public abstract double theFillPercent();

    public abstract void theFillPercent_$eq(double d);

    public abstract Color theFillColor();

    public abstract void theFillColor_$eq(Color color);

    public abstract boolean plainFast();

    public abstract void plainFast_$eq(boolean flag);

    public abstract void fill(Graphics2D graphics2d, double d, Color color, Shape shape, Camera camera);

    public abstract void fill(Graphics2D graphics2d, Shape shape, Camera camera);

    public abstract void configureFillableForGroup(Backend backend, Style style, Camera camera);

    public abstract void configureFillableForElement(Style style, Camera camera, GraphicElement graphicelement);
}
