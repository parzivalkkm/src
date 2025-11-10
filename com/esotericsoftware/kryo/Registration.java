// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Registration.java

package com.esotericsoftware.kryo;

import com.esotericsoftware.kryo.util.Util;
import com.esotericsoftware.minlog.Log;
import org.objenesis.instantiator.ObjectInstantiator;

// Referenced classes of package com.esotericsoftware.kryo:
//            Serializer

public class Registration
{

    public Registration(Class type, Serializer serializer, int id)
    {
        if(type == null)
            throw new IllegalArgumentException("type cannot be null.");
        if(serializer == null)
        {
            throw new IllegalArgumentException("serializer cannot be null.");
        } else
        {
            this.type = type;
            this.serializer = serializer;
            this.id = id;
            typeNameAscii = Util.isAscii(type.getName());
            return;
        }
    }

    public Class getType()
    {
        return type;
    }

    public boolean isTypeNameAscii()
    {
        return typeNameAscii;
    }

    public int getId()
    {
        return id;
    }

    public Serializer getSerializer()
    {
        return serializer;
    }

    public void setSerializer(Serializer serializer)
    {
        if(serializer == null)
            throw new IllegalArgumentException("serializer cannot be null.");
        this.serializer = serializer;
        if(Log.TRACE)
            Log.trace("kryo", (new StringBuilder()).append("Update registered serializer: ").append(type.getName()).append(" (").append(serializer.getClass().getName()).append(")").toString());
    }

    public ObjectInstantiator getInstantiator()
    {
        return instantiator;
    }

    public void setInstantiator(ObjectInstantiator instantiator)
    {
        if(instantiator == null)
        {
            throw new IllegalArgumentException("instantiator cannot be null.");
        } else
        {
            this.instantiator = instantiator;
            return;
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append("[").append(id).append(", ").append(Util.className(type)).append("]").toString();
    }

    private final Class type;
    private final boolean typeNameAscii;
    private final int id;
    private Serializer serializer;
    private ObjectInstantiator instantiator;
}
