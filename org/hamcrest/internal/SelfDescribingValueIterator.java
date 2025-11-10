// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SelfDescribingValueIterator.java

package org.hamcrest.internal;

import java.util.Iterator;
import org.hamcrest.SelfDescribing;

// Referenced classes of package org.hamcrest.internal:
//            SelfDescribingValue

public class SelfDescribingValueIterator
    implements Iterator
{

    public SelfDescribingValueIterator(Iterator values)
    {
        this.values = values;
    }

    public boolean hasNext()
    {
        return values.hasNext();
    }

    public SelfDescribing next()
    {
        return new SelfDescribingValue(values.next());
    }

    public void remove()
    {
        values.remove();
    }

    public volatile Object next()
    {
        return next();
    }

    private Iterator values;
}
