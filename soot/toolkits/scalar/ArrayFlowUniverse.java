// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayFlowUniverse.java

package soot.toolkits.scalar;

import java.util.*;

// Referenced classes of package soot.toolkits.scalar:
//            FlowUniverse

public class ArrayFlowUniverse
    implements FlowUniverse
{

    public ArrayFlowUniverse(Object elements[])
    {
        this.elements = elements;
    }

    public int size()
    {
        return elements.length;
    }

    public Iterator iterator()
    {
        return Arrays.asList(elements).iterator();
    }

    public Object[] toArray()
    {
        return elements;
    }

    protected final Object elements[];
}
