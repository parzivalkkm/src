// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashMapReferenceResolver.java

package com.esotericsoftware.kryo.util;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryo.ReferenceResolver;
import java.util.ArrayList;
import java.util.IdentityHashMap;

// Referenced classes of package com.esotericsoftware.kryo.util:
//            Util

public class HashMapReferenceResolver
    implements ReferenceResolver
{

    public HashMapReferenceResolver()
    {
    }

    public void setKryo(Kryo kryo)
    {
        this.kryo = kryo;
    }

    public int addWrittenObject(Object object)
    {
        int id = writtenObjects.size();
        writtenObjects.put(object, Integer.valueOf(id));
        return id;
    }

    public int getWrittenId(Object object)
    {
        Integer id = (Integer)writtenObjects.get(object);
        if(id == null)
            return -1;
        else
            return id.intValue();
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
        readObjects.clear();
        writtenObjects.clear();
    }

    public boolean useReferences(Class type)
    {
        return !Util.isWrapperClass(type) && !Util.isEnum(type);
    }

    protected Kryo kryo;
    protected final IdentityHashMap writtenObjects = new IdentityHashMap();
    protected final ArrayList readObjects = new ArrayList();
}
