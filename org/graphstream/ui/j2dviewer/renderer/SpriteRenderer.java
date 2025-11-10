// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SpriteRenderer.scala

package org.graphstream.ui.j2dviewer.renderer;

import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.j2dviewer.*;
import org.graphstream.ui.j2dviewer.renderer.shape.Shape;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer:
//            StyleRenderer, SpriteRenderer$, Skeleton$, AreaSkeleton

public class SpriteRenderer extends StyleRenderer
{

    public static StyleRenderer apply(StyleGroup stylegroup, J2DGraphRenderer j2dgraphrenderer)
    {
        return SpriteRenderer$.MODULE$.apply(stylegroup, j2dgraphrenderer);
    }

    public Shape shape()
    {
        return shape;
    }

    public void shape_$eq(Shape x$1)
    {
        shape = x$1;
    }

    public void setupRenderingPass(Backend bck, Camera camera, boolean forShadow)
    {
        shape_$eq(bck.chooseSpriteShape(shape(), group()));
    }

    public void pushStyle(Backend bck, Camera camera, boolean forShadow)
    {
        shape().configureForGroup(bck, group(), camera);
    }

    public void pushDynStyle(Backend backend, Camera camera1, GraphicElement graphicelement)
    {
    }

    public void renderElement(Backend bck, Camera camera, GraphicElement element)
    {
        GraphicSprite sprite = (GraphicSprite)element;
        AreaSkeleton skel = getOrSetAreaSkeleton(element);
        shape().configureForElement(bck, element, skel, camera);
        shape().render(bck, camera, element, skel);
    }

    public void renderShadow(Backend bck, Camera camera, GraphicElement element)
    {
        GraphicSprite sprite = (GraphicSprite)element;
        Point3 pos = camera.getSpritePosition(sprite, new Point3(), org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU);
        AreaSkeleton skel = getOrSetAreaSkeleton(element);
        shape().configureForElement(bck, element, skel, camera);
        shape().renderShadow(bck, camera, element, skel);
    }

    public void elementInvisible(Backend backend, Camera camera1, GraphicElement graphicelement)
    {
    }

    public AreaSkeleton getOrSetAreaSkeleton(GraphicElement element)
    {
        if(element instanceof GraphicSprite)
        {
            AreaSkeleton info = (AreaSkeleton)element.getAttribute(Skeleton$.MODULE$.attributeName());
            if(info == null)
            {
                info = new AreaSkeleton();
                element.setAttribute(Skeleton$.MODULE$.attributeName(), new Object[] {
                    info
                });
            }
            return info;
        } else
        {
            throw new RuntimeException("Trying to get NodeInfo on non-node ...");
        }
    }

    public SpriteRenderer(StyleGroup styleGroup)
    {
        super(styleGroup);
        Object _tmp = null;
        shape = null;
    }

    private Shape shape;
}
