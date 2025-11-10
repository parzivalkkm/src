// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicShapes.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.geom.Path2D;
import org.graphstream.ui.geom.Point2;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.shape.Area;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            PolygonalShape, Shadowable

public class DiamondShape extends PolygonalShape
{

    public void make(Backend bck, Camera camera)
    {
        double x = theCenter().x;
        double y = theCenter().y;
        double w2 = theSize().x / (double)2;
        double h2 = theSize().y / (double)2;
        theShape().reset();
        theShape().moveTo(x - w2, y);
        theShape().lineTo(x, y - h2);
        theShape().lineTo(x + w2, y);
        theShape().lineTo(x, y + h2);
        theShape().closePath();
    }

    public void makeShadow(Backend bck, Camera camera)
    {
        double x = theCenter().x + theShadowOff().x;
        double y = theCenter().y + theShadowOff().y;
        double w2 = (theSize().x + theShadowWidth().x) / (double)2;
        double h2 = (theSize().y + theShadowWidth().y) / (double)2;
        theShape().reset();
        theShape().moveTo(x - w2, y);
        theShape().lineTo(x, y - h2);
        theShape().lineTo(x + w2, y);
        theShape().lineTo(x, y + h2);
        theShape().closePath();
    }

    public DiamondShape()
    {
    }
}
