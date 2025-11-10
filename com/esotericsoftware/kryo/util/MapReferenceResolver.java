// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapReferenceResolver.java

package com.esotericsoftware.kryo.util;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryo.ReferenceResolver;
import java.util.ArrayList;

// Referenced classes of package com.esotericsoftware.kryo.util:
//            IdentityObjectIntMap, Util

public class MapReferenceResolver
    implements ReferenceResolver
{

    public MapReferenceResolver()
    {
        this(2048);
    }

    public MapReferenceResolver(int maximumCapacity)
    {
        writtenObjects = new IdentityObjectIntMap();
        readObjects = new ArrayList();
        this.maximumCapacity = maximumCapacity;
    }

    public void setKryo(Kryo kryo)
    {
        this.kryo = kryo;
    }

    public int addWrittenObject(Object object)
    {
        int id = writtenObjects.size;
        writtenObjects.put(object, id);
        return id;
    }

    public int getWrittenId(Object object)
    {
        return writtenObjects.get(object, -1);
    }

    public int nextReadId(Class type)
    {
        int id = readObjects.size();
        readObjects.add(null);
        return id;
    }

    public void setReadObject(int id, Object object)
    {
        readObjects.set(id, object);
    }

    public Object getReadObject(Class type, int id)
    {
        return readObjects.get(id);
    }

    public void reset()
    {
        int size = readObjects.size();
        readObjects.clear();
        if(size > maximumCapacity)
        {
            readObjects.trimToSize();
            readObjects.ensureCapacity(maximumCapacity);
        }
        writtenObjects.clear(maximumCapacity);
    }

    public boolean useReferences(Class type)
    {
        return !Util.isWrapperClass(type) && !Util.isEnum(type);
    }

    private static final int DEFAULT_CAPACITY = 2048;
    protected Kryo kryo;
    protected final IdentityObjectIntMap writtenObjects;
    protected final ArrayList readObjects;
    private final int maximumCapacity;
}
