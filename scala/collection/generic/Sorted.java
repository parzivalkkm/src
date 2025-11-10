// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Sorted.scala

package scala.collection.generic;

import scala.Option;
import scala.collection.Iterator;
import scala.collection.SortedSet;
import scala.math.Ordering;

public interface Sorted
{

    public abstract Ordering ordering();

    public abstract Sorted repr();

    public abstract SortedSet keySet();

    public abstract Object firstKey();

    public abstract Object lastKey();

    public abstract int compare(Object obj, Object obj1);

    public abstract Sorted rangeImpl(Option option, Option option1);

    public abstract Sorted from(Object obj);

    public abstract Sorted until(Object obj);

    public abstract Sorted range(Object obj, Object obj1);

    public abstract Sorted to(Object obj);

    public abstract boolean hasAll(Iterator iterator);
}
