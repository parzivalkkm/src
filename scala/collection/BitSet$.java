// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BitSet.scala

package scala.collection;

import scala.collection.generic.BitSetFactory;
import scala.collection.generic.CanBuildFrom;
import scala.collection.mutable.Builder;

// Referenced classes of package scala.collection:
//            BitSet, Seq

public final class BitSet$
    implements BitSetFactory
{

    public BitSet apply(Seq elems)
    {
        return scala.collection.generic.BitSetFactory.class.apply(this, elems);
    }

    public CanBuildFrom bitsetCanBuildFrom()
    {
        return scala.collection.generic.BitSetFactory.class.bitsetCanBuildFrom(this);
    }

    public BitSet empty()
    {
        return empty;
    }

    public Builder newBuilder()
    {
        return scala.collection.immutable.BitSet$.MODULE$.newBuilder();
    }

    public CanBuildFrom canBuildFrom()
    {
        return bitsetCanBuildFrom();
    }

    private BitSet$()
    {
        scala.collection.generic.BitSetFactory.class.$init$(this);
        empty = scala.collection.immutable.BitSet$.MODULE$.empty();
    }

    public static final BitSet$ MODULE$ = this;
    private final BitSet empty;

    static 
    {
        new BitSet$();
    }
}
