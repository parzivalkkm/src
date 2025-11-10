// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Rectangle2DObjectDescription.java

package org.jfree.xml.factory.objects;

import java.awt.geom.Rectangle2D;

// Referenced classes of package org.jfree.xml.factory.objects:
//            AbstractObjectDescription, ObjectFactoryException

public class Rectangle2DObjectDescription extends AbstractObjectDescription
{

    public Rectangle2DObjectDescription()
    {
        super(java.awt.geom.Rectangle2D.class);
        setParameterDefinition("width", java.lang.Float.class);
        setParameterDefinition("height", java.lang.Float.class);
        setParameterDefinition("x", java.lang.Float.class);
        setParameterDefinition("y", java.lang.Float.class);
    }

    public Object createObject()
    {
        Rectangle2D rect = new java.awt.geom.Rectangle2D.Float();
        float w = getFloatParameter("width");
        float h = getFloatParameter("height");
        float x = getFloatParameter("x");
        float y = getFloatParameter("y");
        rect.setRect(x, y, w, h);
        return rect;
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
        if(!(o instanceof Rectangle2D))
        {
            throw new ObjectFactoryException("The given object is no java.awt.geom.Rectangle2D.");
        } else
        {
            Rectangle2D rect = (Rectangle2D)o;
            float x = (float)rect.getX();
            float y = (float)rect.getY();
            float w = (float)rect.getWidth();
            float h = (float)rect.getHeight();
            setParameter("x", new Float(x));
            setParameter("y", new Float(y));
            setParameter("width", new Float(w));
            setParameter("height", new Float(h));
            return;
        }
    }
}
