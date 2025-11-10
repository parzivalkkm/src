// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CachingTransformingList.java

package polyglot.util;

import java.util.*;

// Referenced classes of package polyglot.util:
//            TransformingList, Transformation

public class CachingTransformingList extends TransformingList
{

    public CachingTransformingList(Collection underlying, Transformation trans)
    {
        this(((List) (new ArrayList(underlying))), trans);
    }

    public CachingTransformingList(List underlying, Transformation trans)
    {
        super(underlying, trans);
        cache = new ArrayList(Collections.nCopies(underlying.size(), null));
    }

    public Object get(int index)
    {
        Object o = cache.get(index);
        if(o == null)
        {
            o = trans.transform(underlying.get(index));
            cache.set(index, o);
        }
        return o;
    }

    ArrayList cache;
}
