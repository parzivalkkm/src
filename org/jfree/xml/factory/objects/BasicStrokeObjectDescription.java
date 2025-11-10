// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicStrokeObjectDescription.java

package org.jfree.xml.factory.objects;

import java.awt.BasicStroke;

// Referenced classes of package org.jfree.xml.factory.objects:
//            AbstractObjectDescription, ObjectFactoryException

public class BasicStrokeObjectDescription extends AbstractObjectDescription
{

    public BasicStrokeObjectDescription()
    {
        super(java.awt.BasicStroke.class);
        setParameterDefinition("value", java.lang.String.class);
        setParameterDefinition("width", java.lang.Float.class);
        setParameterDefinition("dashes", java.lang.Float[].class);
    }

    private float getFloatParameter(String param)
    {
        String p;
        p = (String)getParameter(param);
        if(p == null)
            return 0.0F;
        return Float.parseFloat(p);
        Exception e;
        e;
        return 0.0F;
    }

    public Object createObject()
    {
        float width = getFloatParameter("value");
        if(width > 0.0F)
            return new BasicStroke(width);
        Float realWidth = (Float)getParameter("width");
        Float dashes[] = (Float[])(Float[])getParameter("dashes");
        if(realWidth == null || dashes == null)
            return null;
        float dashesPrimitive[] = new float[dashes.length];
        for(int i = 0; i < dashes.length; i++)
        {
            Float dash = dashes[i];
            dashesPrimitive[i] = dash.floatValue();
        }

        return new BasicStroke(realWidth.floatValue(), 2, 0, 10F, dashesPrimitive, 0.0F);
    }

    public void setParameterFromObject(Object o)
        throws ObjectFactoryException
    {
        if(!(o instanceof BasicStroke))
        {
            throw new ObjectFactoryException("Expected object of type BasicStroke");
        } else
        {
            BasicStroke bs = (BasicStroke)o;
            setParameter("value", String.valueOf(bs.getLineWidth()));
            return;
        }
    }
}
