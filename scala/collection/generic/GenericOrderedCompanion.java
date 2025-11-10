// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericOrderedCompanion.scala

package scala.collection.generic;

import scala.collection.Seq;
import scala.collection.Traversable;
import scala.collection.mutable.Builder;
import scala.math.Ordering;

public abstract class GenericOrderedCompanion
{

    public abstract Builder newBuilder(Ordering ordering);

    public Traversable empty(Ordering evidence$1)
    {
        return (Traversable)newBuilder(evidence$1).result();
    }

    public Traversable apply(Seq elems, Ordering ord)
    {
        Builder b = newBuilder(ord);
        b.$plus$plus$eq(elems);
        return (Traversable)b.result();
    }

    public GenericOrderedCompanion()
    {
    }
}
