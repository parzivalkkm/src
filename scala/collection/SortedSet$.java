// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortedSet.scala

package scala.collection;

import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.SortedSetFactory;
import scala.collection.immutable.SortedSet;
import scala.math.Ordering;

// Referenced classes of package scala.collection:
//            SortedSet

public final class SortedSet$ extends SortedSetFactory
{

    public SortedSet empty(Ordering ord)
    {
        return scala.collection.immutable.SortedSet$.MODULE$.empty(ord);
    }

    public CanBuildFrom canBuildFrom(Ordering ord)
    {
        return newCanBuildFrom(ord);
    }

    public CanBuildFrom newCanBuildFrom(Ordering ord)
    {
        return super.newCanBuildFrom(ord);
    }

    public volatile scala.collection.SortedSet empty(Ordering ord)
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
