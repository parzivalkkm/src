// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Point2DObjectDescription.java

package org.jfree.xml.factory.objects;

import java.awt.geom.Point2D;

// Referenced classes of package org.jfree.xml.factory.objects:
//            AbstractObjectDescription, ObjectFactoryException

public class Point2DObjectDescription extends AbstractObjectDescription
{

    public Point2DObjectDescription()
    {
        super(java.awt.geom.Point2D.class);
        setParameterDefinition("x", java.lang.Float.class);
        setParameterDefinition("y", java.lang.Float.class);
    }

    public Object createObject()
    {
        Point2D point = new java.awt.geom.Point2D.Float();
        float x = getFloatParameter("x");
        float y = getFloatParameter("y");
        point.setLocation(x, y);
        return point;
    }

    private float getFloatParameter(String param)
    {
        Float p = (Float)getParameter(param);
        if(p == null)
            return 0.0F;
        else
            return p.floatValue();
    }

    public void setParameterFromObject(Object o)
        throws ObjectFactoryException
    {
        if(!(o instanceof Point2D))
        {
            throw new ObjectFactoryException("The given object is no java.awt.geom.Point2D.");
        } else
        {
            Point2D point = (Point2D)o;
            float x = (float)point.getX();
            float y = (float)point.getY();
            setParameter("x", new Float(x));
            setParameter("y", new Float(y));
            return;
        }
    }
}
