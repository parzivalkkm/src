// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeParts.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.Graphics2D;
import java.awt.Shape;
import org.graphstream.ui.geom.Point2;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Camera;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            ShapePaint

public interface Shadowable
{

    public abstract void org$graphstream$ui$j2dviewer$renderer$shape$swing$Shadowable$_setter_$theShadowWidth_$eq(Point2 point2);

    public abstract void org$graphstream$ui$j2dviewer$renderer$shape$swing$Shadowable$_setter_$theShadowOff_$eq(Point2 point2);

    public abstract ShapePaint shadowPaint();

    public abstract void shadowPaint_$eq(ShapePaint shapepaint);

    public abstract Point2 theShadowWidth();

    public abstract Point2 theShadowOff();

    public abstract void shadowWidth(double d, double d1);

    public abstract void shadowOffset(double d, double d1);

    public abstract void cast(Graphics2D graphics2d, Shape shape);

    public abstract void configureShadowableForGroup(Style style, Camera camera);
}
