// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.internal;

import java.awt.geom.AffineTransform;
import java.awt.geom.PathIterator;
import java.util.NoSuchElementException;

// Referenced classes of package com.lowagie.text.pdf.internal:
//            PolylineShape

public class PolylineShapeIterator
    implements PathIterator
{

    PolylineShapeIterator(PolylineShape polylineshape, AffineTransform affinetransform)
    {
        poly = polylineshape;
        affine = affinetransform;
    }

    public int currentSegment(double ad[])
    {
        if(isDone())
            throw new NoSuchElementException("line iterator out of bounds");
        int i = index != 0 ? 1 : 0;
        ad[0] = poly.x[index];
        ad[1] = poly.y[index];
        if(affine != null)
            affine.transform(ad, 0, ad, 0, 1);
        return i;
    }

    public int currentSegment(float af[])
    {
        if(isDone())
            throw new NoSuchElementException("line iterator out of bounds");
        int i = index != 0 ? 1 : 0;
        af[0] = poly.x[index];
        af[1] = poly.y[index];
        if(affine != null)
            affine.transform(af, 0, af, 0, 1);
        return i;
    }

    public int getWindingRule()
    {
        return 1;
    }

    public boolean isDone()
    {
        return index >= poly.np;
    }

    public void next()
    {
        index++;
    }

    protected PolylineShape poly;
    protected AffineTransform affine;
    protected int index;
}
