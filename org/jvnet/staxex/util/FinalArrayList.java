// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FinalArrayList.java

package org.jvnet.staxex.util;

import java.util.ArrayList;
import java.util.Collection;

public final class FinalArrayList extends ArrayList
{

    public FinalArrayList(int initialCapacity)
    {
        super(initialCapacity);
    }

    public FinalArrayList()
    {
    }

    public FinalArrayList(Collection collection)
    {
        super(collection);
    }
}
