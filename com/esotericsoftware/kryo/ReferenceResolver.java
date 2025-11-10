// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReferenceResolver.java

package com.esotericsoftware.kryo;


// Referenced classes of package com.esotericsoftware.kryo:
//            Kryo

public interface ReferenceResolver
{

    public abstract void setKryo(Kryo kryo);

    public abstract int getWrittenId(Object obj);

    public abstract int addWrittenObject(Object obj);

    public abstract int nextReadId(Class class1);

    public abstract void setReadObject(int i, Object obj);

    public abstract Object getReadObject(Class class1, int i);

    public abstract void reset();

    public abstract boolean useReferences(Class class1);
}
