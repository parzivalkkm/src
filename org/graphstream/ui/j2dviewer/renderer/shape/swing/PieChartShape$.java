// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AdvancedShapes.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.*;
import java.awt.geom.Arc2D;
import org.graphstream.ui.geom.Point2;
import org.graphstream.ui.j2dviewer.renderer.shape.Area;
import scala.Serializable;
import scala.runtime.*;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            PieChartShape, FillableMulticolored

public final class PieChartShape$
{

    public Color[] colors()
    {
        return colors;
    }

    private PieChartShape$()
    {
        colors = (Color[])(Object[])(new Color[] {
            Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW, Color.MAGENTA, Color.CYAN, Color.ORANGE, Color.PINK
        });
    }

    public static final PieChartShape$ MODULE$ = this;
    private final Color colors[];

    static 
    {
        new PieChartShape$();
    }

    // Unreferenced inner class org/graphstream/ui/j2dviewer/renderer/shape/swing/PieChartShape$$anonfun$fillPies$1

/* anonymous class */
    public class anonfun.fillPies._cls1 extends scala.runtime.AbstractFunction1.mcVD.sp
        implements Serializable
    {

        public final void apply(double value)
        {
            apply$mcVD$sp(value);
        }

        public void apply$mcVD$sp(double value)
        {
            end$1.elem = beg$1.elem + value;
            arc$1.setArcByCenter($outer.theCenter().x, $outer.theCenter().y, $outer.theSize().x / (double)2, beg$1.elem * (double)360, value * (double)360, 2);
            g$1.setColor($outer.fillColors()[col$1.elem % $outer.fillColors().length]);
            g$1.fill(arc$1);
            beg$1.elem = end$1.elem;
            sum$1.elem = sum$1.elem + value;
            col$1.elem = col$1.elem + 1;
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToDouble(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final PieChartShape $outer;
        private final Graphics2D g$1;
        private final java.awt.geom.Arc2D.Double arc$1;
        private final DoubleRef beg$1;
        private final DoubleRef end$1;
        private final IntRef col$1;
        private final DoubleRef sum$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.g$1 = g$1;
                    this.arc$1 = arc$1;
                    this.beg$1 = beg$1;
                    this.end$1 = end$1;
                    this.col$1 = col$1;
                    this.sum$1 = sum$1;
                    super();
                    return;
                }
            }
    }

}
