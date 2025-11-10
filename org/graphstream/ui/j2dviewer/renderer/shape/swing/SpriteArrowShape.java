// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SpriteShape.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.geom.Path2D;
import org.graphstream.ui.geom.*;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.GraphicSprite;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.Skeleton;
import org.graphstream.ui.j2dviewer.renderer.shape.Area;
import org.graphstream.ui.j2dviewer.renderer.shape.Orientable;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            PolygonalShape, Shadowable

public class SpriteArrowShape extends PolygonalShape
    implements Orientable
{

    public org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation orientation()
    {
        return orientation;
    }

    public void orientation_$eq(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation x$1)
    {
        orientation = x$1;
    }

    public Point3 target()
    {
        return target;
    }

    public void target_$eq(Point3 x$1)
    {
        target = x$1;
    }

    public void configureOrientableForGroup(Style style, Camera camera)
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Orientable.class.configureOrientableForGroup(this, style, camera);
    }

    public void configureOrientableForElement(Camera camera, GraphicSprite sprite)
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Orientable.class.configureOrientableForElement(this, camera, sprite);
    }

    public void configureForGroup(Backend bck, Style style, Camera camera)
    {
        AreaShape.class.configureForGroup(this, bck, style, camera);
        configureOrientableForGroup(style, camera);
    }

    public void configureForElement(Backend bck, GraphicElement element, Skeleton skel, Camera camera)
    {
        AreaShape.class.configureForElement(this, bck, element, skel, camera);
        configureOrientableForElement(camera, (GraphicSprite)element);
    }

    public void make(Backend bck, Camera camera)
    {
        double x = theCenter().x;
        double y = theCenter().y;
        Vector2 dir = new Vector2(target().x - x, target().y - y);
        dir.normalize();
        Vector2 per = new Vector2(dir.y(), -dir.x());
        dir.scalarMult(theSize().x);
        per.scalarMult(theSize().y / (double)2);
        theShape().reset();
        theShape().moveTo(x + per.x(), y + per.y());
        theShape().lineTo(x + dir.x(), y + dir.y());
        theShape().lineTo(x - per.x(), y - per.y());
        theShape().closePath();
    }

    public void makeShadow(Backend bck, Camera camera)
    {
        double x = theCenter().x + theShadowOff().x;
        double y = theCenter().y + theShadowOff().y;
        Vector2 dir = new Vector2(target().x - x, target().y - y);
        dir.normalize();
        Vector2 per = new Vector2(dir.y(), -dir.x());
        dir.scalarMult(theSize().x + theShadowWidth().x);
        per.scalarMult((theSize().y + theShadowWidth().y) / (double)2);
        theShape().reset();
        theShape().moveTo(x + per.x(), y + per.y());
        theShape().lineTo(x + dir.x(), y + dir.y());
        theShape().lineTo(x - per.x(), y - per.y());
        theShape().closePath();
    }

    public SpriteArrowShape()
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Orientable.class.$init$(this);
    }

    private org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation orientation;
    private Point3 target;
}
