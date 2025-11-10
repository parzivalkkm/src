// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassFactory.java

package org.jfree.xml.factory.objects;

import java.io.Serializable;
import java.util.Iterator;
import org.jfree.util.Configuration;

// Referenced classes of package org.jfree.xml.factory.objects:
//            ObjectDescription

public interface ClassFactory
    extends Serializable
{

    public abstract ObjectDescription getDescriptionForClass(Class class1);

    public abstract ObjectDescription getSuperClassObjectDescription(Class class1, ObjectDescription objectdescription);

    public abstract Iterator getRegisteredClasses();

    public abstract void configure(Configuration configuration);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
