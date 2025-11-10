// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KryoCopyable.java

package com.esotericsoftware.kryo;


// Referenced classes of package com.esotericsoftware.kryo:
//            Kryo

public interface KryoCopyable
{

    public abstract Object copy(Kryo kryo);
}
