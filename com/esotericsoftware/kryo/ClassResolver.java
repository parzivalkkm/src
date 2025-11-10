// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassResolver.java

package com.esotericsoftware.kryo;

import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;

// Referenced classes of package com.esotericsoftware.kryo:
//            Kryo, Registration

public interface ClassResolver
{

    public abstract void setKryo(Kryo kryo);

    public abstract Registration register(Registration registration);

    public abstract Registration unregister(int i);

    public abstract Registration registerImplicit(Class class1);

    public abstract Registration getRegistration(Class class1);

    public abstract Registration getRegistration(int i);

    public abstract Registration writeClass(Output output, Class class1);

    public abstract Registration readClass(Input input);

    public abstract void reset();
}
