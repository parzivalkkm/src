// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Chain.java

package soot.util;

import java.io.Serializable;
import java.util.*;

public interface Chain
    extends Collection, Serializable
{

    public abstract void insertBefore(Object obj, Object obj1);

    public abstract void insertAfter(Object obj, Object obj1);

    public abstract void insertBefore(Chain chain, Object obj);

    public abstract void insertAfter(Chain chain, Object obj);

    public abstract void insertBefore(List list, Object obj);

    public abstract void insertAfter(List list, Object obj);

    public abstract void insertBefore(Collection collection, Object obj);

    public abstract void insertAfter(Collection collection, Object obj);

    public abstract void swapWith(Object obj, Object obj1);

    public abstract boolean remove(Object obj);

    public abstract void addFirst(Object obj);

    public abstract void addLast(Object obj);

    public abstract void removeFirst();

    public abstract void removeLast();

    public abstract boolean follows(Object obj, Object obj1);

    public abstract Object getFirst();

    public abstract Object getLast();

    public abstract Object getSuccOf(Object obj);

    public abstract Object getPredOf(Object obj);

    public abstract Iterator snapshotIterator();

    public abstract Iterator iterator();

    public abstract Iterator iterator(Object obj);

    public abstract Iterator iterator(Object obj, Object obj1);

    public abstract int size();

    public abstract long getModificationCount();

    public abstract Collection getElementsUnsorted();
}
