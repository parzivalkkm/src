// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TransformingList.java

package polyglot.util;

import java.util.*;

// Referenced classes of package polyglot.util:
//            Transformation

public class TransformingList extends AbstractList
{

    public TransformingList(Collection underlying, Transformation trans)
    {
        this(((List) (new ArrayList(underlying))), trans);
    }

    public TransformingList(List underlying, Transformation trans)
    {
        this.underlying = underlying;
        this.trans = trans;
    }

    public int size()
    {
        return underlying.size();
    }

    public Object get(int index)
    {
        return trans.transform(underlying.get(index));
    }

    protected final Transformation trans;
    protected final List underlying;
}
