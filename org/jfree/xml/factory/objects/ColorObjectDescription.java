// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ColorObjectDescription.java

package org.jfree.xml.factory.objects;

import java.awt.Color;
import org.jfree.util.PaintUtilities;

// Referenced classes of package org.jfree.xml.factory.objects:
//            AbstractObjectDescription, ObjectFactoryException

public class ColorObjectDescription extends AbstractObjectDescription
{

    public ColorObjectDescription()
    {
        super(java.awt.Color.class);
        setParameterDefinition("value", java.lang.String.class);
    }

    public Object createObject()
    {
        String value = (String)getParameter("value");
        return PaintUtilities.stringToColor(value);
    }

    public void setParameterFromObject(Object o)
        throws ObjectFactoryException
    {
        if(!(o instanceof Color))
        {
            throw new ObjectFactoryException("Is no instance of java.awt.Color");
        } else
        {
            Color c = (Color)o;
            setParameter("value", PaintUtilities.colorToString(c));
            return;
        }
    }
}
