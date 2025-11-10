// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashSet.scala

package scala.collection.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.mutable.ParHashSet;
import scala.runtime.*;

// Referenced classes of package scala.collection.mutable:
//            AbstractSet, FlatHashTable, HashSet$, SetLike, 
//            Set, Builder

public class HashSet extends AbstractSet
    implements FlatHashTable, CustomParallelizable, Serializable
{

    public static CanBuildFrom canBuildFrom()
    {
        return HashSet$.MODULE$.canBuildFrom();
    }

    public static CanBuildFrom setCanBuildFrom()
    {
        return HashSet$.MODULE$.setCanBuildFrom();
    }

    public Combiner parCombiner()
    {
        return scala.collection.CustomParallelizable.class.parCombiner(this);
    }

    public int _loadFactor()
    {
        return _loadFactor;
    }

    public void _loadFactor_$eq(int x$1)
    {
        _loadFactor = x$1;
    }

    public Object[] table()
    {
        return table;
    }

    public void table_$eq(Object x$1[])
    {
        table = x$1;
    }

    public int tableSize()
    {
        return tableSize;
    }

    public void tableSize_$eq(int x$1)
    {
        tableSize = x$1;
    }

    public int threshold()
    {
        return threshold;
    }

    public void threshold_$eq(int x$1)
    {
        threshold = x$1;
    }

    public int[] sizemap()
    {
        return sizemap;
    }

    public void sizemap_$eq(int x$1[])
    {
        sizemap = x$1;
    }

    public int seedvalue()
    {
        return seedvalue;
    }

    public void seedvalue_$eq(int x$1)
    {
        seedvalue = x$1;
    }

    public int capacity(int expectedSize)
    {
        return FlatHashTable.class.capacity(this, expectedSize);
    }

    public int initialSize()
    {
        return FlatHashTable.class.initialSize(this);
    }

    public int randomSeed()
    {
        return FlatHashTable.class.randomSeed(this);
    }

    public int tableSizeSeed()
    {
        return FlatHashTable.class.tableSizeSeed(this);
    }

    public void init(ObjectInputStream in, Function1 f)
    {
        FlatHashTable.class.init(this, in, f);
    }

    public void serializeTo(ObjectOutputStream out)
    {
        FlatHashTable.class.serializeTo(this, out);
    }

    public Option findEntry(Object elem)
    {
        return FlatHashTable.class.findEntry(this, elem);
    }

    public boolean containsEntry(Object elem)
    {
        return FlatHashTable.class.containsEntry(this, elem);
    }

    public boolean addEntry(Object elem)
    {
        return FlatHashTable.class.addEntry(this, elem);
    }

    public Option removeEntry(Object elem)
    {
        return FlatHashTable.class.removeEntry(this, elem);
    }

    public void nnSizeMapAdd(int h)
    {
        FlatHashTable.class.nnSizeMapAdd(this, h);
    }

    public void nnSizeMapRemove(int h)
    {
        FlatHashTable.class.nnSizeMapRemove(this, h);
    }

    public void nnSizeMapReset(int tableLength)
    {
        FlatHashTable.class.nnSizeMapReset(this, tableLength);
    }

    public final int totalSizeMapBuckets()
    {
        return FlatHashTable.class.totalSizeMapBuckets(this);
    }

    public int calcSizeMapSize(int tableLength)
    {
        return FlatHashTable.class.calcSizeMapSize(this, tableLength);
    }

    public void sizeMapInit(int tableLength)
    {
        FlatHashTable.class.sizeMapInit(this, tableLength);
    }

    public void sizeMapInitAndRebuild()
    {
        FlatHashTable.class.sizeMapInitAndRebuild(this);
    }

    public void printSizeMap()
    {
        FlatHashTable.class.printSizeMap(this);
    }

    public void printContents()
    {
        FlatHashTable.class.printContents(this);
    }

    public void sizeMapDisable()
    {
        FlatHashTable.class.sizeMapDisable(this);
    }

    public boolean isSizeMapDefined()
    {
        return FlatHashTable.class.isSizeMapDefined(this);
    }

    public boolean alwaysInitSizeMap()
    {
        return FlatHashTable.class.alwaysInitSizeMap(this);
    }

    public final int index(int hcode)
    {
        return FlatHashTable.class.index(this, hcode);
    }

    public void clearTable()
    {
        FlatHashTable.class.clearTable(this);
    }

    public FlatHashTable.Contents hashTableContents()
    {
        return FlatHashTable.class.hashTableContents(this);
    }

    public void initWithContents(FlatHashTable.Contents c)
    {
        FlatHashTable.class.initWithContents(this, c);
    }

    public final int sizeMapBucketBitSize()
    {
        return FlatHashTable.HashUtils.class.sizeMapBucketBitSize(this);
    }

    public final int sizeMapBucketSize()
    {
        return FlatHashTable.HashUtils.class.sizeMapBucketSize(this);
    }

    public int elemHashCode(Object elem)
    {
        return FlatHashTable.HashUtils.class.elemHashCode(this, elem);
    }

    public final int improve(int hcode, int seed)
    {
        return FlatHashTable.HashUtils.class.improve(this, hcode, seed);
    }

    public GenericCompanion companion()
    {
        return HashSet$.MODULE$;
    }

    public int size()
    {
        return tableSize();
    }

    public boolean contains(Object elem)
    {
        return containsEntry(elem);
    }

    public HashSet $plus$eq(Object elem)
    {
        addEntry(elem);
        return this;
    }

    public HashSet $minus$eq(Object elem)
    {
        removeEntry(elem);
        return this;
    }

    public ParHashSet par()
    {
        return new ParHashSet(hashTableContents());
    }

    public boolean add(Object elem)
    {
        return addEntry(elem);
    }

    public boolean remove(Object elem)
    {
        return removeEntry(elem).isDefined();
    }

    public void clear()
    {
        clearTable();
    }

    public Iterator iterator()
    {
        return FlatHashTable.class.iterator(this);
    }

    public void foreach(Function1 f)
    {
        int i = 0;
        for(int len = table().length; i < len; i++)
        {
            Object elem = table()[i];
            Object _tmp = elem == null ? BoxedUnit.UNIT : f.apply(elem);
        }

    }

    public HashSet clone()
    {
        return (HashSet)(new HashSet()).$plus$plus$eq(this);
    }

    private void writeObject(ObjectOutputStream s)
    {
        serializeTo(s);
    }

    private void readObject(ObjectInputStream in)
    {
        init(in, new Serializable() {

            public final void apply(Object obj)
            {
            }

            public final volatile Object apply(Object v1)
            {
                apply(v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public void useSizeMap(boolean t)
    {
        if(t)
        {
            if(!isSizeMapDefined())
                sizeMapInitAndRebuild();
        } else
        {
            sizeMapDisable();
        }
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

    public volatile Set empty()
    {
        return (Set)empty();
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

    public volatile TraversableOnce seq()
    {
        return seq();
    }

    public volatile Set seq()
    {
        return seq();
    }

    public volatile Object clone()
    {
        return clone();
    }

    public volatile scala.collection.mutable.Set clone()
    {
        return clone();
    }

    public volatile Parallel par()
    {
        return par();
    }

    public volatile Shrinkable $minus$eq(Object elem)
    {
        return $minus$eq(elem);
    }

    public volatile scala.collection.mutable.SetLike $minus$eq(Object elem)
    {
        return $minus$eq(elem);
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile scala.collection.mutable.SetLike $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public HashSet(FlatHashTable.Contents contents)
    {
        FlatHashTable.HashUtils.class.$init$(this);
        FlatHashTable.class.$init$(this);
        scala.collection.CustomParallelizable.class.$init$(this);
        initWithContents(contents);
    }

    public HashSet()
    {
        this(null);
    }

    public static final long serialVersionUID = 1L;
    private transient int _loadFactor;
    private transient Object table[];
    private transient int tableSize;
    private transient int threshold;
    private transient int sizemap[];
    private transient int seedvalue;
}
