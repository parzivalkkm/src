// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListReferenceResolver.java

package com.esotericsoftware.kryo.util;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryo.ReferenceResolver;
import java.util.ArrayList;

// Referenced classes of package com.esotericsoftware.kryo.util:
//            Util

public class ListReferenceResolver
    implements ReferenceResolver
{

    public ListReferenceResolver()
    {
    }

    public void setKryo(Kryo kryo)
    {
        this.kryo = kryo;
    }

    public int addWrittenObject(Object object)
    {
        int id = seenObjects.size();
        seenObjects.add(object);
        return id;
    }

    public int getWrittenId(Object object)
    {
        int i = 0;
        for(int n = seenObjects.size(); i < n; i++)
            if(seenObjects.get(i) == object)
                return i;

        return -1;
    }

    public int nextReadId(Class type)
    {
        int id = seenObjects.size();
        seenObjects.add(null);
        return id;
    }

    public void setReadObject(int id, Object object)
    {
        seenObjects.set(id, object);
    }

    public Object getReadObject(Class type, int id)
    {
        return seenObjects.get(id);
    }

    public void reset()
    {
        seenObjects.clear();
    }

    public boolean useReferences(Class type)
    {
        return !Util.isWrapperClass(type) && !Util.isEnum(type);
    }

    protected Kryo kryo;
    protected final ArrayList seenObjects = new ArrayList();
}
