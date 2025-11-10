// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EdgeRenderer.scala

package org.graphstream.ui.j2dviewer.renderer;

import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.j2dviewer.*;
import org.graphstream.ui.j2dviewer.renderer.shape.Connector;
import org.graphstream.ui.j2dviewer.renderer.shape.Shape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.AreaOnConnectorShape;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer:
//            StyleRenderer, EdgeRenderer$, ConnectorSkeleton, Skeleton$

public class EdgeRenderer extends StyleRenderer
{

    public static StyleRenderer apply(StyleGroup stylegroup, J2DGraphRenderer j2dgraphrenderer)
    {
        return EdgeRenderer$.MODULE$.apply(stylegroup, j2dgraphrenderer);
    }

    public Shape shape()
    {
        return shape;
    }

    public void shape_$eq(Shape x$1)
    {
        shape = x$1;
    }

    public AreaOnConnectorShape arrow()
    {
        return arrow;
    }

    public void arrow_$eq(AreaOnConnectorShape x$1)
    {
        arrow = x$1;
    }

    public void setupRenderingPass(Backend bck, Camera camera, boolean forShadow)
    {
        shape_$eq(bck.chooseEdgeShape(shape(), group()));
        arrow_$eq((AreaOnConnectorShape)bck.chooseEdgeArrowShape(arrow(), group()));
    }

    public void pushStyle(Backend bck, Camera camera, boolean forShadow)
    {
        shape().configureForGroup(bck, group(), camera);
        if(arrow() != null)
            arrow().configureForGroup(bck, group(), camera);
    }

    public void pushDynStyle(Backend backend, Camera camera1, GraphicElement graphicelement)
    {
    }

    public void renderElement(Backend bck, Camera camera, GraphicElement element)
    {
        GraphicEdge edge = (GraphicEdge)element;
        ConnectorSkeleton skel = getOrSetConnectorSkeleton(element);
        shape().configureForElement(bck, element, skel, camera);
        shape().render(bck, camera, element, skel);
        if(edge.isDirected() && arrow() != null)
        {
            arrow().theConnectorYoureAttachedTo((Connector)shape());
            arrow().configureForElement(bck, element, skel, camera);
            arrow().render(bck, camera, element, skel);
        }
    }

    public void renderShadow(Backend bck, Camera camera, GraphicElement element)
    {
        GraphicEdge edge = (GraphicEdge)element;
        ConnectorSkeleton skel = getOrSetConnectorSkeleton(element);
        shape().configureForElement(bck, element, skel, camera);
        shape().renderShadow(bck, camera, element, skel);
        if(edge.isDirected() && arrow() != null)
        {
            arrow().theConnectorYoureAttachedTo((Connector)shape());
            arrow().configureForElement(bck, element, skel, camera);
            arrow().renderShadow(bck, camera, element, skel);
        }
    }

    public ConnectorSkeleton getOrSetConnectorSkeleton(GraphicElement element)
    {
        if(element instanceof GraphicEdge)
        {
            ConnectorSkeleton info = (ConnectorSkeleton)element.getAttribute(Skeleton$.MODULE$.attributeName());
            if(info == null)
            {
                info = new ConnectorSkeleton();
                element.setAttribute(Skeleton$.MODULE$.attributeName(), new Object[] {
                    info
                });
            }
            return info;
        } else
        {
            throw new RuntimeException("Trying to get EdgeInfo on non-edge...");
        }
    }

    public void elementInvisible(Backend backend, Camera camera1, GraphicElement graphicelement)
    {
    }

    public EdgeRenderer(StyleGroup styleGroup)
    {
        super(styleGroup);
        Object _tmp = null;
        shape = null;
        Object _tmp1 = null;
        arrow = null;
    }

    private Shape shape;
    private AreaOnConnectorShape arrow;
}
