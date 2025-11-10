// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KryoSerializable.java

package com.esotericsoftware.kryo;

import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;

// Referenced classes of package com.esotericsoftware.kryo:
//            Kryo

public interface KryoSerializable
{

    public abstract void write(Kryo kryo, Output output);

    public abstract void read(Kryo kryo, Input input);
}
