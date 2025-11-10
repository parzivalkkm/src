// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KeyedValues.java

package org.jfree.data;

import java.util.List;

// Referenced classes of package org.jfree.data:
//            Values

public interface KeyedValues
    extends Values
{

    public abstract Comparable getKey(int i);

    public abstract int getIndex(Comparable comparable);

    public abstract List getKeys();

    public abstract Number getValue(Comparable comparable);
}
