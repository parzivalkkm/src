// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KeyedValues2D.java

package org.jfree.data;

import java.util.List;

// Referenced classes of package org.jfree.data:
//            Values2D

public interface KeyedValues2D
    extends Values2D
{

    public abstract Comparable getRowKey(int i);

    public abstract int getRowIndex(Comparable comparable);

    public abstract List getRowKeys();

    public abstract Comparable getColumnKey(int i);

    public abstract int getColumnIndex(Comparable comparable);

    public abstract List getColumnKeys();

    public abstract Number getValue(Comparable comparable, Comparable comparable1);
}
