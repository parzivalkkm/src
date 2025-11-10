// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnmodifiableListIterator.java

package com.google.common.collect;

import java.util.ListIterator;

// Referenced classes of package com.google.common.collect:
//            UnmodifiableIterator

public abstract class UnmodifiableListIterator extends UnmodifiableIterator
    implements ListIterator
{

    protected UnmodifiableListIterator()
    {
    }

    /**
     * @deprecated Method add is deprecated
     */

    public final void add(Object e)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method set is deprecated
     */

    public final void set(Object e)
    {
        throw new UnsupportedOperationException();
    }
}
