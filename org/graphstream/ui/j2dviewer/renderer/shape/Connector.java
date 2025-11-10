// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeParts.scala

package org.graphstream.ui.j2dviewer.renderer.shape;

import org.graphstream.ui.geom.Point2;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.GraphicEdge;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.ConnectorSkeleton;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape:
//            HasSkel

public interface Connector
    extends HasSkel
{

    public abstract GraphicEdge theEdge();

    public abstract void theEdge_$eq(GraphicEdge graphicedge);

    public abstract double theSize();

    public abstract void theSize_$eq(double d);

    public abstract Point2 theTargetSize();

    public abstract void theTargetSize_$eq(Point2 point2);

    public abstract Point2 theSourceSize();

    public abstract void theSourceSize_$eq(Point2 point2);

    public abstract boolean isDirected();

    public abstract void isDirected_$eq(boolean flag);

    public abstract Point3 fromPos();

    public abstract Point3 byPos1();

    public abstract Point3 byPos2();

    public abstract Point3 toPos();

    public abstract void configureConnectorForGroup(Style style, Camera camera);

    public abstract void configureConnectorForElement(Camera camera, GraphicEdge graphicedge, ConnectorSkeleton connectorskeleton);
}
