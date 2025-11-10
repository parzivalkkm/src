// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParHashMap.scala

package scala.collection.parallel.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.*;
import scala.collection.Iterator;
import scala.collection.mutable.*;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParHashMapCombiner

public final class ParHashMapCombiner$
{

    public int discriminantbits()
    {
        return discriminantbits;
    }

    public int numblocks()
    {
        return numblocks;
    }

    public int discriminantmask()
    {
        return discriminantmask;
    }

    public int nonmasklength()
    {
        return nonmasklength;
    }

    public ParHashMapCombiner apply()
    {
        return new ParHashMapCombiner() {

        }
;
    }

    private ParHashMapCombiner$()
    {
    }

    public static final ParHashMapCombiner$ MODULE$ = this;
    private final int discriminantbits = 5;
    private final int numblocks = 1 << discriminantbits();
    private final int discriminantmask = (1 << discriminantbits()) - 1;
    private final int nonmasklength = 32 - discriminantbits();

    static 
    {
        new ParHashMapCombiner$();
    }

    // Unreferenced inner class scala/collection/parallel/mutable/ParHashMapCombiner$table$2$
    public class ParHashMapCombiner.table._cls2.
        implements HashTable
    {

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
            return scala.collection.mutable.HashTable.class.tableSizeSeed(this);
        }

        public int initialSize()
        {
            return scala.collection.mutable.HashTable.class.initialSize(this);
        }

        public void init(ObjectInputStream in, Function0 readEntry)
        {
            scala.collection.mutable.HashTable.class.init(this, in, readEntry);
        }

        public void serializeTo(ObjectOutputStream out, Function1 writeEntry)
        {
            scala.collection.mutable.HashTable.class.serializeTo(this, out, writeEntry);
        }

        public HashEntry findEntry(Object key)
        {
            return scala.collection.mutable.HashTable.class.findEntry(this, key);
        }

        public void addEntry(HashEntry e)
        {
            scala.collection.mutable.HashTable.class.addEntry(this, e);
        }

        public HashEntry findOrAddEntry(Object key, Object value)
        {
            return scala.collection.mutable.HashTable.class.findOrAddEntry(this, key, value);
        }

        public HashEntry removeEntry(Object key)
        {
            return scala.collection.mutable.HashTable.class.removeEntry(this, key);
        }

        public Iterator entriesIterator()
        {
            return scala.collection.mutable.HashTable.class.entriesIterator(this);
        }

        public void foreachEntry(Function1 f)
        {
            scala.collection.mutable.HashTable.class.foreachEntry(this, f);
        }

        public void clearTable()
        {
            scala.collection.mutable.HashTable.class.clearTable(this);
        }

        public void nnSizeMapAdd(int h)
        {
            scala.collection.mutable.HashTable.class.nnSizeMapAdd(this, h);
        }

        public void nnSizeMapRemove(int h)
        {
            scala.collection.mutable.HashTable.class.nnSizeMapRemove(this, h);
        }

        public void nnSizeMapReset(int tableLength)
        {
            scala.collection.mutable.HashTable.class.nnSizeMapReset(this, tableLength);
        }

        public final int totalSizeMapBuckets()
        {
            return scala.collection.mutable.HashTable.class.totalSizeMapBuckets(this);
        }

        public int calcSizeMapSize(int tableLength)
        {
            return scala.collection.mutable.HashTable.class.calcSizeMapSize(this, tableLength);
        }

        public void sizeMapInit(int tableLength)
        {
            scala.collection.mutable.HashTable.class.sizeMapInit(this, tableLength);
        }

        public void sizeMapInitAndRebuild()
        {
            scala.collection.mutable.HashTable.class.sizeMapInitAndRebuild(this);
        }

        public void printSizeMap()
        {
            scala.collection.mutable.HashTable.class.printSizeMap(this);
        }

        public void sizeMapDisable()
        {
            scala.collection.mutable.HashTable.class.sizeMapDisable(this);
        }

        public boolean isSizeMapDefined()
        {
            return scala.collection.mutable.HashTable.class.isSizeMapDefined(this);
        }

        public boolean alwaysInitSizeMap()
        {
            return scala.collection.mutable.HashTable.class.alwaysInitSizeMap(this);
        }

        public boolean elemEquals(Object key1, Object key2)
        {
            return scala.collection.mutable.HashTable.class.elemEquals(this, key1, key2);
        }

        public final int index(int hcode)
        {
            return scala.collection.mutable.HashTable.class.index(this, hcode);
        }

        public void initWithContents(scala.collection.mutable.HashTable.Contents c)
        {
            scala.collection.mutable.HashTable.class.initWithContents(this, c);
        }

        public scala.collection.mutable.HashTable.Contents hashTableContents()
        {
            return scala.collection.mutable.HashTable.class.hashTableContents(this);
        }

        public final int sizeMapBucketBitSize()
        {
            return scala.collection.mutable.HashTable.HashUtils.class.sizeMapBucketBitSize(this);
        }

        public final int sizeMapBucketSize()
        {
            return scala.collection.mutable.HashTable.HashUtils.class.sizeMapBucketSize(this);
        }

        public int elemHashCode(Object key)
        {
            return scala.collection.mutable.HashTable.HashUtils.class.elemHashCode(this, key);
        }

        public final int improve(int hcode, int seed)
        {
            return scala.collection.mutable.HashTable.HashUtils.class.improve(this, hcode, seed);
        }

        public void insertEntry(DefaultEntry e)
        {
            scala.collection.mutable.HashTable.class.findOrAddEntry(this, e.key(), e);
        }

        public DefaultEntry createNewEntry(Object key, Object entry)
        {
            return (DefaultEntry)entry;
        }

        public volatile HashEntry createNewEntry(Object key, Object value)
        {
            return createNewEntry(key, value);
        }

        private transient int _loadFactor;
        private transient HashEntry table[];
        private transient int tableSize;
        private transient int threshold;
        private transient int sizemap[];
        private transient int seedvalue;

            public ParHashMapCombiner.table._cls2.(ParHashMapCombiner $outer)
            {
                scala.collection.mutable.HashTable.HashUtils.class.$init$(this);
                scala.collection.mutable.HashTable.class.$init$(this);
                sizeMapInit(table().length);
            }
    }


    // Unreferenced inner class scala/collection/parallel/mutable/ParHashMapCombiner$$anonfun$4

/* anonymous class */
    public class anonfun._cls4 extends AbstractFunction1
        implements Serializable
    {

        public final scala.collection.mutable.UnrolledBuffer.Unrolled apply(UnrolledBuffer b)
        {
            return b == null ? null : b.headPtr();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((UnrolledBuffer)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/parallel/mutable/ParHashMapCombiner$$anonfun$result$1

/* anonymous class */
    public class anonfun.result._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(DefaultEntry elem)
        {
            $outer.scala$collection$parallel$mutable$ParHashMapCombiner$$table$1(table$module$1).insertEntry(elem);
        }

        public final volatile Object apply(Object v1)
        {
            apply((DefaultEntry)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final ParHashMapCombiner $outer;
        private final VolatileObjectRef table$module$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.table$module$1 = table$module$1;
                    super();
                    return;
                }
            }
    }

}
