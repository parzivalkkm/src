// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MissingProperty.java

package org.yaml.snakeyaml.introspector;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.List;

// Referenced classes of package org.yaml.snakeyaml.introspector:
//            Property

public class MissingProperty extends Property
{

    public MissingProperty(String name)
    {
        super(name, java/lang/Object);
    }

    public Class[] getActualTypeArguments()
    {
        return new Class[0];
    }

    public void set(Object obj, Object obj1)
        throws Exception
    {
    }

    public Object get(Object object)
    {
        return object;
    }

    public List getAnnotations()
    {
        return Collections.emptyList();
    }

    public Annotation getAnnotation(Class annotationType)
    {
        return null;
    }
}
