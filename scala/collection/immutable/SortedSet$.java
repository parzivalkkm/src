// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortedSet.scala

package scala.collection.immutable;

import scala.collection.SortedSet;
import scala.collection.generic.*;
import scala.math.Ordering;

// Referenced classes of package scala.collection.immutable:
//            TreeSet$, SortedSet

public final class SortedSet$ extends ImmutableSortedSetFactory
{

    public CanBuildFrom canBuildFrom(Ordering ord)
    {
        return newCanBuildFrom(ord);
    }

    public scala.collection.immutable.SortedSet empty(Ordering ord)
    {
        return TreeSet$.MODULE$.empty(ord);
    }

    public CanBuildFrom newCanBuildFrom(Ordering ord)
    {
        return super.newCanBuildFrom(ord);
    }

    public volatile SortedSet empty(Ordering ord)
    {
        return empty(ord);
    }

    private SortedSet$()
    {
    }

    public static final SortedSet$ MODULE$ = this;

    static 
    {
        new SortedSet$();
    }
}
