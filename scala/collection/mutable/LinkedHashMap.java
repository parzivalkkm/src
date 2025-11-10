// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinkedHashMap.scala

package scala.collection.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.runtime.*;

// Referenced classes of package scala.collection.mutable:
//            AbstractMap, HashTable, LinkedHashMap$, LinkedEntry, 
//            MapLike, Map, HashEntry, Builder, 
//            LinkedHashSet$, LinkedHashSet

public class LinkedHashMap extends AbstractMap
    implements HashTable, Serializable
{
    public class FilteredKeys extends scala.collection.MapLike.FilteredKeys
    {

        public LinkedHashMap empty()
        {
            return LinkedHashMap$.MODULE$.empty();
        }

        public LinkedHashMap scala$collection$mutable$LinkedHashMap$FilteredKeys$$$outer()
        {
            return (LinkedHashMap)$outer;
        }

        public volatile Map empty()
        {
            return empty();
        }

        public FilteredKeys(Function1 p)
        {
            super(LinkedHashMap.this, p);
        }
    }

    public class MappedValues extends scala.collection.MapLike.MappedValues
    {

        public LinkedHashMap empty()
        {
            return LinkedHashMap$.MODULE$.empty();
        }

        public LinkedHashMap scala$collection$mutable$LinkedHashMap$MappedValues$$$outer()
        {
            return (LinkedHashMap)$outer;
        }

        public volatile Map empty()
        {
            return empty();
        }

        public MappedValues(Function1 f)
        {
            super(LinkedHashMap.this, f);
        }
    }

    public class DefaultKeySet extends scala.collection.MapLike.DefaultKeySet
    {

        public LinkedHashSet empty()
        {
            return LinkedHashSet$.MODULE$.empty();
        }

        public LinkedHashMap scala$collection$mutable$LinkedHashMap$DefaultKeySet$$$outer()
        {
            return (LinkedHashMap)$outer;
        }

        public volatile Set empty()
        {
            return empty();
        }

        public volatile GenSet empty()
        {
            return empty();
        }

        public DefaultKeySet()
        {
        }
    }


    public static CanBuildFrom canBuildFrom()
    {
        return LinkedHashMap$.MODULE$.canBuildFrom();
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

    public LinkedHashMap empty()
    {
        return LinkedHashMap$.MODULE$.empty();
    }

    public int size()
    {
        return tableSize();
    }

    public LinkedEntry firstEntry()
    {
        return firstEntry;
    }

    public void firstEntry_$eq(LinkedEntry x$1)
    {
        firstEntry = x$1;
    }

    public LinkedEntry lastEntry()
    {
        return lastEntry;
    }

    public void lastEntry_$eq(LinkedEntry x$1)
    {
        lastEntry = x$1;
    }

    public Option get(Object key)
    {
        LinkedEntry e = (LinkedEntry)findEntry(key);
        return ((Option) (e != null ? new Some(e.value()) : None$.MODULE$));
    }

    public Option put(Object key, Object value)
    {
        LinkedEntry e = (LinkedEntry)findOrAddEntry(key, value);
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

    public Option remove(Object key)
    {
        LinkedEntry e = (LinkedEntry)removeEntry(key);
        if(e != null) goto _L2; else goto _L1
_L1:
        None$.MODULE$;
          goto _L3
_L2:
        if(e.earlier() == null)
            firstEntry_$eq(e.later());
        else
            e.earlier().later_$eq(e.later());
        if(e.later() == null)
            lastEntry_$eq(e.earlier());
        else
            e.later().earlier_$eq(e.earlier());
        new Some(e.value());
_L3:
        return;
    }

    public LinkedHashMap $plus$eq(Tuple2 kv)
    {
        put(kv._1(), kv._2());
        return this;
    }

    public LinkedHashMap $minus$eq(Object key)
    {
        remove(key);
        return this;
    }

    public Iterator iterator()
    {
        return new AbstractIterator() {

            private LinkedEntry cur()
            {
                return cur;
            }

            private void cur_$eq(LinkedEntry x$1)
            {
                cur = x$1;
            }

            public boolean hasNext()
            {
                return cur() != null;
            }

            public Tuple2 next()
            {
                if(!hasNext()) goto _L2; else goto _L1
_L1:
                Tuple2 res;
                res = new Tuple2(cur().key(), cur().value());
                cur_$eq(cur().later());
                res;
                  goto _L3
_L2:
                (Tuple2)Iterator$.MODULE$.empty().next();
_L3:
                return;
            }

            public volatile Object next()
            {
                return next();
            }

            private LinkedEntry cur;

            public 
            {
                cur = firstEntry();
            }
        }
;
    }

    public Map filterKeys(Function1 p)
    {
        return new FilteredKeys(p);
    }

    public Map mapValues(Function1 f)
    {
        return new MappedValues(f);
    }

    public Set keySet()
    {
        return new DefaultKeySet();
    }

    public Iterator keysIterator()
    {
        return new AbstractIterator() {

            private LinkedEntry cur()
            {
                return cur;
            }

            private void cur_$eq(LinkedEntry x$1)
            {
                cur = x$1;
            }

            public boolean hasNext()
            {
                return cur() != null;
            }

            public Object next()
            {
                if(!hasNext()) goto _L2; else goto _L1
_L1:
                Object res;
                res = cur().key();
                cur_$eq(cur().later());
                res;
                  goto _L3
_L2:
                Iterator$.MODULE$.empty().next();
_L3:
                return;
            }

            private LinkedEntry cur;

            public 
            {
                cur = firstEntry();
            }
        }
;
    }

    public Iterator valuesIterator()
    {
        return new AbstractIterator() {

            private LinkedEntry cur()
            {
                return cur;
            }

            private void cur_$eq(LinkedEntry x$1)
            {
                cur = x$1;
            }

            public boolean hasNext()
            {
                return cur() != null;
            }

            public Object next()
            {
                if(!hasNext()) goto _L2; else goto _L1
_L1:
                Object res;
                res = cur().value();
                cur_$eq(cur().later());
                res;
                  goto _L3
_L2:
                Iterator$.MODULE$.empty().next();
_L3:
                return;
            }

            private LinkedEntry cur;

            public 
            {
                cur = firstEntry();
            }
        }
;
    }

    public void foreach(Function1 f)
    {
        for(LinkedEntry cur = firstEntry(); cur != null; cur = cur.later())
            f.apply(new Tuple2(cur.key(), cur.value()));

    }

    public void foreachEntry(Function1 f)
    {
        for(LinkedEntry cur = firstEntry(); cur != null; cur = cur.later())
            f.apply(cur);

    }

    public LinkedEntry createNewEntry(Object key, Object value)
    {
        LinkedEntry e = new LinkedEntry(key, value);
        if(firstEntry() == null)
        {
            firstEntry_$eq(e);
        } else
        {
            lastEntry().later_$eq(e);
            e.earlier_$eq(lastEntry());
        }
        lastEntry_$eq(e);
        return e;
    }

    public void clear()
    {
        clearTable();
        firstEntry_$eq(null);
    }

    private void writeObject(ObjectOutputStream out)
    {
        serializeTo(out, new Serializable(out) {

            public final void apply(LinkedEntry entry)
            {
                out$1.writeObject(entry.key());
                out$1.writeObject(entry.value());
            }

            public final volatile Object apply(Object v1)
            {
                apply((LinkedEntry)v1);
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
        firstEntry_$eq(null);
        lastEntry_$eq(null);
        init(in, new Serializable(in) {

            public final LinkedEntry apply()
            {
                return $outer.createNewEntry(in$1.readObject(), in$1.readObject());
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final LinkedHashMap $outer;
            private final ObjectInputStream in$1;

            public 
            {
                if(LinkedHashMap.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = LinkedHashMap.this;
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

    public volatile GenIterable values()
    {
        return values();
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

    public volatile Map seq()
    {
        return seq();
    }

    public volatile HashEntry createNewEntry(Object key, Object value)
    {
        return createNewEntry(key, value);
    }

    public volatile GenSet keySet()
    {
        return keySet();
    }

    public volatile GenMap mapValues(Function1 f)
    {
        return mapValues(f);
    }

    public volatile GenMap filterKeys(Function1 p)
    {
        return filterKeys(p);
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

    public volatile Map empty()
    {
        return empty();
    }

    public volatile scala.collection.mutable.Map empty()
    {
        return empty();
    }

    public LinkedHashMap()
    {
        HashTable.HashUtils.class.$init$(this);
        HashTable.class.$init$(this);
        firstEntry = null;
        lastEntry = null;
    }

    public static final long serialVersionUID = 1L;
    private transient LinkedEntry firstEntry;
    private transient LinkedEntry lastEntry;
    private transient int _loadFactor;
    private transient HashEntry table[];
    private transient int tableSize;
    private transient int threshold;
    private transient int sizemap[];
    private transient int seedvalue;
}
