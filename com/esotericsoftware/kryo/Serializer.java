// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Serializer.java

package com.esotericsoftware.kryo;

import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;

// Referenced classes of package com.esotericsoftware.kryo:
//            KryoException, Kryo

public abstract class Serializer
{

    public Serializer()
    {
    }

    public Serializer(boolean acceptsNull)
    {
        this.acceptsNull = acceptsNull;
    }

    public Serializer(boolean acceptsNull, boolean immutable)
    {
        this.acceptsNull = acceptsNull;
        this.immutable = immutable;
    }

    public abstract void write(Kryo kryo, Output output, Object obj);

    public abstract Object read(Kryo kryo, Input input, Class class1);

    public boolean getAcceptsNull()
    {
        return acceptsNull;
    }

    public void setAcceptsNull(boolean acceptsNull)
    {
        this.acceptsNull = acceptsNull;
    }

    public boolean isImmutable()
    {
        return immutable;
    }

    public void setImmutable(boolean immutable)
    {
        this.immutable = immutable;
    }

    public Object copy(Kryo kryo, Object original)
    {
        if(isImmutable())
            return original;
        else
            throw new KryoException((new StringBuilder()).append("Serializer does not support copy: ").append(getClass().getName()).toString());
    }

    private boolean acceptsNull;
    private boolean immutable;
}
