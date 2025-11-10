// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CollectionFlowUniverse.java

package soot.toolkits.scalar;

import java.util.*;

// Referenced classes of package soot.toolkits.scalar:
//            FlowUniverse

public class CollectionFlowUniverse
    implements FlowUniverse
{

    public CollectionFlowUniverse(Collection elements)
    {
        this.elements = new HashSet(elements);
    }

    public int size()
    {
        return elements.size();
    }

    public Iterator iterator()
    {
        return elements.iterator();
    }

    public Object[] toArray()
    {
        Object temp[] = (Object[])elements.toArray();
        return temp;
    }

    protected final Set elements;
}
