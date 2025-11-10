// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashMap.scala

package scala.collection.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.mutable.ParHashMap;
import scala.runtime.*;

// Referenced classes of package scala.collection.mutable:
//            AbstractMap, HashTable, HashMap$, DefaultEntry, 
//            MapLike, Map, HashEntry, Builder

public class HashMap extends AbstractMap
    implements HashTable, CustomParallelizable, Serializable
{

    public static CanBuildFrom canBuildFrom()
    {
        return HashMap$.MODULE$.canBuildFrom();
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

    public HashEntry[] table()
    {
        return table;
    }

    public void table_$eq(HashEntry x$1[])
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

    public int tableSizeSeed()
    {
        return HashTable.class.tableSizeSeed(this);
    }

    public int initialSize()
    {
        return HashTable.class.initialSize(this);
    }

    public void init(ObjectInputStream in, Function0 readEntry)
    {
        HashTable.class.init(this, in, readEntry);
    }

    public void serializeTo(ObjectOutputStream out, Function1 writeEntry)
    {
        HashTable.class.serializeTo(this, out, writeEntry);
    }

    public HashEntry findEntry(Object key)
    {
        return HashTable.class.findEntry(this, key);
    }

    public void addEntry(HashEntry e)
    {
        HashTable.class.addEntry(this, e);
    }

    public HashEntry findOrAddEntry(Object key, Object value)
    {
        return HashTable.class.findOrAddEntry(this, key, value);
    }

    public HashEntry removeEntry(Object key)
    {
        return HashTable.class.removeEntry(this, key);
    }

    public Iterator entriesIterator()
    {
        return HashTable.class.entriesIterator(this);
    }

    public void foreachEntry(Function1 f)
    {
        HashTable.class.foreachEntry(this, f);
    }

    public void clearTable()
    {
        HashTable.class.clearTable(this);
    }

    public void nnSizeMapAdd(int h)
    {
        HashTable.class.nnSizeMapAdd(this, h);
    }

    public void nnSizeMapRemove(int h)
    {
        HashTable.class.nnSizeMapRemove(this, h);
    }

    public void nnSizeMapReset(int tableLength)
    {
        HashTable.class.nnSizeMapReset(this, tableLength);
    }

    public final int totalSizeMapBuckets()
    {
        return HashTable.class.totalSizeMapBuckets(this);
    }

    public int calcSizeMapSize(int tableLength)
    {
        return HashTable.class.calcSizeMapSize(this, tableLength);
    }

    public void sizeMapInit(int tableLength)
    {
        HashTable.class.sizeMapInit(this, tableLength);
    }

    public void sizeMapInitAndRebuild()
    {
        HashTable.class.sizeMapInitAndRebuild(this);
    }

    public void printSizeMap()
    {
        HashTable.class.printSizeMap(this);
    }

    public void sizeMapDisable()
    {
        HashTable.class.sizeMapDisable(this);
    }

    public boolean isSizeMapDefined()
    {
        return HashTable.class.isSizeMapDefined(this);
    }

    public boolean alwaysInitSizeMap()
    {
        return HashTable.class.alwaysInitSizeMap(this);
    }

    public boolean elemEquals(Object key1, Object key2)
    {
        return HashTable.class.elemEquals(this, key1, key2);
    }

    public final int index(int hcode)
    {
        return HashTable.class.index(this, hcode);
    }

    public void initWithContents(HashTable.Contents c)
    {
        HashTable.class.initWithContents(this, c);
    }

    public HashTable.Contents hashTableContents()
    {
        return HashTable.class.hashTableContents(this);
    }

    public final int sizeMapBucketBitSize()
    {
        return HashTable.HashUtils.class.sizeMapBucketBitSize(this);
    }

    public final int sizeMapBucketSize()
    {
        return HashTable.HashUtils.class.sizeMapBucketSize(this);
    }

    public int elemHashCode(Object key)
    {
        return HashTable.HashUtils.class.elemHashCode(this, key);
    }

    public final int improve(int hcode, int seed)
    {
        return HashTable.HashUtils.class.improve(this, hcode, seed);
    }

    public HashMap empty()
    {
        return HashMap$.MODULE$.empty();
    }

    public void clear()
    {
        clearTable();
    }

    public int size()
    {
        return tableSize();
    }

    public ParHashMap par()
    {
        return new ParHashMap(hashTableContents());
    }

    public boolean contains(Object key)
    {
        return findEntry(key) != null;
    }

    public Object apply(Object key)
    {
        DefaultEntry result = (DefaultEntry)findEntry(key);
        return result != null ? result.value() : _mthdefault(key);
    }

    public Option get(Object key)
    {
        DefaultEntry e = (DefaultEntry)findEntry(key);
        return ((Option) (e != null ? new Some(e.value()) : None$.MODULE$));
    }

    public Option put(Object key, Object value)
    {
        DefaultEntry e = (DefaultEntry)findOrAddEntry(key, value);
        if(e != null) goto _L2; else goto _L1
_L1:
        None$.MODULE$;
          goto _L3
_L2:
        Object v;
        v = e.value();
        e.value_$eq(value);
        new Some(v);
_L3:
        return;
    }

    public void update(Object key, Object value)
    {
        put(key, value);
    }

    public Option remove(Object key)
    {
        DefaultEntry e = (DefaultEntry)removeEntry(key);
        return ((Option) (e == null ? None$.MODULE$ : new Some(e.value())));
    }

    public HashMap $plus$eq(Tuple2 kv)
    {
        DefaultEntry e = (DefaultEntry)findOrAddEntry(kv._1(), kv._2());
        if(e != null)
            e.value_$eq(kv._2());
        return this;
    }

    public HashMap $minus$eq(Object key)
    {
        removeEntry(key);
        return this;
    }

    public Iterator iterator()
    {
        return entriesIterator().map(new Serializable() {

            public final Tuple2 apply(DefaultEntry e)
            {
                return new Tuple2(e.key(), e.value());
            }

            public final volatile Object apply(Object v1)
            {
                return apply((DefaultEntry)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public void foreach(Function1 f)
    {
        foreachEntry(new Serializable(f) {

            public final Object apply(DefaultEntry e)
            {
                return f$1.apply(new Tuple2(e.key(), e.value()));
            }

            public final volatile Object apply(Object v1)
            {
                return apply((DefaultEntry)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Function1 f$1;

            public 
            {
                this.f$1 = f$1;
                super();
            }
        }
);
    }

    public Set keySet()
    {
        return new scala.collection.MapLike.DefaultKeySet() {

            public void foreach(Function1 f)
            {
                $outer.foreachEntry(new Serializable(f) {

                    public final Object apply(DefaultEntry e)
                    {
                        return f$2.apply(e.key());
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((DefaultEntry)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final Function1 f$2;

                    public 
                    {
                        this.f$2 = f$2;
                        super();
                    }
                }
);
            }

            private final HashMap $outer;

            public 
            {
                if(HashMap.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = HashMap.this;
                    super(HashMap.this);
                    return;
                }
            }
        }
;
    }

    public Iterable values()
    {
        return new scala.collection.MapLike.DefaultValuesIterable() {

            public void foreach(Function1 f)
            {
                $outer.foreachEntry(new Serializable(f) {

                    public final Object apply(DefaultEntry e)
                    {
                        return f$3.apply(e.value());
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((DefaultEntry)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final Function1 f$3;

                    public 
                    {
                        this.f$3 = f$3;
                        super();
                    }
                }
);
            }

            private final HashMap $outer;

            public 
            {
                if(HashMap.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = HashMap.this;
                    super(HashMap.this);
                    return;
                }
            }
        }
;
    }

    public Iterator keysIterator()
    {
        return new AbstractIterator() {

            private Iterator iter()
            {
                return iter;
            }

            public boolean hasNext()
            {
                return iter().hasNext();
            }

            public Object next()
            {
                return ((DefaultEntry)iter().next()).key();
            }

            private final Iterator iter;

            public 
            {
                iter = entriesIterator();
            }
        }
;
    }

    public Iterator valuesIterator()
    {
        return new AbstractIterator() {

            private Iterator iter()
            {
                return iter;
            }

            public boolean hasNext()
            {
                return iter().hasNext();
            }

            public Object next()
            {
                return ((DefaultEntry)iter().next()).value();
            }

            private final Iterator iter;

            public 
            {
                iter = entriesIterator();
            }
        }
;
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

    public DefaultEntry createNewEntry(Object key, Object value)
    {
        return new DefaultEntry(key, value);
    }

    private void writeObject(ObjectOutputStream out)
    {
        serializeTo(out, new Serializable(out) {

            public final void apply(DefaultEntry entry)
            {
                out$1.writeObject(entry.key());
                out$1.writeObject(entry.value());
            }

            public final volatile Object apply(Object v1)
            {
                apply((DefaultEntry)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final ObjectOutputStream out$1;

            public 
            {
                this.out$1 = out$1;
                super();
            }
        }
);
    }

    private void readObject(ObjectInputStream in)
    {
        init(in, new Serializable(in) {

            public final DefaultEntry apply()
            {
                return $outer.createNewEntry(in$1.readObject(), in$1.readObject());
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final HashMap $outer;
            private final ObjectInputStream in$1;

            public 
            {
                if(HashMap.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = HashMap.this;
                    this.in$1 = in$1;
                    super();
                    return;
                }
            }
        }
);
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

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile Object filterNot(Function1 p)
    {
        return filterNot(p);
    }

    public volatile GenMap mapValues(Function1 f)
    {
        return mapValues(f);
    }

    public volatile GenMap filterKeys(Function1 p)
    {
        return filterKeys(p);
    }

    public volatile GenIterable keys()
    {
        return keys();
    }

    public volatile Subtractable $minus$minus(GenTraversableOnce xs)
    {
        return $minus$minus(xs);
    }

    public volatile Subtractable $minus(Object elem1, Object elem2, Seq elems)
    {
        return $minus(elem1, elem2, elems);
    }

    public volatile Object result()
    {
        return result();
    }

    public volatile Object clone()
    {
        return clone();
    }

    public volatile Object $minus(Object key)
    {
        return $minus(key);
    }

    public volatile Subtractable $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Map $minus(Object key)
    {
        return $minus(key);
    }

    public volatile Map $plus$plus(GenTraversableOnce xs)
    {
        return $plus$plus(xs);
    }

    public volatile Map $plus(Tuple2 kv1, Tuple2 kv2, Seq kvs)
    {
        return $plus(kv1, kv2, kvs);
    }

    public volatile GenMap $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile Map $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile GenMap updated(Object key, Object value)
    {
        return updated(key, value);
    }

    public volatile Map updated(Object key, Object value)
    {
        return updated(key, value);
    }

    public volatile TraversableOnce seq()
    {
        return seq();
    }

    public volatile Map seq()
    {
        return seq();
    }

    public volatile HashEntry createNewEntry(Object key, Object value)
    {
        return createNewEntry(key, value);
    }

    public volatile GenIterable values()
    {
        return values();
    }

    public volatile GenSet keySet()
    {
        return keySet();
    }

    public volatile Shrinkable $minus$eq(Object elem)
    {
        return $minus$eq(elem);
    }

    public volatile scala.collection.mutable.MapLike $minus$eq(Object key)
    {
        return $minus$eq(key);
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq((Tuple2)elem);
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq((Tuple2)elem);
    }

    public volatile scala.collection.mutable.MapLike $plus$eq(Tuple2 kv)
    {
        return $plus$eq(kv);
    }

    public volatile Parallel par()
    {
        return par();
    }

    public volatile Map empty()
    {
        return empty();
    }

    public volatile scala.collection.mutable.Map empty()
    {
        return empty();
    }

    public HashMap(HashTable.Contents contents)
    {
        HashTable.HashUtils.class.$init$(this);
        HashTable.class.$init$(this);
        scala.collection.CustomParallelizable.class.$init$(this);
        initWithContents(contents);
    }

    public HashMap()
    {
        this(null);
    }

    public static final long serialVersionUID = 1L;
    private transient int _loadFactor;
    private transient HashEntry table[];
    private transient int tableSize;
    private transient int threshold;
    private transient int sizemap[];
    private transient int seedvalue;
}
