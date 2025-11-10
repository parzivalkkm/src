// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Line2DObjectDescription.java

package org.jfree.xml.factory.objects;

import java.awt.geom.Line2D;

// Referenced classes of package org.jfree.xml.factory.objects:
//            AbstractObjectDescription, ObjectFactoryException

public class Line2DObjectDescription extends AbstractObjectDescription
{

    public Line2DObjectDescription()
    {
        super(java.awt.geom.Line2D.class);
        setParameterDefinition("x1", java.lang.Float.class);
        setParameterDefinition("x2", java.lang.Float.class);
        setParameterDefinition("y1", java.lang.Float.class);
        setParameterDefinition("y2", java.lang.Float.class);
    }

    public Object createObject()
    {
        Line2D line = new java.awt.geom.Line2D.Float();
        float x1 = getFloatParameter("x1");
        float x2 = getFloatParameter("x2");
        float y1 = getFloatParameter("y1");
        float y2 = getFloatParameter("y2");
        line.setLine(x1, y1, x2, y2);
        return line;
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
        if(!(o instanceof Line2D))
        {
            throw new ObjectFactoryException("The given object is no java.awt.geom.Line2D.");
        } else
        {
            Line2D line = (Line2D)o;
            float x1 = (float)line.getX1();
            float x2 = (float)line.getX2();
            float y1 = (float)line.getY1();
            float y2 = (float)line.getY2();
            setParameter("x1", new Float(x1));
            setParameter("x2", new Float(x2));
            setParameter("y1", new Float(y1));
            setParameter("y2", new Float(y2));
            return;
        }
    }
}
