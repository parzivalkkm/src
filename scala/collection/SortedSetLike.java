// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortedSetLike.scala

package scala.collection;

import scala.Option;
import scala.collection.generic.Sorted;
import scala.math.Ordering;

// Referenced classes of package scala.collection:
//            SetLike, GenSet, SortedSet

public interface SortedSetLike
    extends Sorted, SetLike
{

    public abstract boolean scala$collection$SortedSetLike$$super$subsetOf(GenSet genset);

    public abstract Ordering ordering();

    public abstract SortedSet keySet();

    public abstract Object firstKey();

    public abstract Object lastKey();

    public abstract SortedSet rangeImpl(Option option, Option option1);

    public abstract SortedSet from(Object obj);

    public abstract SortedSet until(Object obj);

    public abstract SortedSet range(Object obj, Object obj1);

    public abstract boolean subsetOf(GenSet genset);
}
