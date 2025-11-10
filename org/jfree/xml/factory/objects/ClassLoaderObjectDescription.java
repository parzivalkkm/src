// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassLoaderObjectDescription.java

package org.jfree.xml.factory.objects;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.xml.factory.objects:
//            AbstractObjectDescription, ObjectFactoryException

public class ClassLoaderObjectDescription extends AbstractObjectDescription
{

    public ClassLoaderObjectDescription()
    {
        super(java.lang.Object.class);
        setParameterDefinition("class", java.lang.String.class);
    }

    public Object createObject()
    {
        String o = (String)getParameter("class");
        return ObjectUtilities.getClassLoader(getClass()).loadClass(o).newInstance();
        Exception e;
        e;
        return null;
    }

    public void setParameterFromObject(Object o)
        throws ObjectFactoryException
    {
        if(o == null)
            throw new ObjectFactoryException("The Object is null.");
        try
        {
            Constructor c = o.getClass().getConstructor(new Class[0]);
            if(!Modifier.isPublic(c.getModifiers()))
                throw new ObjectFactoryException("The given object has no public default constructor. [" + o.getClass() + "]");
            setParameter("class", o.getClass().getName());
        }
        catch(Exception e)
        {
            throw new ObjectFactoryException("The given object has no default constructor. [" + o.getClass() + "]", e);
        }
    }
}
