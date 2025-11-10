// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractSequentialIterator.java

package com.google.common.collect;

import java.util.NoSuchElementException;

// Referenced classes of package com.google.common.collect:
//            UnmodifiableIterator

public abstract class AbstractSequentialIterator extends UnmodifiableIterator
{

    protected AbstractSequentialIterator(Object firstOrNull)
    {
        nextOrNull = firstOrNull;
    }

    protected abstract Object computeNext(Object obj);

    public final boolean hasNext()
    {
        return nextOrNull != null;
    }

    public final Object next()
    {
        if(!hasNext())
            throw new NoSuchElementException();
        Object obj = nextOrNull;
        nextOrNull = computeNext(nextOrNull);
        return obj;
        Exception exception;
        exception;
        nextOrNull = computeNext(nextOrNull);
        throw exception;
    }

    private Object nextOrNull;
}
