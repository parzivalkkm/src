// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParHashMap.scala

package scala.collection.parallel.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.*;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.generic.Growable;
import scala.collection.immutable.List;
import scala.collection.immutable.List$;
import scala.collection.mutable.*;
import scala.collection.parallel.*;
import scala.reflect.ClassTag$;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParHashMapCombiner$, ParHashMap

public abstract class ParHashMapCombiner extends BucketCombiner
    implements scala.collection.mutable.HashTable.HashUtils
{
    public class FillBlocks
        implements Task
    {

        public Throwable throwable()
        {
            return throwable;
        }

        public void throwable_$eq(Throwable x$1)
        {
            throwable = x$1;
        }

        public Object repr()
        {
            return scala.collection.parallel.Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            scala.collection.parallel.Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            scala.collection.parallel.Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            scala.collection.parallel.Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            scala.collection.parallel.Task.class.mergeThrowables(this, that);
        }

        public void signalAbort()
        {
            scala.collection.parallel.Task.class.signalAbort(this);
        }

        public int result()
        {
            return result;
        }

        public void result_$eq(int x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            int i = offset;
            int until = offset + howmany;
            result_$eq(0);
            for(; i < until; i++)
                result_$eq(result() + fillBlock(i, buckets[i]));

        }

        private int fillBlock(int block, scala.collection.mutable.UnrolledBuffer.Unrolled elems)
        {
            int insertcount = 0;
            scala.collection.mutable.UnrolledBuffer.Unrolled unrolled = elems;
            int i = 0;
            AddingHashTable t = table;
            for(; unrolled != null; unrolled = unrolled.next())
            {
                DefaultEntry chunkarr[] = (DefaultEntry[])unrolled.array();
                for(int chunksz = unrolled.size(); i < chunksz; i++)
                {
                    DefaultEntry elem = chunkarr[i];
                    if(t.insertEntry(elem))
                        insertcount++;
                }

                i = 0;
            }

            return insertcount;
        }

        private void assertCorrectBlock(int block, Object k)
        {
            int hc = scala$collection$parallel$mutable$ParHashMapCombiner$FillBlocks$$$outer().improve(scala$collection$parallel$mutable$ParHashMapCombiner$FillBlocks$$$outer().elemHashCode(k), scala$collection$parallel$mutable$ParHashMapCombiner$FillBlocks$$$outer().scala$collection$parallel$mutable$ParHashMapCombiner$$seedvalue());
            if(hc >>> scala$collection$parallel$mutable$ParHashMapCombiner$FillBlocks$$$outer().scala$collection$parallel$mutable$ParHashMapCombiner$$nonmasklen() != block)
            {
                Predef$.MODULE$.println((new StringBuilder()).append(hc).append(" goes to ").append(BoxesRunTime.boxToInteger(hc >>> scala$collection$parallel$mutable$ParHashMapCombiner$FillBlocks$$$outer().scala$collection$parallel$mutable$ParHashMapCombiner$$nonmasklen())).append(", while expected block is ").append(BoxesRunTime.boxToInteger(block)).toString());
                Predef$.MODULE$.assert(hc >>> scala$collection$parallel$mutable$ParHashMapCombiner$FillBlocks$$$outer().scala$collection$parallel$mutable$ParHashMapCombiner$$nonmasklen() == block);
            }
        }

        public List split()
        {
            int fp = howmany / 2;
            return List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new FillBlocks[] {
                scala$collection$parallel$mutable$ParHashMapCombiner$FillBlocks$$$outer(). new FillBlocks(buckets, table, offset, fp), scala$collection$parallel$mutable$ParHashMapCombiner$FillBlocks$$$outer(). new FillBlocks(buckets, table, offset + fp, howmany - fp)
            })));
        }

        public void merge(FillBlocks that)
        {
            result_$eq(result() + that.result());
        }

        public boolean shouldSplitFurther()
        {
            return howmany > package$.MODULE$.thresholdFromSize(ParHashMapCombiner$.MODULE$.numblocks(), scala$collection$parallel$mutable$ParHashMapCombiner$FillBlocks$$$outer().combinerTaskSupport().parallelismLevel());
        }

        public ParHashMapCombiner scala$collection$parallel$mutable$ParHashMapCombiner$FillBlocks$$$outer()
        {
            return $outer;
        }

        public volatile void merge(Object that)
        {
            merge((FillBlocks)that);
        }

        public volatile Seq split()
        {
            return split();
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq(BoxesRunTime.unboxToInt(x$1));
        }

        public volatile Object result()
        {
            return BoxesRunTime.boxToInteger(result());
        }

        private final scala.collection.mutable.UnrolledBuffer.Unrolled buckets[];
        private final AddingHashTable table;
        private final int offset;
        private final int howmany;
        private int result;
        public final ParHashMapCombiner $outer;
        private volatile Throwable throwable;

        public FillBlocks(scala.collection.mutable.UnrolledBuffer.Unrolled buckets[], AddingHashTable table, int offset, int howmany)
        {
            this.buckets = buckets;
            this.table = table;
            this.offset = offset;
            this.howmany = howmany;
            if(ParHashMapCombiner.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParHashMapCombiner.this;
                super();
                scala.collection.parallel.Task.class.$init$(this);
                result = 0x80000000;
                return;
            }
        }
    }

    public class AddingHashTable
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

        public void setSize(int sz)
        {
            tableSize_$eq(sz);
        }

        public boolean insertEntry(DefaultEntry e)
        {
            DefaultEntry olde;
            int h;
            Object obj2;
            h = index(elemHashCode(e.key()));
            olde = (DefaultEntry)table()[h];
            for(DefaultEntry ce = olde; ce != null;)
            {
                Object obj;
                Object obj1;
                obj2 = ce.key();
                obj1 = e.key();
                obj = obj2;
                if(obj2 != obj1 ? obj != null ? (obj instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj, obj1) : obj.equals(obj1) : false : true)
                {
                    h = -1;
                    ce = null;
                } else
                {
                    ce = (DefaultEntry)ce.next();
                }
            }

            if(h == -1) goto _L2; else goto _L1
_L1:
            e.next_$eq(olde);
            table()[h] = e;
            nnSizeMapAdd(h);
            true;
              goto _L3
_L2:
            false;
_L3:
            return;
        }

        private void assertCorrectBlock(int h, int block)
        {
            int blocksize = table().length / (1 << ParHashMapCombiner$.MODULE$.discriminantbits());
            if(h < block * blocksize || h >= (block + 1) * blocksize)
            {
                Predef$.MODULE$.println((new StringBuilder()).append("trying to put ").append(BoxesRunTime.boxToInteger(h)).append(" into block no.: ").append(BoxesRunTime.boxToInteger(block)).append(", range: [").append(BoxesRunTime.boxToInteger(block * blocksize)).append(", ").append(BoxesRunTime.boxToInteger((block + 1) * blocksize)).append(">").toString());
                Predef$.MODULE$.assert(h >= block * blocksize && h < (block + 1) * blocksize);
            }
        }

        public Nothing$ createNewEntry(Object key, Object x)
        {
            return Predef$.MODULE$.$qmark$qmark$qmark();
        }

        public ParHashMapCombiner scala$collection$parallel$mutable$ParHashMapCombiner$AddingHashTable$$$outer()
        {
            return $outer;
        }

        public volatile HashEntry createNewEntry(Object key, Object value)
        {
            throw createNewEntry(key, value);
        }

        public final ParHashMapCombiner $outer;
        private transient int _loadFactor;
        private transient HashEntry table[];
        private transient int tableSize;
        private transient int threshold;
        private transient int sizemap[];
        private transient int seedvalue;

        public AddingHashTable(int numelems, int lf, int _seedvalue)
        {
            if(ParHashMapCombiner.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParHashMapCombiner.this;
                super();
                scala.collection.mutable.HashTable.HashUtils.class.$init$(this);
                scala.collection.mutable.HashTable.class.$init$(this);
                _loadFactor_$eq(lf);
                table_$eq(new HashEntry[HashTable$.MODULE$.capacity(HashTable$.MODULE$.sizeForThreshold(_loadFactor(), numelems))]);
                tableSize_$eq(0);
                seedvalue_$eq(_seedvalue);
                threshold_$eq(HashTable$.MODULE$.newThreshold(_loadFactor(), table().length));
                sizeMapInit(table().length);
                return;
            }
        }
    }


    public static ParHashMapCombiner apply()
    {
        return ParHashMapCombiner$.MODULE$.apply();
    }

    private table._cls2. scala$collection$parallel$mutable$ParHashMapCombiner$$table$1$lzycompute(VolatileObjectRef x$1)
    {
        ParHashMapCombiner parhashmapcombiner = this;
        JVM INSTR monitorenter ;
        public class table._cls2.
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

            public table._cls2.()
            {
                scala.collection.mutable.HashTable.HashUtils.class.$init$(this);
                scala.collection.mutable.HashTable.class.$init$(this);
                sizeMapInit(table().length);
            }
        }

        if(x$1.elem == null)
            x$1.elem = new table._cls2.();
        this;
        JVM INSTR monitorexit ;
        return (table._cls2.)x$1.elem;
        parhashmapcombiner;
        JVM INSTR monitorexit ;
        throw ;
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

    private int tableLoadFactor()
    {
        return tableLoadFactor;
    }

    private int mask()
    {
        return mask;
    }

    private void mask_$eq(int x$1)
    {
        mask = x$1;
    }

    public int scala$collection$parallel$mutable$ParHashMapCombiner$$nonmasklen()
    {
        return scala$collection$parallel$mutable$ParHashMapCombiner$$nonmasklen;
    }

    private void scala$collection$parallel$mutable$ParHashMapCombiner$$nonmasklen_$eq(int x$1)
    {
        scala$collection$parallel$mutable$ParHashMapCombiner$$nonmasklen = x$1;
    }

    public int scala$collection$parallel$mutable$ParHashMapCombiner$$seedvalue()
    {
        return scala$collection$parallel$mutable$ParHashMapCombiner$$seedvalue;
    }

    private void scala$collection$parallel$mutable$ParHashMapCombiner$$seedvalue_$eq(int x$1)
    {
        scala$collection$parallel$mutable$ParHashMapCombiner$$seedvalue = x$1;
    }

    public ParHashMapCombiner $plus$eq(Tuple2 elem)
    {
        sz_$eq(sz() + 1);
        int hc = improve(elemHashCode(elem._1()), scala$collection$parallel$mutable$ParHashMapCombiner$$seedvalue());
        int pos = hc >>> scala$collection$parallel$mutable$ParHashMapCombiner$$nonmasklen();
        if(buckets()[pos] == null)
            buckets()[pos] = new UnrolledBuffer(ClassTag$.MODULE$.apply(scala/collection/mutable/DefaultEntry));
        buckets()[pos].$plus$eq(new DefaultEntry(elem._1(), elem._2()));
        return this;
    }

    public ParHashMap result()
    {
        if(size() < ParHashMapCombiner$.MODULE$.numblocks() * sizeMapBucketSize()) goto _L2; else goto _L1
_L1:
        scala.collection.mutable.HashTable.Contents c;
        AddingHashTable table = new AddingHashTable(size(), tableLoadFactor(), scala$collection$parallel$mutable$ParHashMapCombiner$$seedvalue());
        scala.collection.mutable.UnrolledBuffer.Unrolled bucks[] = (scala.collection.mutable.UnrolledBuffer.Unrolled[])Predef$.MODULE$.refArrayOps((Object[])buckets()).map(new Serializable() {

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
, Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply(scala/collection/mutable/UnrolledBuffer$Unrolled)));
        int insertcount = BoxesRunTime.unboxToInt(combinerTaskSupport().executeAndWaitResult(new FillBlocks(bucks, table, 0, bucks.length)));
        table.setSize(insertcount);
        c = table.hashTableContents();
        new ParHashMap(c);
          goto _L3
_L2:
        VolatileObjectRef table$module;
        table$module = new VolatileObjectRef(null);
        for(int i = 0; i < ParHashMapCombiner$.MODULE$.numblocks(); i++)
            if(buckets()[i] != null)
                buckets()[i].foreach(new Serializable(table$module) {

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
                if(ParHashMapCombiner.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParHashMapCombiner.this;
                    this.table$module$1 = table$module$1;
                    super();
                    return;
                }
            }
                }
);

        new ParHashMap(scala$collection$parallel$mutable$ParHashMapCombiner$$table$1(table$module).hashTableContents());
_L3:
        return;
    }

    public volatile Object result()
    {
        return result();
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq((Tuple2)elem);
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq((Tuple2)elem);
    }

    public final table._cls2. scala$collection$parallel$mutable$ParHashMapCombiner$$table$1(VolatileObjectRef table$module$1)
    {
        return table$module$1.elem != null ? (table._cls2.)table$module$1.elem : scala$collection$parallel$mutable$ParHashMapCombiner$$table$1$lzycompute(table$module$1);
    }

    public ParHashMapCombiner(int tableLoadFactor)
    {
        this.tableLoadFactor = tableLoadFactor;
        super(ParHashMapCombiner$.MODULE$.numblocks());
        scala.collection.mutable.HashTable.HashUtils.class.$init$(this);
        mask = ParHashMapCombiner$.MODULE$.discriminantmask();
        scala$collection$parallel$mutable$ParHashMapCombiner$$nonmasklen = ParHashMapCombiner$.MODULE$.nonmasklength();
        scala$collection$parallel$mutable$ParHashMapCombiner$$seedvalue = 27;
    }

    private final int tableLoadFactor;
    private int mask;
    private int scala$collection$parallel$mutable$ParHashMapCombiner$$nonmasklen;
    private int scala$collection$parallel$mutable$ParHashMapCombiner$$seedvalue;

    // Unreferenced inner class scala/collection/parallel/mutable/ParHashMapCombiner$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends ParHashMapCombiner
    {

    }

}
