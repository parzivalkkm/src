// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReadIterator.java

package com.sun.xml.fastinfoset.stax.events;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import java.util.Iterator;

// Referenced classes of package com.sun.xml.fastinfoset.stax.events:
//            EmptyIterator

public class ReadIterator
    implements Iterator
{

    public ReadIterator()
    {
        iterator = EmptyIterator.getInstance();
    }

    public ReadIterator(Iterator iterator)
    {
        this.iterator = EmptyIterator.getInstance();
        if(iterator != null)
            this.iterator = iterator;
    }

    public boolean hasNext()
    {
        return iterator.hasNext();
    }

    public Object next()
    {
        return iterator.next();
    }

    public void remove()
    {
        throw new UnsupportedOperationException(CommonResourceBundle.getInstance().getString("message.readonlyList"));
    }

    Iterator iterator;
}
