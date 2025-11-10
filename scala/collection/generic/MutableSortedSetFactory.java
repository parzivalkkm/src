// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MutableSortedSetFactory.scala

package scala.collection.generic;

import scala.collection.mutable.Builder;
import scala.collection.mutable.GrowingBuilder;
import scala.math.Ordering;

// Referenced classes of package scala.collection.generic:
//            SortedSetFactory, Growable

public abstract class MutableSortedSetFactory extends SortedSetFactory
{

    public Builder newBuilder(Ordering ord)
    {
        return new GrowingBuilder((Growable)empty(ord));
    }

    public MutableSortedSetFactory()
    {
    }
}
