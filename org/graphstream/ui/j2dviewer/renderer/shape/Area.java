// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeParts.scala

package org.graphstream.ui.j2dviewer.renderer.shape;

import org.graphstream.ui.geom.Point2;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.AreaSkeleton;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.ShapeDecor;

public interface Area
{

    public abstract void org$graphstream$ui$j2dviewer$renderer$shape$Area$_setter_$theCenter_$eq(Point2 point2);

    public abstract void org$graphstream$ui$j2dviewer$renderer$shape$Area$_setter_$theSize_$eq(Point2 point2);

    public abstract Point2 theCenter();

    public abstract Point2 theSize();

    public abstract boolean fit();

    public abstract void fit_$eq(boolean flag);

    public abstract void configureAreaForGroup(Style style, Camera camera);

    public abstract void configureAreaForElement(Backend backend, Camera camera, AreaSkeleton areaskeleton, GraphicElement graphicelement, ShapeDecor shapedecor);
}
