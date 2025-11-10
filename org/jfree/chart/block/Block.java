// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Block.java

package org.jfree.chart.block;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import org.jfree.ui.Drawable;
import org.jfree.ui.Size2D;

// Referenced classes of package org.jfree.chart.block:
//            RectangleConstraint

public interface Block
    extends Drawable
{

    public abstract String getID();

    public abstract void setID(String s);

    public abstract Size2D arrange(Graphics2D graphics2d);

    public abstract Size2D arrange(Graphics2D graphics2d, RectangleConstraint rectangleconstraint);

    public abstract Rectangle2D getBounds();

    public abstract void setBounds(Rectangle2D rectangle2d);

    public abstract Object draw(Graphics2D graphics2d, Rectangle2D rectangle2d, Object obj);
}
