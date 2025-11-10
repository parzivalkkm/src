// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortedMap.scala

package scala.collection;

import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.SortedMapFactory;
import scala.math.Ordering;

// Referenced classes of package scala.collection:
//            SortedMap

public final class SortedMap$ extends SortedMapFactory
{

    public SortedMap empty(Ordering ord)
    {
        return scala.collection.immutable.SortedMap$.MODULE$.empty(ord);
    }

    public CanBuildFrom canBuildFrom(Ordering ord)
    {
        return new scala.collection.generic.SortedMapFactory.SortedMapCanBuildFrom(this, ord);
    }

    private SortedMap$()
    {
    }

    public static final SortedMap$ MODULE$ = this;

    static 
    {
        new SortedMap$();
    }
}
