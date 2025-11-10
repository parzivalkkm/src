// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectDescription.java

package org.jfree.xml.factory.objects;

import java.io.Serializable;
import java.util.Iterator;
import org.jfree.util.Configuration;

// Referenced classes of package org.jfree.xml.factory.objects:
//            ObjectFactoryException

public interface ObjectDescription
    extends Serializable
{

    public abstract Class getParameterDefinition(String s);

    public abstract void setParameter(String s, Object obj);

    public abstract Object getParameter(String s);

    public abstract Iterator getParameterNames();

    public abstract Class getObjectClass();

    public abstract Object createObject();

    public abstract ObjectDescription getUnconfiguredInstance();

    public abstract ObjectDescription getInstance();

    public abstract void setParameterFromObject(Object obj)
        throws ObjectFactoryException;

    public abstract void configure(Configuration configuration);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
