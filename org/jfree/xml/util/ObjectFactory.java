// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectFactory.java

package org.jfree.xml.util;


// Referenced classes of package org.jfree.xml.util:
//            GenericObjectFactory, MultiplexMappingDefinition, ManualMappingDefinition

public interface ObjectFactory
{

    public abstract GenericObjectFactory getFactoryForClass(Class class1);

    public abstract boolean isGenericHandler(Class class1);

    public abstract MultiplexMappingDefinition getMultiplexDefinition(Class class1);

    public abstract ManualMappingDefinition getManualMappingDefinition(Class class1);
}
