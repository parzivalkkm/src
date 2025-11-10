// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SpriteShape.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.geom.Rectangle2D;
import java.awt.geom.RectangularShape;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            OrientableRectangularAreaShape

public class OrientableSquareShape extends OrientableRectangularAreaShape
{

    public RectangularShape theShape()
    {
        return theShape;
    }

    public OrientableSquareShape()
    {
    }

    private final RectangularShape theShape = new java.awt.geom.Rectangle2D.Double();
}
