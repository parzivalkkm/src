// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableSerializer.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.Serializer;

public abstract class ImmutableSerializer extends Serializer
{

    public ImmutableSerializer()
    {
        setImmutable(true);
    }
}
