// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeParts.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.*;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Camera;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            ShapeStroke

public interface Strokable
{

    public abstract Color strokeColor();

    public abstract void strokeColor_$eq(Color color);

    public abstract ShapeStroke theStroke();

    public abstract void theStroke_$eq(ShapeStroke shapestroke);

    public abstract double theStrokeWidth();

    public abstract void theStrokeWidth_$eq(double d);

    public abstract void stroke(Graphics2D graphics2d, Shape shape);

    public abstract void configureStrokableForGroup(Style style, Camera camera);
}
