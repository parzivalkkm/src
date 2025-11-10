// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapePaint.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import org.graphstream.ui.graphicGraph.stylesheet.Colors;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.util.swing.ImageCache$;
import scala.*;
import scala.runtime.*;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            ShapePaint$, ShapeAreaPaint, ShapeColorPaint

public abstract class ShapePaint
{
    public static abstract class ShapeGradientPaint extends ShapeAreaPaint
    {

        public Paint paint(double xFrom, double yFrom, double xTo, double yTo, double px2gu)
        {
            if(colors.length <= 1) goto _L2; else goto _L1
_L1:
            double x0;
            double y0;
            double x1;
            double y1;
            x0 = xFrom;
            y0 = yFrom;
            x1 = xTo;
            y1 = yTo;
            if(x0 > x1)
            {
                double tmp = x0;
                x0 = x1;
                x1 = tmp;
            }
            if(y0 > y1)
            {
                double tmp = y0;
                y0 = y1;
                y1 = tmp;
            }
            if(x0 == x1)
                x1 = x0 + 0.0010000000474974513D;
            if(y0 == y1)
                y1 = y0 + 0.0010000000474974513D;
            realPaint(x0, y0, x1, y1);
              goto _L3
_L2:
            colors.length <= 0 ? Color.WHITE : colors[0];
_L3:
            return;
        }

        public abstract Paint realPaint(double d, double d1, double d2, double d3);

        private final Color colors[];

        public ShapeGradientPaint(Color colors[], float fractions[])
        {
            this.colors = colors;
            super();
        }
    }

    public static class ShapePlainColorPaint extends ShapeColorPaint
    {

        public Color color()
        {
            return color;
        }

        public Paint paint(double value, Color optColor)
        {
            return color();
        }

        private final Color color;

        public ShapePlainColorPaint(Color color)
        {
            this.color = color;
            super();
        }
    }

    public static class ShapeImageTiledPaint extends ShapeAreaPaint
    {

        public String url()
        {
            return url;
        }

        public Paint paint(double xFrom, double yFrom, double xTo, double yTo, double px2gu)
        {
            Option option = ImageCache$.MODULE$.loadImage(url());
            TexturePaint texturepaint;
            if(option instanceof Some)
            {
                Some some = (Some)option;
                BufferedImage img = (BufferedImage)some.get();
                texturepaint = new TexturePaint(img, new java.awt.geom.Rectangle2D.Double(xFrom, yFrom, (double)img.getWidth() / px2gu, -((double)img.getHeight() / px2gu)));
            } else
            {
                BufferedImage img = ImageCache$.MODULE$.dummyImage();
                texturepaint = new TexturePaint(img, new java.awt.geom.Rectangle2D.Double(xFrom, yFrom, (double)img.getWidth() * px2gu, -((double)img.getHeight() * px2gu)));
            }
            return texturepaint;
        }

        private final String url;

        public ShapeImageTiledPaint(String url)
        {
            this.url = url;
            super();
        }
    }

    public static class ShapeImageScaledPaint extends ShapeAreaPaint
    {

        public String url()
        {
            return url;
        }

        public Paint paint(double xFrom, double yFrom, double xTo, double yTo, double gu2px)
        {
            Option option = ImageCache$.MODULE$.loadImage(url());
            TexturePaint texturepaint;
            if(option instanceof Some)
            {
                Some some = (Some)option;
                BufferedImage img = (BufferedImage)some.get();
                texturepaint = new TexturePaint(img, new java.awt.geom.Rectangle2D.Double(xFrom, yFrom, xTo - xFrom, -(yTo - yFrom)));
            } else
            {
                BufferedImage img = ImageCache$.MODULE$.dummyImage();
                texturepaint = new TexturePaint(img, new java.awt.geom.Rectangle2D.Double(xFrom, yFrom, xTo - xFrom, -(yTo - yFrom)));
            }
            return texturepaint;
        }

        private final String url;

        public ShapeImageScaledPaint(String url)
        {
            this.url = url;
            super();
        }
    }

    public static class ShapeDynPlainColorPaint extends ShapeColorPaint
    {

        public Color[] colors()
        {
            return colors;
        }

        public Paint paint(double value, Color optColor)
        {
            return optColor == null ? ShapePaint$.MODULE$.interpolateColor(colors(), value) : optColor;
        }

        private final Color colors[];

        public ShapeDynPlainColorPaint(Color colors[])
        {
            this.colors = colors;
            super();
        }
    }

    public static class ShapeRadialGradientPaint extends ShapeGradientPaint
    {

        public Paint realPaint(double x0, double y0, double x1, double y1)
        {
            double w = (x1 - x0) / (double)2;
            double h = (y1 - y0) / (double)2;
            double cx = x0 + w;
            double cy = y0 + h;
            return ((Paint) (ShapePaint$.MODULE$.version16() ? new RadialGradientPaint((float)cx, (float)cy, w <= h ? (float)h : (float)w, (float)cx, (float)cy, fractions, colors, java.awt.MultipleGradientPaint.CycleMethod.NO_CYCLE) : new GradientPaint((float)x0, (float)y0, colors[0], (float)x1, (float)y1, colors[1])));
        }

        private final Color colors[];
        private final float fractions[];

        public ShapeRadialGradientPaint(Color colors[], float fractions[])
        {
            this.colors = colors;
            this.fractions = fractions;
            super(colors, fractions);
        }
    }

    public static class ShapeVerticalGradientPaint extends ShapeGradientPaint
    {

        public Paint realPaint(double x0, double y0, double x1, double y1)
        {
            return ((Paint) (ShapePaint$.MODULE$.version16() ? new LinearGradientPaint((float)x0, (float)y0, (float)x0, (float)y1, fractions, colors) : new GradientPaint((float)x0, (float)y0, colors[0], (float)x0, (float)y1, colors[1])));
        }

        private final Color colors[];
        private final float fractions[];

        public ShapeVerticalGradientPaint(Color colors[], float fractions[])
        {
            this.colors = colors;
            this.fractions = fractions;
            super(colors, fractions);
        }
    }

    public static class ShapeDiagonal1GradientPaint extends ShapeGradientPaint
    {

        public Paint realPaint(double x0, double y0, double x1, double y1)
        {
            return ((Paint) (ShapePaint$.MODULE$.version16() ? new LinearGradientPaint((float)x0, (float)y0, (float)x1, (float)y1, fractions, colors) : new GradientPaint((float)x0, (float)y0, colors[0], (float)x1, (float)y1, colors[1])));
        }

        private final Color colors[];
        private final float fractions[];

        public ShapeDiagonal1GradientPaint(Color colors[], float fractions[])
        {
            this.colors = colors;
            this.fractions = fractions;
            super(colors, fractions);
        }
    }

    public static class ShapeDiagonal2GradientPaint extends ShapeGradientPaint
    {

        public Paint realPaint(double x0, double y0, double x1, double y1)
        {
            return ((Paint) (ShapePaint$.MODULE$.version16() ? new LinearGradientPaint((float)x0, (float)y1, (float)x1, (float)y0, fractions, colors) : new GradientPaint((float)x0, (float)y1, colors[0], (float)x1, (float)y0, colors[1])));
        }

        private final Color colors[];
        private final float fractions[];

        public ShapeDiagonal2GradientPaint(Color colors[], float fractions[])
        {
            this.colors = colors;
            this.fractions = fractions;
            super(colors, fractions);
        }
    }

    public static class ShapeHorizontalGradientPaint extends ShapeGradientPaint
    {

        public Paint realPaint(double x0, double y0, double x1, double y1)
        {
            return ((Paint) (ShapePaint$.MODULE$.version16() ? new LinearGradientPaint((float)x0, (float)y0, (float)x1, (float)y0, fractions, colors) : new GradientPaint((float)x0, (float)y0, colors[0], (float)x1, (float)y0, colors[1])));
        }

        private final Color colors[];
        private final float fractions[];

        public ShapeHorizontalGradientPaint(Color colors[], float fractions[])
        {
            this.colors = colors;
            this.fractions = fractions;
            super(colors, fractions);
        }
    }

    public static class ShapeImageScaledRatioMaxPaint extends ShapeAreaPaint
    {

        public String url()
        {
            return url;
        }

        public Paint paint(double xFrom, double yFrom, double xTo, double yTo, double gu2px)
        {
            Option option = ImageCache$.MODULE$.loadImage(url());
            TexturePaint texturepaint;
            if(option instanceof Some)
            {
                Some some = (Some)option;
                BufferedImage img = (BufferedImage)some.get();
                double w = xTo - xFrom;
                double h = yTo - yFrom;
                double ratioi = (double)img.getWidth() / (double)img.getHeight();
                double ration = w / h;
                double neww;
                double newh;
                texturepaint = ratioi <= ration ? new TexturePaint(img, new java.awt.geom.Rectangle2D.Double(xFrom, yFrom - ((newh = w / ratioi) - h) / (double)2, w, -newh)) : new TexturePaint(img, new java.awt.geom.Rectangle2D.Double(xFrom - ((neww = h * ratioi) - w) / (double)2, yFrom, neww, -h));
            } else
            {
                BufferedImage img = ImageCache$.MODULE$.dummyImage();
                texturepaint = new TexturePaint(img, new java.awt.geom.Rectangle2D.Double(xFrom, yFrom, xTo - xFrom, -(yTo - yFrom)));
            }
            return texturepaint;
        }

        private final String url;

        public ShapeImageScaledRatioMaxPaint(String url)
        {
            this.url = url;
            super();
        }
    }

    public static class ShapeImageScaledRatioMinPaint extends ShapeAreaPaint
    {

        public String url()
        {
            return url;
        }

        public Paint paint(double xFrom, double yFrom, double xTo, double yTo, double gu2px)
        {
            Option option = ImageCache$.MODULE$.loadImage(url());
            TexturePaint texturepaint;
            if(option instanceof Some)
            {
                Some some = (Some)option;
                BufferedImage img = (BufferedImage)some.get();
                double w = xTo - xFrom;
                double h = yTo - yFrom;
                double ratioi = (double)img.getWidth() / (double)img.getHeight();
                double ration = w / h;
                double neww;
                double newh;
                texturepaint = ration <= ratioi ? new TexturePaint(img, new java.awt.geom.Rectangle2D.Double(xFrom, yFrom - (h - (newh = w / ratioi)) / (double)2, w, -newh)) : new TexturePaint(img, new java.awt.geom.Rectangle2D.Double(xFrom + (w - (neww = h * ratioi)) / (double)2, yFrom, neww, -h));
            } else
            {
                BufferedImage img = ImageCache$.MODULE$.dummyImage();
                texturepaint = new TexturePaint(img, new java.awt.geom.Rectangle2D.Double(xFrom, yFrom, xTo - xFrom, -(yTo - yFrom)));
            }
            return texturepaint;
        }

        private final String url;

        public ShapeImageScaledRatioMinPaint(String url)
        {
            this.url = url;
            super();
        }
    }


    public static void version16_$eq(boolean flag)
    {
        ShapePaint$.MODULE$.version16_$eq(flag);
    }

    public static boolean version16()
    {
        return ShapePaint$.MODULE$.version16();
    }

    public static String version()
    {
        return ShapePaint$.MODULE$.version();
    }

    public static Color interpolateColor(Color acolor[], double d)
    {
        return ShapePaint$.MODULE$.interpolateColor(acolor, d);
    }

    public static Color interpolateColor(Colors colors, double d)
    {
        return ShapePaint$.MODULE$.interpolateColor(colors, d);
    }

    public static Color[] createColors(Style style, int i, Colors colors)
    {
        return ShapePaint$.MODULE$.createColors(style, i, colors);
    }

    public static ShapePaint apply(Style style, boolean flag)
    {
        return ShapePaint$.MODULE$.apply(style, flag);
    }

    public static ShapePaint apply(Style style)
    {
        return ShapePaint$.MODULE$.apply(style);
    }

    public ShapePaint()
    {
    }

    // Unreferenced inner class org/graphstream/ui/j2dviewer/renderer/shape/swing/ShapePaint$$anonfun$createColors$1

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


    // Unreferenced inner class org/graphstream/ui/j2dviewer/renderer/shape/swing/ShapePaint$$anonfun$createFractions$1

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
