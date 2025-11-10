// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BitSet.scala

package scala.collection.mutable;

import scala.Array$;
import scala.Function1;
import scala.Option;
import scala.Predef$;
import scala.Serializable;
import scala.collection.BitSetLike;
import scala.collection.BitSetLike$;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenSetLike;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.IterableLike;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.Set;
import scala.collection.SetLike;
import scala.collection.SortedSet;
import scala.collection.SortedSetLike;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableView;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.Growable;
import scala.collection.generic.Shrinkable;
import scala.collection.generic.Sorted;
import scala.collection.generic.Subtractable;
import scala.collection.immutable.BitSet$;
import scala.math.Ordering;
import scala.runtime.BoxesRunTime;
import scala.runtime.RichInt$;

// Referenced classes of package scala.collection.mutable:
//            AbstractSet, SortedSet, BitSet$, SetLike, 
//            Set, StringBuilder, Builder

public class BitSet extends AbstractSet
    implements scala.collection.mutable.SortedSet, scala.collection.BitSet, Serializable
{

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

    public long[] elems()
    {
        return elems;
    }

    public void elems_$eq(long x$1[])
    {
        elems = x$1;
    }

    public BitSet empty()
    {
        return BitSet$.MODULE$.empty();
    }

    public int nwords()
    {
        return elems().length;
    }

    public long word(int idx)
    {
        return idx >= nwords() ? 0L : elems()[idx];
    }

    private void updateWord(int idx, long w)
    {
        if(idx >= nwords())
        {
            int newlen;
            for(newlen = nwords(); idx >= newlen; newlen *= 2);
            long elems1[] = new long[newlen];
            Array$.MODULE$.copy(elems(), 0, elems1, 0, nwords());
            elems_$eq(elems1);
        }
        elems()[idx] = w;
    }

    public BitSet fromBitMaskNoCopy(long words[])
    {
        return new BitSet(words);
    }

    public boolean add(int elem)
    {
        Predef$.MODULE$.require(elem >= 0);
        if(!contains(elem)) goto _L2; else goto _L1
_L1:
        false;
          goto _L3
_L2:
        int idx = elem >> BitSetLike$.MODULE$.LogWL();
        updateWord(idx, word(idx) | 1L << elem);
        true;
_L3:
        return;
    }

    public boolean remove(int elem)
    {
        Predef$.MODULE$.require(elem >= 0);
        if(!contains(elem)) goto _L2; else goto _L1
_L1:
        int idx = elem >> BitSetLike$.MODULE$.LogWL();
        updateWord(idx, word(idx) & ~(1L << elem));
        true;
          goto _L3
_L2:
        false;
_L3:
        return;
    }

    public BitSet $plus$eq(int elem)
    {
        add(elem);
        return this;
    }

    public BitSet $minus$eq(int elem)
    {
        remove(elem);
        return this;
    }

    public void clear()
    {
        elems_$eq(new long[elems().length]);
    }

    public scala.collection.immutable.BitSet toImmutable()
    {
        return BitSet$.MODULE$.fromBitMaskNoCopy(elems());
    }

    public BitSet clone()
    {
        long elems1[] = new long[elems().length];
        Array$.MODULE$.copy(elems(), 0, elems1, 0, elems().length);
        return new BitSet(elems1);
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

    public volatile Subtractable $minus$minus(GenTraversableOnce xs)
    {
        return $minus$minus(xs);
    }

    public volatile Subtractable $minus(Object elem1, Object elem2, Seq elems)
    {
        return $minus(elem1, elem2, elems);
    }

    public volatile Object $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Subtractable $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Set $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Set $plus$plus(GenTraversableOnce elems)
    {
        return $plus$plus(elems);
    }

    public volatile Set $plus(Object elem1, Object elem2, Seq elems)
    {
        return $plus(elem1, elem2, elems);
    }

    public volatile Object $plus(Object elem)
    {
        return $plus(elem);
    }

    public volatile Set $plus(Object elem)
    {
        return $plus(elem);
    }

    public volatile Object result()
    {
        return result();
    }

    public volatile Set seq()
    {
        return seq();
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

    public volatile Object clone()
    {
        return clone();
    }

    public volatile scala.collection.mutable.Set clone()
    {
        return clone();
    }

    public volatile Shrinkable $minus$eq(Object elem)
    {
        return $minus$eq(BoxesRunTime.unboxToInt(elem));
    }

    public volatile scala.collection.mutable.SetLike $minus$eq(Object elem)
    {
        return $minus$eq(BoxesRunTime.unboxToInt(elem));
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq(BoxesRunTime.unboxToInt(elem));
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq(BoxesRunTime.unboxToInt(elem));
    }

    public volatile scala.collection.mutable.SetLike $plus$eq(Object elem)
    {
        return $plus$eq(BoxesRunTime.unboxToInt(elem));
    }

    public volatile boolean remove(Object elem)
    {
        return remove(BoxesRunTime.unboxToInt(elem));
    }

    public volatile boolean add(Object elem)
    {
        return add(BoxesRunTime.unboxToInt(elem));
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

    public volatile scala.collection.mutable.SortedSet empty()
    {
        return empty();
    }

    public volatile scala.collection.BitSet empty()
    {
        return empty();
    }

    public BitSet(long elems[])
    {
        this.elems = elems;
        super();
        scala.collection.generic.Sorted.class.$init$(this);
        scala.collection.SortedSetLike.class.$init$(this);
        scala.collection.SortedSet.class.$init$(this);
        SortedSet.class.$init$(this);
        scala.collection.BitSetLike.class.$init$(this);
        scala.collection.class..init.(this);
    }

    public BitSet(int initSize)
    {
        int i = initSize + 63 >> 6;
        Predef$ predef$ = Predef$.MODULE$;
        this(new long[RichInt$.MODULE$.max$extension(i, 1)]);
    }

    public BitSet()
    {
        this(0);
    }

    public static final long serialVersionUID = 0x75ba10eb2d441bb3L;
    private long elems[];
}
