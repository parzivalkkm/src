// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardGradientPaintTransformer.java

package org.jfree.ui;

import java.awt.GradientPaint;
import java.awt.Shape;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.ui:
//            GradientPaintTransformer, GradientPaintTransformType

public class StandardGradientPaintTransformer
    implements GradientPaintTransformer, Cloneable, PublicCloneable, Serializable
{

    public StandardGradientPaintTransformer()
    {
        this(GradientPaintTransformType.VERTICAL);
    }

    public StandardGradientPaintTransformer(GradientPaintTransformType type)
    {
        if(type == null)
        {
            throw new IllegalArgumentException("Null 'type' argument.");
        } else
        {
            this.type = type;
            return;
        }
    }

    public GradientPaintTransformType getType()
    {
        return type;
    }

    public GradientPaint transform(GradientPaint paint, Shape target)
    {
        GradientPaint result = paint;
        Rectangle2D bounds = target.getBounds2D();
        if(type.equals(GradientPaintTransformType.VERTICAL))
            result = new GradientPaint((float)bounds.getCenterX(), (float)bounds.getMinY(), paint.getColor1(), (float)bounds.getCenterX(), (float)bounds.getMaxY(), paint.getColor2());
        else
        if(type.equals(GradientPaintTransformType.HORIZONTAL))
            result = new GradientPaint((float)bounds.getMinX(), (float)bounds.getCenterY(), paint.getColor1(), (float)bounds.getMaxX(), (float)bounds.getCenterY(), paint.getColor2());
        else
        if(type.equals(GradientPaintTransformType.CENTER_HORIZONTAL))
            result = new GradientPaint((float)bounds.getCenterX(), (float)bounds.getCenterY(), paint.getColor2(), (float)bounds.getMaxX(), (float)bounds.getCenterY(), paint.getColor1(), true);
        else
        if(type.equals(GradientPaintTransformType.CENTER_VERTICAL))
            result = new GradientPaint((float)bounds.getCenterX(), (float)bounds.getMinY(), paint.getColor1(), (float)bounds.getCenterX(), (float)bounds.getCenterY(), paint.getColor2(), true);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof StandardGradientPaintTransformer))
            return false;
        StandardGradientPaintTransformer that = (StandardGradientPaintTransformer)obj;
        return type == that.type;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    public int hashCode()
    {
        return type == null ? 0 : type.hashCode();
    }

    private static final long serialVersionUID = 0x8ed3874355ddcd50L;
    private GradientPaintTransformType type;
}
