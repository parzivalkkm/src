// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Backend.scala

package org.graphstream.ui.j2dviewer;

import java.awt.Container;
import java.awt.Graphics2D;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.StyleGroup;
import org.graphstream.ui.j2dviewer.renderer.GraphBackgroundRenderer;
import org.graphstream.ui.j2dviewer.renderer.shape.Shape;

public abstract class Backend
{

    public abstract void open(Container container);

    public abstract void close();

    public abstract void prepareNewFrame(Graphics2D graphics2d);

    public abstract Point3 transform(double d, double d1, double d2);

    public abstract Point3 inverseTransform(double d, double d1, double d2);

    public abstract Point3 transform(Point3 point3);

    public abstract Point3 inverseTransform(Point3 point3);

    public abstract void pushTransform();

    public abstract void beginTransform();

    public abstract void setIdentity();

    public abstract void translate(double d, double d1, double d2);

    public abstract void rotate(double d, double d1, double d2, double d3);

    public abstract void scale(double d, double d1, double d2);

    public abstract void endTransform();

    public abstract void popTransform();

    public abstract void setAntialias(boolean flag);

    public abstract void setQuality(boolean flag);

    public abstract Graphics2D graphics2D();

    public abstract Shape chooseNodeShape(Shape shape, StyleGroup stylegroup);

    public abstract Shape chooseEdgeShape(Shape shape, StyleGroup stylegroup);

    public abstract Shape chooseEdgeArrowShape(Shape shape, StyleGroup stylegroup);

    public abstract Shape chooseSpriteShape(Shape shape, StyleGroup stylegroup);

    public abstract GraphBackgroundRenderer chooseGraphBackgroundRenderer();

    public abstract Container drawingSurface();

    public Backend()
    {
    }
}
