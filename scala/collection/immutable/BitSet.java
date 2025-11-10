// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BitSet.scala

package scala.collection.immutable;

import scala.Function1;
import scala.Option;
import scala.Predef$;
import scala.Serializable;
import scala.collection.AbstractSet;
import scala.collection.BitSetLike;
import scala.collection.BitSetLike$;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenSetLike;
import scala.collection.GenTraversable;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.Set;
import scala.collection.SetLike;
import scala.collection.SortedSet;
import scala.collection.SortedSetLike;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.Growable;
import scala.collection.generic.Sorted;
import scala.collection.generic.Subtractable;
import scala.collection.mutable.Builder;
import scala.collection.mutable.StringBuilder;
import scala.collection.parallel.Combiner;
import scala.math.Ordering;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            SortedSet, BitSet$, Set, Traversable, 
//            Iterable

public abstract class BitSet extends AbstractSet
    implements scala.collection.immutable.SortedSet, scala.collection.BitSet, Serializable
{
    public static class BitSet1 extends BitSet
    {

        public long elems()
        {
            return elems;
        }

        public int nwords()
        {
            return 1;
        }

        public long word(int idx)
        {
            return idx != 0 ? 0L : elems();
        }

        public BitSet updateWord(int idx, long w)
        {
            return ((BitSet) (idx != 0 ? idx != 1 ? fromBitMaskNoCopy(BitSetLike$.MODULE$.updateArray(new long[] {
                elems()
            }, idx, w)) : new BitSet2(elems(), w) : new BitSet1(w)));
        }

        private final long elems;

        public BitSet1(long elems)
        {
            this.elems = elems;
            super();
        }
    }

    public static class BitSet2 extends BitSet
    {

        public long elems0()
        {
            return elems0;
        }

        public int nwords()
        {
            return 2;
        }

        public long word(int idx)
        {
            return idx != 0 ? idx != 1 ? 0L : elems1 : elems0();
        }

        public BitSet updateWord(int idx, long w)
        {
            return ((BitSet) (idx != 0 ? idx != 1 ? fromBitMaskNoCopy(BitSetLike$.MODULE$.updateArray(new long[] {
                elems0(), elems1
            }, idx, w)) : new BitSet2(elems0(), w) : new BitSet2(w, elems1)));
        }

        private final long elems0;
        private final long elems1;

        public BitSet2(long elems0, long elems1)
        {
            this.elems0 = elems0;
            this.elems1 = elems1;
            super();
        }
    }

    public static class BitSetN extends BitSet
    {

        public long[] elems()
        {
            return elems;
        }

        public int nwords()
        {
            return elems().length;
        }

        public long word(int idx)
        {
            return idx >= nwords() ? 0L : elems()[idx];
        }

        public BitSet updateWord(int idx, long w)
        {
            return fromBitMaskNoCopy(BitSetLike$.MODULE$.updateArray(elems(), idx, w));
        }

        private final long elems[];

        public BitSetN(long elems[])
        {
            this.elems = elems;
            super();
        }
    }


    public static CanBuildFrom bitsetCanBuildFrom()
    {
        return BitSet$.MODULE$.bitsetCanBuildFrom();
    }

    public static BitSet fromBitMask(long al[])
    {
        return BitSet$.MODULE$.fromBitMask(al);
    }

    public static CanBuildFrom canBuildFrom()
    {
        return BitSet$.MODULE$.canBuildFrom();
    }

    public long[] toBitMask()
    {
        return scala.collection.BitSetLike.class.toBitMask(this);
    }

    public int size()
    {
        return scala.collection.BitSetLike.class.size(this);
    }

    public Ordering ordering()
    {
        return scala.collection.BitSetLike.class.ordering(this);
    }

    public BitSetLike rangeImpl(Option from, Option until)
    {
        return scala.collection.BitSetLike.class.rangeImpl(this, from, until);
    }

    public Iterator iterator()
    {
        return scala.collection.BitSetLike.class.iterator(this);
    }

    public void foreach(Function1 f)
    {
        scala.collection.BitSetLike.class.foreach(this, f);
    }

    public BitSetLike $bar(scala.collection.BitSet other)
    {
        return scala.collection.BitSetLike.class.$bar(this, other);
    }

    public BitSetLike $amp(scala.collection.BitSet other)
    {
        return scala.collection.BitSetLike.class.$amp(this, other);
    }

    public BitSetLike $amp$tilde(scala.collection.BitSet other)
    {
        return scala.collection.BitSetLike.class.$amp$tilde(this, other);
    }

    public BitSetLike $up(scala.collection.BitSet other)
    {
        return scala.collection.BitSetLike.class.$up(this, other);
    }

    public boolean contains(int elem)
    {
        return scala.collection.BitSetLike.class.contains(this, elem);
    }

    public boolean subsetOf(scala.collection.BitSet other)
    {
        return scala.collection.BitSetLike.class.subsetOf(this, other);
    }

    public StringBuilder addString(StringBuilder sb, String start, String sep, String end)
    {
        return scala.collection.BitSetLike.class.addString(this, sb, start, sep, end);
    }

    public String stringPrefix()
    {
        return scala.collection.BitSetLike.class.stringPrefix(this);
    }

    public boolean scala$collection$SortedSetLike$$super$subsetOf(GenSet that)
    {
        return scala.collection.GenSetLike.class.subsetOf(this, that);
    }

    public SortedSet keySet()
    {
        return scala.collection.SortedSetLike.class.keySet(this);
    }

    public Object firstKey()
    {
        return scala.collection.SortedSetLike.class.firstKey(this);
    }

    public Object lastKey()
    {
        return scala.collection.SortedSetLike.class.lastKey(this);
    }

    public SortedSet from(Object from)
    {
        return scala.collection.SortedSetLike.class.from(this, from);
    }

    public SortedSet until(Object until)
    {
        return scala.collection.SortedSetLike.class.until(this, until);
    }

    public SortedSet range(Object from, Object until)
    {
        return scala.collection.SortedSetLike.class.range(this, from, until);
    }

    public boolean subsetOf(GenSet that)
    {
        return scala.collection.SortedSetLike.class.subsetOf(this, that);
    }

    public int compare(Object k0, Object k1)
    {
        return scala.collection.generic.Sorted.class.compare(this, k0, k1);
    }

    public Sorted to(Object to)
    {
        return scala.collection.generic.Sorted.class.to(this, to);
    }

    public boolean hasAll(Iterator j)
    {
        return scala.collection.generic.Sorted.class.hasAll(this, j);
    }

    public GenericCompanion companion()
    {
        return Set.class.companion(this);
    }

    public scala.collection.immutable.Set toSet()
    {
        return Set.class.toSet(this);
    }

    public scala.collection.immutable.Set seq()
    {
        return Set.class.seq(this);
    }

    public Combiner parCombiner()
    {
        return Set.class.parCombiner(this);
    }

    public BitSet empty()
    {
        return BitSet$.MODULE$.empty();
    }

    /**
     * @deprecated Method fromArray is deprecated
     */

    public BitSet fromArray(long elems[])
    {
        return fromBitMaskNoCopy(elems);
    }

    public BitSet fromBitMaskNoCopy(long elems[])
    {
        return BitSet$.MODULE$.fromBitMaskNoCopy(elems);
    }

    public abstract BitSet updateWord(int i, long l);

    public BitSet $plus(int elem)
    {
        boolean flag = elem >= 0;
        Predef$ predef$ = Predef$.MODULE$;
        int idx;
        if(flag)
            return contains(elem) ? this : updateWord(idx = elem >> BitSetLike$.MODULE$.LogWL(), word(idx) | 1L << elem);
        else
            throw new IllegalArgumentException((new StringBuilder()).append("requirement failed: ").append("bitset element must be >= 0").toString());
    }

    public BitSet $minus(int elem)
    {
        boolean flag = elem >= 0;
        Predef$ predef$ = Predef$.MODULE$;
        int idx;
        if(flag)
            return contains(elem) ? updateWord(idx = elem >> BitSetLike$.MODULE$.LogWL(), word(idx) & ~(1L << elem)) : this;
        else
            throw new IllegalArgumentException((new StringBuilder()).append("requirement failed: ").append("bitset element must be >= 0").toString());
    }

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile Subtractable repr()
    {
        return (Subtractable)repr();
    }

    public volatile Sorted repr()
    {
        return (Sorted)repr();
    }

    public volatile TraversableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile TraversableView view()
    {
        return view();
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Traversable thisCollection()
    {
        return thisCollection();
    }

    public volatile Object apply(Object v1)
    {
        return BoxesRunTime.boxToBoolean(apply(v1));
    }

    public volatile Object diff(GenSet that)
    {
        return diff(that);
    }

    public volatile Object union(GenSet that)
    {
        return union(that);
    }

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile TraversableOnce seq()
    {
        return seq();
    }

    public volatile Traversable seq()
    {
        return seq();
    }

    public volatile Iterable seq()
    {
        return seq();
    }

    public volatile Set seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Traversable seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Iterable seq()
    {
        return seq();
    }

    public volatile GenSet toSet()
    {
        return toSet();
    }

    public volatile Sorted range(Object from, Object until)
    {
        return range(from, until);
    }

    public volatile Sorted until(Object until)
    {
        return until(until);
    }

    public volatile Sorted from(Object from)
    {
        return from(from);
    }

    public volatile boolean contains(Object elem)
    {
        return contains(BoxesRunTime.unboxToInt(elem));
    }

    public volatile Sorted rangeImpl(Option from, Option until)
    {
        return rangeImpl(from, until);
    }

    public volatile SortedSet rangeImpl(Option from, Option until)
    {
        return (SortedSet)rangeImpl(from, until);
    }

    public volatile Object $minus(Object elem)
    {
        return $minus(BoxesRunTime.unboxToInt(elem));
    }

    public volatile Subtractable $minus(Object elem)
    {
        return $minus(BoxesRunTime.unboxToInt(elem));
    }

    public volatile Set $minus(Object elem)
    {
        return $minus(BoxesRunTime.unboxToInt(elem));
    }

    public volatile Object $plus(Object elem)
    {
        return $plus(BoxesRunTime.unboxToInt(elem));
    }

    public volatile Set $plus(Object elem)
    {
        return $plus(BoxesRunTime.unboxToInt(elem));
    }

    public volatile BitSetLike fromBitMaskNoCopy(long elems[])
    {
        return fromBitMaskNoCopy(elems);
    }

    public volatile Set empty()
    {
        return empty();
    }

    public volatile BitSetLike empty()
    {
        return empty();
    }

    public volatile GenSet empty()
    {
        return empty();
    }

    public volatile SortedSet empty()
    {
        return empty();
    }

    public volatile scala.collection.immutable.SortedSet empty()
    {
        return empty();
    }

    public volatile scala.collection.BitSet empty()
    {
        return empty();
    }

    public BitSet()
    {
        Traversable.class.$init$(this);
        Iterable.class.$init$(this);
        Set.class.$init$(this);
        scala.collection.generic.Sorted.class.$init$(this);
        scala.collection.SortedSetLike.class.$init$(this);
        scala.collection.SortedSet.class.$init$(this);
        SortedSet.class.$init$(this);
        scala.collection.BitSetLike.class.$init$(this);
        scala.collection.class..init.(this);
    }

    public static final long serialVersionUID = 0x165cf932cdeac6caL;

    // Unreferenced inner class scala/collection/immutable/BitSet$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements Builder
    {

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

        public .anon._cls1 $plus$eq(int x)
        {
            b.$plus$eq(x);
            return this;
        }

        public void clear()
        {
            b.clear();
        }

        public BitSet result()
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

}
