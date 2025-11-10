// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeStroke.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.*;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import scala.*;
import scala.reflect.ClassTag$;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            ShapeStroke$

public abstract class ShapeStroke
{
    public static class DotsShapeStroke extends ShapeStroke
    {

        public Stroke stroke(double width)
        {
            if(width != oldWidth) goto _L2; else goto _L1
_L1:
            if(oldStroke == null)
                oldStroke = new BasicStroke((float)width, 0, 2, 10F, (float[])Array$.MODULE$.apply(Predef$.MODULE$.wrapFloatArray(new float[] {
                    (float)width, (float)width
                }), ClassTag$.MODULE$.Float()), 0.0F);
            oldStroke;
              goto _L3
_L2:
            oldWidth = width;
            oldStroke = new BasicStroke((float)width, 0, 2, 10F, (float[])Array$.MODULE$.apply(Predef$.MODULE$.wrapFloatArray(new float[] {
                (float)width, (float)width
            }), ClassTag$.MODULE$.Float()), 0.0F);
            oldStroke;
_L3:
            return;
        }

        private double oldWidth;
        private Stroke oldStroke;

        public DotsShapeStroke()
        {
            oldWidth = 0.0D;
            Object _tmp = null;
            oldStroke = null;
        }
    }

    public static class PlainShapeStroke extends ShapeStroke
    {

        public Stroke stroke(double width)
        {
            if(width != oldWidth) goto _L2; else goto _L1
_L1:
            if(oldStroke == null)
                oldStroke = new BasicStroke((float)width);
            oldStroke;
              goto _L3
_L2:
            oldWidth = width;
            oldStroke = new BasicStroke((float)width);
            oldStroke;
_L3:
            return;
        }

        private double oldWidth;
        private Stroke oldStroke;

        public PlainShapeStroke()
        {
            oldWidth = 0.0D;
            Object _tmp = null;
            oldStroke = null;
        }
    }

    public static class DashesShapeStroke extends ShapeStroke
    {

        public Stroke stroke(double width)
        {
            if(width != oldWidth) goto _L2; else goto _L1
_L1:
            if(oldStroke == null)
                oldStroke = new BasicStroke((float)width, 0, 2, 10F, (float[])Array$.MODULE$.apply(Predef$.MODULE$.wrapFloatArray(new float[] {
                    (float)((double)3 * width), (float)((double)3 * width)
                }), ClassTag$.MODULE$.Float()), 0.0F);
            oldStroke;
              goto _L3
_L2:
            oldWidth = width;
            oldStroke = new BasicStroke((float)width, 0, 2, 10F, (float[])Array$.MODULE$.apply(Predef$.MODULE$.wrapFloatArray(new float[] {
                (float)((double)3 * width), (float)((double)3 * width)
            }), ClassTag$.MODULE$.Float()), 0.0F);
            oldStroke;
_L3:
            return;
        }

        private double oldWidth;
        private Stroke oldStroke;

        public DashesShapeStroke()
        {
            oldWidth = 0.0D;
            Object _tmp = null;
            oldStroke = null;
        }
    }

    public static class DoubleShapeStroke extends ShapeStroke
    {
        public class CompositeStroke
            implements Stroke
        {

            public Stroke stroke1()
            {
                return stroke1;
            }

            public void stroke1_$eq(Stroke x$1)
            {
                stroke1 = x$1;
            }

            public Shape createStrokedShape(Shape shape)
            {
                return stroke2.createStrokedShape(stroke1().createStrokedShape(shape));
            }

            public DoubleShapeStroke org$graphstream$ui$j2dviewer$renderer$shape$swing$ShapeStroke$DoubleShapeStroke$CompositeStroke$$$outer()
            {
                return $outer;
            }

            private Stroke stroke1;
            private final Stroke stroke2;
            public final DoubleShapeStroke $outer;

            public CompositeStroke(Stroke stroke1, Stroke stroke2)
            {
                this.stroke1 = stroke1;
                this.stroke2 = stroke2;
                if(DoubleShapeStroke.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = DoubleShapeStroke.this;
                    super();
                    return;
                }
            }
        }


        public Stroke stroke(double width)
        {
            if(width != oldWidth) goto _L2; else goto _L1
_L1:
            if(oldStroke == null)
                oldStroke = new CompositeStroke(new BasicStroke((float)width * (float)3), new BasicStroke((float)width));
            oldStroke;
              goto _L3
_L2:
            oldWidth = width;
            oldStroke = new CompositeStroke(new BasicStroke((float)width * (float)2), new BasicStroke((float)width));
            oldStroke;
_L3:
            return;
        }

        private double oldWidth;
        private Stroke oldStroke;

        public DoubleShapeStroke()
        {
            oldWidth = 0.0D;
            Object _tmp = null;
            oldStroke = null;
        }
    }


    public static Color strokeColor(Style style)
    {
        return ShapeStroke$.MODULE$.strokeColor(style);
    }

    public static ShapeStroke strokeForConnectorStroke(Style style)
    {
        return ShapeStroke$.MODULE$.strokeForConnectorStroke(style);
    }

    public static ShapeStroke strokeForConnectorFill(Style style)
    {
        return ShapeStroke$.MODULE$.strokeForConnectorFill(style);
    }

    public static ShapeStroke strokeForArea(Style style)
    {
        return ShapeStroke$.MODULE$.strokeForArea(style);
    }

    public abstract Stroke stroke(double d);

    public ShapeStroke()
    {
    }
}
