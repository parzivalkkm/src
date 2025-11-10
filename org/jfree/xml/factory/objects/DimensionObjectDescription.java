// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DimensionObjectDescription.java

package org.jfree.xml.factory.objects;

import java.awt.Dimension;
import java.awt.geom.Dimension2D;

// Referenced classes of package org.jfree.xml.factory.objects:
//            AbstractObjectDescription, ObjectFactoryException

public class DimensionObjectDescription extends AbstractObjectDescription
{

    public DimensionObjectDescription()
    {
        super(java.awt.Dimension.class);
        setParameterDefinition("width", java.lang.Float.class);
        setParameterDefinition("height", java.lang.Float.class);
    }

    public Object createObject()
    {
        Dimension2D dim = new Dimension();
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
        if(!(o instanceof Dimension))
        {
            throw new ObjectFactoryException("The given object is no java.awt.geom.Dimension2D.");
        } else
        {
            Dimension dim = (Dimension)o;
            float width = (float)dim.getWidth();
            float height = (float)dim.getHeight();
            setParameter("width", new Float(width));
            setParameter("height", new Float(height));
            return;
        }
    }
}
