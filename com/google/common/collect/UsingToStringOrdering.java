// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UsingToStringOrdering.java

package com.google.common.collect;

import java.io.Serializable;

// Referenced classes of package com.google.common.collect:
//            Ordering

final class UsingToStringOrdering extends Ordering
    implements Serializable
{

    public int compare(Object left, Object right)
    {
        return left.toString().compareTo(right.toString());
    }

    private Object readResolve()
    {
        return INSTANCE;
    }

    public String toString()
    {
        return "Ordering.usingToString()";
    }

    private UsingToStringOrdering()
    {
    }

    static final UsingToStringOrdering INSTANCE = new UsingToStringOrdering();
    private static final long serialVersionUID = 0L;

}
