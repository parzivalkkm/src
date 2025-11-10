// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeParts.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.*;
import org.graphstream.ui.geom.Point2;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Camera;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            ShapeStroke

public interface ShadowableLine
{

    public abstract void org$graphstream$ui$j2dviewer$renderer$shape$swing$ShadowableLine$_setter_$theShadowOff_$eq(Point2 point2);

    public abstract ShapeStroke shadowStroke();

    public abstract void shadowStroke_$eq(ShapeStroke shapestroke);

    public abstract double theShadowWidth();

    public abstract void theShadowWidth_$eq(double d);

    public abstract Point2 theShadowOff();

    public abstract Color theShadowColor();

    public abstract void theShadowColor_$eq(Color color);

    public abstract void shadowWidth(double d);

    public abstract void shadowOffset(double d, double d1);

    public abstract void cast(Graphics2D graphics2d, Shape shape);

    public abstract void configureShadowableLineForGroup(Style style, Camera camera);
}
