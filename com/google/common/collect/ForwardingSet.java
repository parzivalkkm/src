// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingSet.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Set;

// Referenced classes of package com.google.common.collect:
//            ForwardingCollection, Sets

public abstract class ForwardingSet extends ForwardingCollection
    implements Set
{

    protected ForwardingSet()
    {
    }

    protected abstract Set _mthdelegate();

    public boolean equals(Object object)
    {
        return object == this || _mthdelegate().equals(object);
    }

    public int hashCode()
    {
        return _mthdelegate().hashCode();
    }

    protected boolean standardRemoveAll(Collection collection)
    {
        return Sets.removeAllImpl(this, (Collection)Preconditions.checkNotNull(collection));
    }

    protected boolean standardEquals(Object object)
    {
        return Sets.equalsImpl(this, object);
    }

    protected int standardHashCode()
    {
        return Sets.hashCodeImpl(this);
    }

    protected volatile Collection _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
