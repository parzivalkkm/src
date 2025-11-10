// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.internal;

import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.geom.*;

// Referenced classes of package com.lowagie.text.pdf.internal:
//            PolylineShapeIterator

public class PolylineShape
    implements Shape
{

    public PolylineShape(int ai[], int ai1[], int i)
    {
        np = i;
        x = new int[np];
        y = new int[np];
        System.arraycopy(ai, 0, x, 0, np);
        System.arraycopy(ai1, 0, y, 0, np);
    }

    public Rectangle2D getBounds2D()
    {
        int ai[] = rect();
        return ai != null ? new java.awt.geom.Rectangle2D.Double(ai[0], ai[1], ai[2], ai[3]) : null;
    }

    public Rectangle getBounds()
    {
        return getBounds2D().getBounds();
    }

    private int[] rect()
    {
        if(np == 0)
            return null;
        int i = x[0];
        int j = y[0];
        int k = x[0];
        int l = y[0];
        for(int i1 = 1; i1 < np; i1++)
        {
            if(x[i1] < i)
                i = x[i1];
            else
            if(x[i1] > k)
                k = x[i1];
            if(y[i1] < j)
            {
                j = y[i1];
                continue;
            }
            if(y[i1] > l)
                l = y[i1];
        }

        return (new int[] {
            i, j, k - i, l - j
        });
    }

    public boolean contains(double d, double d1)
    {
        return false;
    }

    public boolean contains(Point2D point2d)
    {
        return false;
    }

    public boolean contains(double d, double d1, double d2, double d3)
    {
        return false;
    }

    public boolean contains(Rectangle2D rectangle2d)
    {
        return false;
    }

    public boolean intersects(double d, double d1, double d2, double d3)
    {
        return intersects(((Rectangle2D) (new java.awt.geom.Rectangle2D.Double(d, d1, d2, d3))));
    }

    public boolean intersects(Rectangle2D rectangle2d)
    {
        if(np == 0)
            return false;
        java.awt.geom.Line2D.Double double1 = new java.awt.geom.Line2D.Double(x[0], y[0], x[0], y[0]);
        for(int i = 1; i < np; i++)
        {
            double1.setLine(x[i - 1], y[i - 1], x[i], y[i]);
            if(double1.intersects(rectangle2d))
                return true;
        }

        return false;
    }

    public PathIterator getPathIterator(AffineTransform affinetransform)
    {
        return new PolylineShapeIterator(this, affinetransform);
    }

    public PathIterator getPathIterator(AffineTransform affinetransform, double d)
    {
        return new PolylineShapeIterator(this, affinetransform);
    }

    protected int x[];
    protected int y[];
    protected int np;
}
