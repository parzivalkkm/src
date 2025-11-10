// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseShapes.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.Skeleton;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            ConnectorShape, FillableLine, StrokableLine, ShadowableLine

public interface LineConnectorShape
    extends ConnectorShape, FillableLine, StrokableLine, ShadowableLine
{

    public abstract void org$graphstream$ui$j2dviewer$renderer$shape$swing$LineConnectorShape$$super$configureForGroup(Backend backend, Style style, Camera camera);

    public abstract void org$graphstream$ui$j2dviewer$renderer$shape$swing$LineConnectorShape$$super$configureForElement(Backend backend, GraphicElement graphicelement, Skeleton skeleton, Camera camera);

    public abstract void configureForGroup(Backend backend, Style style, Camera camera);

    public abstract void configureForElement(Backend backend, GraphicElement graphicelement, Skeleton skeleton, Camera camera);
}
