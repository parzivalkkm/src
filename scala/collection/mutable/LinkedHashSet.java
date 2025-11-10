// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinkedHashSet.scala

package scala.collection.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.runtime.*;

// Referenced classes of package scala.collection.mutable:
//            AbstractSet, HashTable, LinkedHashSet$, SetLike, 
//            Set, HashEntry, Builder

public class LinkedHashSet extends AbstractSet
    implements HashTable, Serializable
{
    public static class Entry
        implements HashEntry, Serializable
    {

        public Object next()
        {
            return next;
        }

        public void next_$eq(Object x$1)
        {
            next = x$1;
        }

        public Object key()
        {
            return key;
        }

        public Entry earlier()
        {
            return earlier;
        }

        public void earlier_$eq(Entry x$1)
        {
            earlier = x$1;
        }

        public Entry later()
        {
            return later;
        }

        public void later_$eq(Entry x$1)
        {
            later = x$1;
        }

        private final Object key;
        private Entry earlier;
        private Entry later;
        private Object next;

        public Entry(Object key)
        {
            this.key = key;
            super();
            HashEntry.class.$init$(this);
            earlier = null;
            later = null;
        }
    }


    public static CanBuildFrom canBuildFrom()
    {
        return LinkedHashSet$.MODULE$.canBuildFrom();
    }

    public static CanBuildFrom setCanBuildFrom()
    {
        return LinkedHashSet$.MODULE$.setCanBuildFrom();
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

    public GenericCompanion companion()
    {
        return LinkedHashSet$.MODULE$;
    }

    public Entry firstEntry()
    {
        return firstEntry;
    }

    public void firstEntry_$eq(Entry x$1)
    {
        firstEntry = x$1;
    }

    public Entry lastEntry()
    {
        return lastEntry;
    }

    public void lastEntry_$eq(Entry x$1)
    {
        lastEntry = x$1;
    }

    public int size()
    {
        return tableSize();
    }

    public boolean contains(Object elem)
    {
        return findEntry(elem) != null;
    }

    public LinkedHashSet $plus$eq(Object elem)
    {
        add(elem);
        return this;
    }

    public LinkedHashSet $minus$eq(Object elem)
    {
        remove(elem);
        return this;
    }

    public boolean add(Object elem)
    {
        return findOrAddEntry(elem, null) == null;
    }

    public boolean remove(Object elem)
    {
        Entry e = (Entry)removeEntry(elem);
        if(e != null) goto _L2; else goto _L1
_L1:
        false;
          goto _L3
_L2:
        if(e.earlier() == null)
            firstEntry_$eq(e.later());
        else
            e.earlier().eq(e.later());
        if(e.later() == null)
            lastEntry_$eq(e.earlier());
        else
            e.later().eq(e.earlier());
        true;
_L3:
        return;
    }

    public Iterator iterator()
    {
        return new AbstractIterator() {

            private Entry cur()
            {
                return cur;
            }

            private void cur_$eq(Entry x$1)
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

            private Entry cur;

            public 
            {
                cur = firstEntry();
            }
        }
;
    }

    public void foreach(Function1 f)
    {
        for(Entry cur = firstEntry(); cur != null; cur = cur.later())
            f.apply(cur.key());

    }

    public void foreachEntry(Function1 f)
    {
        for(Entry cur = firstEntry(); cur != null; cur = cur.later())
            f.apply(cur);

    }

    public Entry createNewEntry(Object key, Object dummy)
    {
        Entry e = new Entry(key);
        if(firstEntry() == null)
        {
            firstEntry_$eq(e);
        } else
        {
            lastEntry().eq(e);
            e.eq(lastEntry());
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

            public final void apply(Entry e)
            {
                out$1.writeObject(e.key());
            }

            public final volatile Object apply(Object v1)
            {
                apply((Entry)v1);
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

            public final Entry apply()
            {
                return $outer.createNewEntry(in$1.readObject(), null);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final LinkedHashSet $outer;
            private final ObjectInputStream in$1;

            public 
            {
                if(LinkedHashSet.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = LinkedHashSet.this;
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

    public volatile Object clone()
    {
        return clone();
    }

    public volatile Set seq()
    {
        return seq();
    }

    public volatile HashEntry createNewEntry(Object key, Object value)
    {
        return createNewEntry(key, value);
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

    public LinkedHashSet()
    {
        HashTable.HashUtils.class.$init$(this);
        HashTable.class.$init$(this);
        firstEntry = null;
        lastEntry = null;
    }

    public static final long serialVersionUID = 1L;
    private transient Entry firstEntry;
    private transient Entry lastEntry;
    private transient int _loadFactor;
    private transient HashEntry table[];
    private transient int tableSize;
    private transient int threshold;
    private transient int sizemap[];
    private transient int seedvalue;
}
