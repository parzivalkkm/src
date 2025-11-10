// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BitSet.scala

package scala.collection.immutable;

import scala.Array$;
import scala.Function1;
import scala.Serializable;
import scala.collection.BitSet;
import scala.collection.Seq;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.generic.BitSetFactory;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.Growable;
import scala.collection.mutable.Builder;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            BitSet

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

    public scala.collection.immutable.BitSet empty()
    {
        return empty;
    }

    public Builder newBuilder()
    {
        return new Builder() {

            public void sizeHint(int size)
            {
                scala.collection.mutable.Builder.class.sizeHint(this, size);
            }

            public void sizeHint(TraversableLike coll)
            {
                scala.collection.mutable.Builder.class.sizeHint(this, coll);
            }

            public void sizeHint(TraversableLike coll, int delta)
            {
                scala.collection.mutable.Builder.class.sizeHint(this, coll, delta);
            }

            public void sizeHintBounded(int size, TraversableLike boundingColl)
            {
                scala.collection.mutable.Builder.class.sizeHintBounded(this, size, boundingColl);
            }

            public Builder mapResult(Function1 f)
            {
                return scala.collection.mutable.Builder.class.mapResult(this, f);
            }

            public Growable $plus$eq(Object elem1, Object elem2, Seq elems)
            {
                return scala.collection.generic.Growable.class.$plus$eq(this, elem1, elem2, elems);
            }

            public Growable $plus$plus$eq(TraversableOnce xs)
            {
                return scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
            }

            public anon._cls1 $plus$eq(int x)
            {
                b.$plus$eq(x);
                return this;
            }

            public void clear()
            {
                b.clear();
            }

            public scala.collection.immutable.BitSet result()
            {
                return b.toImmutable();
            }

            public volatile Object result()
            {
                return result();
            }

            public volatile Growable $plus$eq(Object elem)
            {
                return $plus$eq(BoxesRunTime.unboxToInt(elem));
            }

            public volatile Builder $plus$eq(Object elem)
            {
                return $plus$eq(BoxesRunTime.unboxToInt(elem));
            }

            private final scala.collection.mutable.BitSet b = new scala.collection.mutable.BitSet();

            public 
            {
                scala.collection.generic.Growable.class.$init$(this);
                scala.collection.mutable.Builder.class.$init$(this);
            }
        }
;
    }

    public CanBuildFrom canBuildFrom()
    {
        return bitsetCanBuildFrom();
    }

    /**
     * @deprecated Method fromArray is deprecated
     */

    public scala.collection.immutable.BitSet fromArray(long elems[])
    {
        return fromBitMaskNoCopy(elems);
    }

    public scala.collection.immutable.BitSet fromBitMask(long elems[])
    {
        int len = elems.length;
        if(len != 0) goto _L2; else goto _L1
_L1:
        empty();
          goto _L3
_L2:
        if(len != 1) goto _L5; else goto _L4
_L4:
        new BitSet.BitSet1(elems[0]);
          goto _L3
_L5:
        if(len != 2) goto _L7; else goto _L6
_L6:
        new BitSet.BitSet2(elems[0], elems[1]);
          goto _L3
_L7:
        long a[];
        a = new long[len];
        Array$.MODULE$.copy(elems, 0, a, 0, len);
        new BitSet.BitSetN(a);
_L3:
        return;
    }

    public scala.collection.immutable.BitSet fromBitMaskNoCopy(long elems[])
    {
        int len = elems.length;
        return ((scala.collection.immutable.BitSet) (len != 0 ? len != 1 ? len != 2 ? new BitSet.BitSetN(elems) : new BitSet.BitSet2(elems[0], elems[1]) : new BitSet.BitSet1(elems[0]) : empty()));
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
    private final scala.collection.immutable.BitSet empty = new BitSet.BitSet1(0L);

    static 
    {
        new BitSet$();
    }
}
