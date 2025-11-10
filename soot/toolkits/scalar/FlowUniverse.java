// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowUniverse.java

package soot.toolkits.scalar;

import java.util.Iterator;

public interface FlowUniverse
    extends Iterable
{

    public abstract int size();

    public abstract Iterator iterator();

    public abstract Object[] toArray();
}
