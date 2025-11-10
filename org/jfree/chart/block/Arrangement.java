// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Arrangement.java

package org.jfree.chart.block;

import java.awt.Graphics2D;
import org.jfree.ui.Size2D;

// Referenced classes of package org.jfree.chart.block:
//            Block, BlockContainer, RectangleConstraint

public interface Arrangement
{

    public abstract void add(Block block, Object obj);

    public abstract Size2D arrange(BlockContainer blockcontainer, Graphics2D graphics2d, RectangleConstraint rectangleconstraint);

    public abstract void clear();
}
