// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BitSet.scala

package scala.collection.mutable;

import scala.Array$;
import scala.Serializable;
import scala.collection.BitSet;
import scala.collection.Seq;
import scala.collection.generic.BitSetFactory;
import scala.collection.generic.CanBuildFrom;

// Referenced classes of package scala.collection.mutable:
//            BitSet, GrowingBuilder, Builder

public final class BitSet$
    implements BitSetFactory, Serializable
{

    public BitSet apply(Seq elems)
    {
        return scala.collection.generic.BitSetFactory.class.apply(this, elems);
    }

    public CanBuildFrom bitsetCanBuildFrom()
    {
        return scala.collection.generic.BitSetFactory.class.bitsetCanBuildFrom(this);
    }

    public scala.collection.mutable.BitSet empty()
    {
        return new scala.collection.mutable.BitSet();
    }

    public Builder newBuilder()
    {
        return new GrowingBuilder(empty());
    }

    public CanBuildFrom canBuildFrom()
    {
        return bitsetCanBuildFrom();
    }

    public scala.collection.mutable.BitSet fromBitMask(long elems[])
    {
        int len = elems.length;
        long a[] = new long[len];
        Array$.MODULE$.copy(elems, 0, a, 0, len);
        return new scala.collection.mutable.BitSet(a);
    }

    public scala.collection.mutable.BitSet fromBitMaskNoCopy(long elems[])
    {
        return new scala.collection.mutable.BitSet(elems);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile BitSet empty()
    {
        return empty();
    }

    private BitSet$()
    {
        scala.collection.generic.BitSetFactory.class.$init$(this);
    }

    public static final BitSet$ MODULE$ = this;

    static 
    {
        new BitSet$();
    }
}
