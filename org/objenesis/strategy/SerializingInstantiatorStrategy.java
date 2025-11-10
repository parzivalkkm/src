// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SerializingInstantiatorStrategy.java

package org.objenesis.strategy;

import java.io.NotSerializableException;
import java.io.Serializable;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.android.AndroidSerializationInstantiator;
import org.objenesis.instantiator.basic.ObjectInputStreamInstantiator;
import org.objenesis.instantiator.basic.ObjectStreamClassInstantiator;
import org.objenesis.instantiator.gcj.GCJSerializationInstantiator;
import org.objenesis.instantiator.perc.PercSerializationInstantiator;
import org.objenesis.instantiator.sun.SunReflectionFactorySerializationInstantiator;

// Referenced classes of package org.objenesis.strategy:
//            BaseInstantiatorStrategy, PlatformDescription

public class SerializingInstantiatorStrategy extends BaseInstantiatorStrategy
{

    public SerializingInstantiatorStrategy()
    {
    }

    public ObjectInstantiator newInstantiatorOf(Class type)
    {
        if(!java/io/Serializable.isAssignableFrom(type))
            throw new ObjenesisException(new NotSerializableException((new StringBuilder()).append(type).append(" not serializable").toString()));
        if(PlatformDescription.JVM_NAME.startsWith("Java HotSpot") || PlatformDescription.isThisJVM("OpenJDK"))
            if(PlatformDescription.isGoogleAppEngine() && PlatformDescription.SPECIFICATION_VERSION.equals("1.7"))
                return new ObjectInputStreamInstantiator(type);
            else
                return new SunReflectionFactorySerializationInstantiator(type);
        if(PlatformDescription.JVM_NAME.startsWith("Dalvik"))
            if(PlatformDescription.isAndroidOpenJDK())
                return new ObjectStreamClassInstantiator(type);
            else
                return new AndroidSerializationInstantiator(type);
        if(PlatformDescription.JVM_NAME.startsWith("GNU libgcj"))
            return new GCJSerializationInstantiator(type);
        if(PlatformDescription.JVM_NAME.startsWith("PERC"))
            return new PercSerializationInstantiator(type);
        else
            return new SunReflectionFactorySerializationInstantiator(type);
    }
}
