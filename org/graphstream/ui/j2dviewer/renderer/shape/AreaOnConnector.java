// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeParts.scala

package org.graphstream.ui.j2dviewer.renderer.shape;

import org.graphstream.ui.graphicGraph.GraphicEdge;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Camera;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape:
//            Area, OnConnector

public interface AreaOnConnector
    extends Area, OnConnector
{

    public abstract GraphicEdge theEdge();

    public abstract void theEdge_$eq(GraphicEdge graphicedge);

    public abstract void configureAreaOnConnectorForGroup(Style style, Camera camera);

    public abstract void configureAreaOnConnectorForElement(GraphicEdge graphicedge, Style style, Camera camera);
}
