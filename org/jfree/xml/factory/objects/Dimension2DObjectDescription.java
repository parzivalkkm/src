// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Dimension2DObjectDescription.java

package org.jfree.xml.factory.objects;

import java.awt.geom.Dimension2D;
import org.jfree.ui.FloatDimension;

// Referenced classes of package org.jfree.xml.factory.objects:
//            AbstractObjectDescription, ObjectFactoryException

public class Dimension2DObjectDescription extends AbstractObjectDescription
{

    public Dimension2DObjectDescription()
    {
        super(java.awt.geom.Dimension2D.class);
        setParameterDefinition("width", java.lang.Float.class);
        setParameterDefinition("height", java.lang.Float.class);
    }

    public Object createObject()
    {
        Dimension2D dim = new FloatDimension();
        float width = getFloatParameter("width");
        float height = getFloatParameter("height");
        dim.setSize(width, height);
        return dim;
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
        if(!(o instanceof Dimension2D))
        {
            throw new ObjectFactoryException("The given object is no java.awt.geom.Dimension2D.");
        } else
        {
            Dimension2D dim = (Dimension2D)o;
            float width = (float)dim.getWidth();
            float height = (float)dim.getHeight();
            setParameter("width", new Float(width));
            setParameter("height", new Float(height));
            return;
        }
    }
}
