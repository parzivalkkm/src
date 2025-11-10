// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GradientFactory.scala

package org.graphstream.ui.util.swing;

import java.awt.*;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import scala.Serializable;
import scala.runtime.*;

// Referenced classes of package org.graphstream.ui.util.swing:
//            GradientFactory$

public final class GradientFactory
{

    public static void version16_$eq(boolean flag)
    {
        GradientFactory$.MODULE$.version16_$eq(flag);
    }

    public static boolean version16()
    {
        return GradientFactory$.MODULE$.version16();
    }

    public static String version()
    {
        return GradientFactory$.MODULE$.version();
    }

    public static Color[] createColors(Style style)
    {
        return GradientFactory$.MODULE$.createColors(style);
    }

    public static float[] createFractions(Style style)
    {
        return GradientFactory$.MODULE$.createFractions(style);
    }

    public static Paint radialGradientFromStyle(double d, double d1, double d2, double d3, 
            double d4, Style style)
    {
        return GradientFactory$.MODULE$.radialGradientFromStyle(d, d1, d2, d3, d4, style);
    }

    public static Paint radialGradientFromStyle(double d, double d1, double d2, Style style)
    {
        return GradientFactory$.MODULE$.radialGradientFromStyle(d, d1, d2, style);
    }

    public static Paint linearGradientFromStyle(double d, double d1, double d2, double d3, 
            Style style)
    {
        return GradientFactory$.MODULE$.linearGradientFromStyle(d, d1, d2, d3, style);
    }

    public static Paint gradientInArea(int i, int j, int k, int l, Style style)
    {
        return GradientFactory$.MODULE$.gradientInArea(i, j, k, l, style);
    }

    // Unreferenced inner class org/graphstream/ui/util/swing/GradientFactory$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Paint apply()
        {
            return ((Paint) (GradientFactory$.MODULE$.version16() ? new LinearGradientPaint((float)x0$1, (float)y0$1, (float)x1$1, (float)y1$1, GradientFactory$.MODULE$.createFractions(style$1), GradientFactory$.MODULE$.createColors(style$1)) : new GradientPaint((float)x0$1, (float)y0$1, style$1.getFillColor(0), (float)x1$1, (float)y1$1, style$1.getFillColor(1))));
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final double x0$1;
        private final double y0$1;
        private final double x1$1;
        private final double y1$1;
        private final Style style$1;

            public 
            {
                this.x0$1 = x0$1;
                this.y0$1 = y0$1;
                this.x1$1 = x1$1;
                this.y1$1 = y1$1;
                this.style$1 = style$1;
                super();
            }
    }


    // Unreferenced inner class org/graphstream/ui/util/swing/GradientFactory$$anonfun$createColors$1

/* anonymous class */
    public static class .anonfun.createColors._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Color color)
        {
            colors$1[i$1.elem] = color;
            i$1.elem = i$1.elem + 1;
        }

        public final volatile Object apply(Object v1)
        {
            apply((Color)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Color colors$1[];
        private final IntRef i$1;

            public 
            {
                this.colors$1 = colors$1;
                this.i$1 = i$1;
                super();
            }
    }


    // Unreferenced inner class org/graphstream/ui/util/swing/GradientFactory$$anonfun$createFractions$1

/* anonymous class */
    public static class .anonfun.createFractions._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int i)
        {
            apply$mcVI$sp(i);
        }

        public void apply$mcVI$sp(int i)
        {
            fractions$1[i] = div$1 * (float)i;
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToInt(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final float fractions$1[];
        private final float div$1;

            public 
            {
                this.fractions$1 = fractions$1;
                this.div$1 = div$1;
                super();
            }
    }

}
