// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TreeSet.scala

package scala.collection.immutable;

import scala.Serializable;
import scala.collection.SortedSet;
import scala.collection.generic.ImmutableSortedSetFactory;
import scala.collection.mutable.Builder;
import scala.collection.mutable.SetBuilder;
import scala.math.Ordering;

// Referenced classes of package scala.collection.immutable:
//            TreeSet

public final class TreeSet$ extends ImmutableSortedSetFactory
    implements Serializable
{

    public Builder implicitBuilder(Ordering ordering)
    {
        return newBuilder(ordering);
    }

    public Builder newBuilder(Ordering ordering)
    {
        return new SetBuilder(empty(ordering));
    }

    public TreeSet empty(Ordering ordering)
    {
        return new TreeSet(ordering);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile SortedSet empty(Ordering ord)
    {
        return empty(ord);
    }

    private TreeSet$()
    {
    }

    public static final TreeSet$ MODULE$ = this;

    static 
    {
        new TreeSet$();
    }
}
