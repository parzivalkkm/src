// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParHashSet.scala

package scala.collection.parallel.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.*;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.generic.*;
import scala.collection.immutable.*;
import scala.collection.mutable.*;
import scala.collection.parallel.*;
import scala.reflect.ClassTag$;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParHashSetCombiner$, ParHashSet, ParHashMapCombiner$

public abstract class ParHashSetCombiner extends BucketCombiner
    implements scala.collection.mutable.FlatHashTable.HashUtils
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

        public int offset()
        {
            return offset;
        }

        public int howmany()
        {
            return howmany;
        }

        public Tuple2 result()
        {
            return result;
        }

        public void result_$eq(Tuple2 x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            int i = offset();
            int totalinserts = 0;
            UnrolledBuffer leftover = new UnrolledBuffer(ClassTag$.MODULE$.Any());
            while(i < offset() + howmany()) 
            {
                Tuple2 tuple2_1 = fillBlock(i, buckets[i], leftover);
                if(tuple2_1 != null)
                {
                    Tuple2 tuple2 = new Tuple2(BoxesRunTime.boxToInteger(tuple2_1._1$mcI$sp()), tuple2_1._2());
                    int inserted = tuple2._1$mcI$sp();
                    UnrolledBuffer intonextblock = (UnrolledBuffer)tuple2._2();
                    totalinserts += inserted;
                    leftover = intonextblock;
                    i++;
                } else
                {
                    throw new MatchError(tuple2_1);
                }
            }
            result_$eq(new Tuple2(BoxesRunTime.boxToInteger(totalinserts), leftover));
        }

        private int blocksize()
        {
            return blocksize;
        }

        private int blockStart(int block)
        {
            return block * blocksize();
        }

        private int nextBlockStart(int block)
        {
            return (block + 1) * blocksize();
        }

        private Tuple2 fillBlock(int block, UnrolledBuffer elems, UnrolledBuffer leftovers)
        {
            int beforePos = nextBlockStart(block);
            Tuple2 tuple2_3 = elems != null ? insertAll(-1, beforePos, elems) : new Tuple2(BoxesRunTime.boxToInteger(0), UnrolledBuffer$.MODULE$.apply(Nil$.MODULE$, ClassTag$.MODULE$.Any()));
            if(tuple2_3 != null)
            {
                Tuple2 tuple2 = new Tuple2(BoxesRunTime.boxToInteger(tuple2_3._1$mcI$sp()), tuple2_3._2());
                int elemsIn = tuple2._1$mcI$sp();
                UnrolledBuffer elemsLeft = (UnrolledBuffer)tuple2._2();
                Tuple2 tuple2_2 = insertAll(blockStart(block), beforePos, leftovers);
                if(tuple2_2 != null)
                {
                    Tuple2 tuple2_1 = new Tuple2(BoxesRunTime.boxToInteger(tuple2_2._1$mcI$sp()), tuple2_2._2());
                    int leftoversIn = tuple2_1._1$mcI$sp();
                    UnrolledBuffer leftoversLeft = (UnrolledBuffer)tuple2_1._2();
                    return new Tuple2(BoxesRunTime.boxToInteger(elemsIn + leftoversIn), elemsLeft.concat(leftoversLeft));
                } else
                {
                    throw new MatchError(tuple2_2);
                }
            } else
            {
                throw new MatchError(tuple2_3);
            }
        }

        private Tuple2 insertAll(int atPos, int beforePos, UnrolledBuffer elems)
        {
            AddingFlatHashTable t;
            int i;
            scala.collection.mutable.UnrolledBuffer.Unrolled unrolled;
            int inserted;
            UnrolledBuffer leftovers;
            leftovers = new UnrolledBuffer(ClassTag$.MODULE$.Any());
            inserted = 0;
            unrolled = elems.headPtr();
            i = 0;
            t = table;
_L8:
            if(unrolled == null) goto _L2; else goto _L1
_L1:
            int chunksz;
            Object chunkarr[];
            chunkarr = (Object[])unrolled.array();
            chunksz = unrolled.size();
_L7:
            int res;
            Object elem;
            if(i >= chunksz)
                break; /* Loop/switch isn't completed */
            elem = chunkarr[i];
            res = t.insertEntry(atPos, beforePos, elem);
            if(res < 0) goto _L4; else goto _L3
_L3:
            inserted += res;
            BoxedUnit.UNIT;
              goto _L5
_L4:
            leftovers.$plus$eq(elem);
_L5:
            JVM INSTR pop ;
            i++;
            if(true) goto _L7; else goto _L6
_L6:
            i = 0;
            unrolled = unrolled.next();
              goto _L8
_L2:
            return new Tuple2(BoxesRunTime.boxToInteger(inserted), leftovers);
        }

        public List split()
        {
            int fp = howmany() / 2;
            return List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new FillBlocks[] {
                scala$collection$parallel$mutable$ParHashSetCombiner$FillBlocks$$$outer(). new FillBlocks(buckets, table, offset(), fp), scala$collection$parallel$mutable$ParHashSetCombiner$FillBlocks$$$outer(). new FillBlocks(buckets, table, offset() + fp, howmany() - fp)
            })));
        }

        public void merge(FillBlocks that)
        {
            int atPos = blockStart(that.offset());
            int beforePos = blockStart(that.offset() + that.howmany());
            Tuple2 tuple2_1 = insertAll(atPos, beforePos, (UnrolledBuffer)result()._2());
            if(tuple2_1 != null)
            {
                Tuple2 tuple2 = new Tuple2(BoxesRunTime.boxToInteger(tuple2_1._1$mcI$sp()), tuple2_1._2());
                int inserted = tuple2._1$mcI$sp();
                UnrolledBuffer remainingLeftovers = (UnrolledBuffer)tuple2._2();
                result_$eq(new Tuple2(BoxesRunTime.boxToInteger(result()._1$mcI$sp() + that.result()._1$mcI$sp() + inserted), remainingLeftovers.concat((UnrolledBuffer)that.result()._2())));
                return;
            } else
            {
                throw new MatchError(tuple2_1);
            }
        }

        public boolean shouldSplitFurther()
        {
            return howmany() > package$.MODULE$.thresholdFromSize(ParHashMapCombiner$.MODULE$.numblocks(), scala$collection$parallel$mutable$ParHashSetCombiner$FillBlocks$$$outer().combinerTaskSupport().parallelismLevel());
        }

        public ParHashSetCombiner scala$collection$parallel$mutable$ParHashSetCombiner$FillBlocks$$$outer()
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
            result_$eq((Tuple2)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final UnrolledBuffer buckets[];
        private final AddingFlatHashTable table;
        private final int offset;
        private final int howmany;
        private Tuple2 result;
        private final int blocksize;
        public final ParHashSetCombiner $outer;
        private volatile Throwable throwable;

        public FillBlocks(UnrolledBuffer buckets[], AddingFlatHashTable table, int offset, int howmany)
        {
            this.buckets = buckets;
            this.table = table;
            this.offset = offset;
            this.howmany = howmany;
            if(ParHashSetCombiner.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParHashSetCombiner.this;
                super();
                scala.collection.parallel.Task.class.$init$(this);
                result = new Tuple2(BoxesRunTime.boxToInteger(0x80000000), new UnrolledBuffer(ClassTag$.MODULE$.Any()));
                blocksize = table.tableLength() >> ParHashSetCombiner$.MODULE$.discriminantbits();
                return;
            }
        }
    }

    public class AddingFlatHashTable
        implements FlatHashTable
    {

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
            return scala.collection.mutable.FlatHashTable.class.capacity(this, expectedSize);
        }

        public int initialSize()
        {
            return scala.collection.mutable.FlatHashTable.class.initialSize(this);
        }

        public int randomSeed()
        {
            return scala.collection.mutable.FlatHashTable.class.randomSeed(this);
        }

        public int tableSizeSeed()
        {
            return scala.collection.mutable.FlatHashTable.class.tableSizeSeed(this);
        }

        public void init(ObjectInputStream in, Function1 f)
        {
            scala.collection.mutable.FlatHashTable.class.init(this, in, f);
        }

        public void serializeTo(ObjectOutputStream out)
        {
            scala.collection.mutable.FlatHashTable.class.serializeTo(this, out);
        }

        public Option findEntry(Object elem)
        {
            return scala.collection.mutable.FlatHashTable.class.findEntry(this, elem);
        }

        public boolean containsEntry(Object elem)
        {
            return scala.collection.mutable.FlatHashTable.class.containsEntry(this, elem);
        }

        public boolean addEntry(Object elem)
        {
            return scala.collection.mutable.FlatHashTable.class.addEntry(this, elem);
        }

        public Option removeEntry(Object elem)
        {
            return scala.collection.mutable.FlatHashTable.class.removeEntry(this, elem);
        }

        public Iterator iterator()
        {
            return scala.collection.mutable.FlatHashTable.class.iterator(this);
        }

        public void nnSizeMapAdd(int h)
        {
            scala.collection.mutable.FlatHashTable.class.nnSizeMapAdd(this, h);
        }

        public void nnSizeMapRemove(int h)
        {
            scala.collection.mutable.FlatHashTable.class.nnSizeMapRemove(this, h);
        }

        public void nnSizeMapReset(int tableLength)
        {
            scala.collection.mutable.FlatHashTable.class.nnSizeMapReset(this, tableLength);
        }

        public final int totalSizeMapBuckets()
        {
            return scala.collection.mutable.FlatHashTable.class.totalSizeMapBuckets(this);
        }

        public int calcSizeMapSize(int tableLength)
        {
            return scala.collection.mutable.FlatHashTable.class.calcSizeMapSize(this, tableLength);
        }

        public void sizeMapInit(int tableLength)
        {
            scala.collection.mutable.FlatHashTable.class.sizeMapInit(this, tableLength);
        }

        public void sizeMapInitAndRebuild()
        {
            scala.collection.mutable.FlatHashTable.class.sizeMapInitAndRebuild(this);
        }

        public void printSizeMap()
        {
            scala.collection.mutable.FlatHashTable.class.printSizeMap(this);
        }

        public void printContents()
        {
            scala.collection.mutable.FlatHashTable.class.printContents(this);
        }

        public void sizeMapDisable()
        {
            scala.collection.mutable.FlatHashTable.class.sizeMapDisable(this);
        }

        public boolean isSizeMapDefined()
        {
            return scala.collection.mutable.FlatHashTable.class.isSizeMapDefined(this);
        }

        public boolean alwaysInitSizeMap()
        {
            return scala.collection.mutable.FlatHashTable.class.alwaysInitSizeMap(this);
        }

        public final int index(int hcode)
        {
            return scala.collection.mutable.FlatHashTable.class.index(this, hcode);
        }

        public void clearTable()
        {
            scala.collection.mutable.FlatHashTable.class.clearTable(this);
        }

        public scala.collection.mutable.FlatHashTable.Contents hashTableContents()
        {
            return scala.collection.mutable.FlatHashTable.class.hashTableContents(this);
        }

        public void initWithContents(scala.collection.mutable.FlatHashTable.Contents c)
        {
            scala.collection.mutable.FlatHashTable.class.initWithContents(this, c);
        }

        public final int sizeMapBucketBitSize()
        {
            return scala.collection.mutable.FlatHashTable.HashUtils.class.sizeMapBucketBitSize(this);
        }

        public final int sizeMapBucketSize()
        {
            return scala.collection.mutable.FlatHashTable.HashUtils.class.sizeMapBucketSize(this);
        }

        public int elemHashCode(Object elem)
        {
            return scala.collection.mutable.FlatHashTable.HashUtils.class.elemHashCode(this, elem);
        }

        public final int improve(int hcode, int seed)
        {
            return scala.collection.mutable.FlatHashTable.HashUtils.class.improve(this, hcode, seed);
        }

        public String toString()
        {
            Predef$ predef$ = Predef$.MODULE$;
            return (new StringOps("AFHT(%s)")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                BoxesRunTime.boxToInteger(table().length)
            }))));
        }

        public int tableLength()
        {
            return table().length;
        }

        public void setSize(int sz)
        {
            tableSize_$eq(sz);
        }

        public int insertEntry(int insertAt, int comesBefore, Object elem)
        {
            int h = insertAt;
            if(insertAt == -1)
                h = index(elemHashCode(elem));
            Object entry = table()[h];
            do
            {
                if(entry == null)
                {
                    table()[h] = elem;
                    nnSizeMapAdd(h);
                    return 1;
                }
                if(entry != elem ? entry != null ? (entry instanceof Number) ? BoxesRunTime.equalsNumObject((Number)entry, elem) : (entry instanceof Character) ? BoxesRunTime.equalsCharObject((Character)entry, elem) : entry.equals(elem) : false : true)
                    return 0;
                if(++h >= comesBefore)
                    return -1;
                entry = table()[h];
            } while(true);
        }

        public ParHashSetCombiner scala$collection$parallel$mutable$ParHashSetCombiner$AddingFlatHashTable$$$outer()
        {
            return $outer;
        }

        public final ParHashSetCombiner $outer;
        private transient int _loadFactor;
        private transient Object table[];
        private transient int tableSize;
        private transient int threshold;
        private transient int sizemap[];
        private transient int seedvalue;

        public AddingFlatHashTable(int numelems, int lf, int inseedvalue)
        {
            if(ParHashSetCombiner.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParHashSetCombiner.this;
                super();
                scala.collection.mutable.FlatHashTable.HashUtils.class.$init$(this);
                scala.collection.mutable.FlatHashTable.class.$init$(this);
                _loadFactor_$eq(lf);
                table_$eq(new Object[capacity(FlatHashTable$.MODULE$.sizeForThreshold(numelems, _loadFactor()))]);
                tableSize_$eq(0);
                threshold_$eq(FlatHashTable$.MODULE$.newThreshold(_loadFactor(), table().length));
                seedvalue_$eq(inseedvalue);
                sizeMapInit(table().length);
                return;
            }
        }
    }


    public static ParHashSetCombiner apply()
    {
        return ParHashSetCombiner$.MODULE$.apply();
    }

    public final int sizeMapBucketBitSize()
    {
        return scala.collection.mutable.FlatHashTable.HashUtils.class.sizeMapBucketBitSize(this);
    }

    public final int sizeMapBucketSize()
    {
        return scala.collection.mutable.FlatHashTable.HashUtils.class.sizeMapBucketSize(this);
    }

    public int elemHashCode(Object elem)
    {
        return scala.collection.mutable.FlatHashTable.HashUtils.class.elemHashCode(this, elem);
    }

    public final int improve(int hcode, int seed)
    {
        return scala.collection.mutable.FlatHashTable.HashUtils.class.improve(this, hcode, seed);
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

    private int nonmasklen()
    {
        return nonmasklen;
    }

    private void nonmasklen_$eq(int x$1)
    {
        nonmasklen = x$1;
    }

    public int scala$collection$parallel$mutable$ParHashSetCombiner$$seedvalue()
    {
        return scala$collection$parallel$mutable$ParHashSetCombiner$$seedvalue;
    }

    private void scala$collection$parallel$mutable$ParHashSetCombiner$$seedvalue_$eq(int x$1)
    {
        scala$collection$parallel$mutable$ParHashSetCombiner$$seedvalue = x$1;
    }

    public ParHashSetCombiner $plus$eq(Object elem)
    {
        sz_$eq(sz() + 1);
        int hc = improve(elemHashCode(elem), scala$collection$parallel$mutable$ParHashSetCombiner$$seedvalue());
        int pos = hc >>> nonmasklen();
        if(buckets()[pos] == null)
            buckets()[pos] = new UnrolledBuffer(ClassTag$.MODULE$.Any());
        buckets()[pos].$plus$eq(elem);
        return this;
    }

    public ParHashSet result()
    {
        scala.collection.mutable.FlatHashTable.Contents contents = size() < ParHashSetCombiner$.MODULE$.numblocks() * sizeMapBucketSize() ? seqPopulate() : parPopulate();
        return new ParHashSet(contents);
    }

    private scala.collection.mutable.FlatHashTable.Contents parPopulate()
    {
        AddingFlatHashTable table = new AddingFlatHashTable(size(), tableLoadFactor(), scala$collection$parallel$mutable$ParHashSetCombiner$$seedvalue());
        Tuple2 tuple2_1 = (Tuple2)combinerTaskSupport().executeAndWaitResult(new FillBlocks(buckets(), table, 0, buckets().length));
        if(tuple2_1 != null)
        {
            Tuple2 tuple2 = new Tuple2(BoxesRunTime.boxToInteger(tuple2_1._1$mcI$sp()), tuple2_1._2());
            int inserted = tuple2._1$mcI$sp();
            UnrolledBuffer leftovers = (UnrolledBuffer)tuple2._2();
            IntRef leftinserts = new IntRef(0);
            leftovers.foreach(new Serializable(table, leftinserts) {

                public final void apply(Object elem)
                {
                    leftinserts$1.elem = leftinserts$1.elem + table$1.insertEntry(0, table$1.tableLength(), elem);
                }

                public final volatile Object apply(Object v1)
                {
                    apply(v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final AddingFlatHashTable table$1;
                private final IntRef leftinserts$1;

            public 
            {
                this.table$1 = table$1;
                this.leftinserts$1 = leftinserts$1;
                super();
            }
            }
);
            table.setSize(leftinserts.elem + inserted);
            return table.hashTableContents();
        } else
        {
            throw new MatchError(tuple2_1);
        }
    }

    private scala.collection.mutable.FlatHashTable.Contents seqPopulate()
    {
        FlatHashTable tbl = new FlatHashTable() {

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
                return scala.collection.mutable.FlatHashTable.class.capacity(this, expectedSize);
            }

            public int initialSize()
            {
                return scala.collection.mutable.FlatHashTable.class.initialSize(this);
            }

            public int randomSeed()
            {
                return scala.collection.mutable.FlatHashTable.class.randomSeed(this);
            }

            public int tableSizeSeed()
            {
                return scala.collection.mutable.FlatHashTable.class.tableSizeSeed(this);
            }

            public void init(ObjectInputStream in, Function1 f)
            {
                scala.collection.mutable.FlatHashTable.class.init(this, in, f);
            }

            public void serializeTo(ObjectOutputStream out)
            {
                scala.collection.mutable.FlatHashTable.class.serializeTo(this, out);
            }

            public Option findEntry(Object elem)
            {
                return scala.collection.mutable.FlatHashTable.class.findEntry(this, elem);
            }

            public boolean containsEntry(Object elem)
            {
                return scala.collection.mutable.FlatHashTable.class.containsEntry(this, elem);
            }

            public boolean addEntry(Object elem)
            {
                return scala.collection.mutable.FlatHashTable.class.addEntry(this, elem);
            }

            public Option removeEntry(Object elem)
            {
                return scala.collection.mutable.FlatHashTable.class.removeEntry(this, elem);
            }

            public Iterator iterator()
            {
                return scala.collection.mutable.FlatHashTable.class.iterator(this);
            }

            public void nnSizeMapAdd(int h)
            {
                scala.collection.mutable.FlatHashTable.class.nnSizeMapAdd(this, h);
            }

            public void nnSizeMapRemove(int h)
            {
                scala.collection.mutable.FlatHashTable.class.nnSizeMapRemove(this, h);
            }

            public void nnSizeMapReset(int tableLength)
            {
                scala.collection.mutable.FlatHashTable.class.nnSizeMapReset(this, tableLength);
            }

            public final int totalSizeMapBuckets()
            {
                return scala.collection.mutable.FlatHashTable.class.totalSizeMapBuckets(this);
            }

            public int calcSizeMapSize(int tableLength)
            {
                return scala.collection.mutable.FlatHashTable.class.calcSizeMapSize(this, tableLength);
            }

            public void sizeMapInit(int tableLength)
            {
                scala.collection.mutable.FlatHashTable.class.sizeMapInit(this, tableLength);
            }

            public void sizeMapInitAndRebuild()
            {
                scala.collection.mutable.FlatHashTable.class.sizeMapInitAndRebuild(this);
            }

            public void printSizeMap()
            {
                scala.collection.mutable.FlatHashTable.class.printSizeMap(this);
            }

            public void printContents()
            {
                scala.collection.mutable.FlatHashTable.class.printContents(this);
            }

            public void sizeMapDisable()
            {
                scala.collection.mutable.FlatHashTable.class.sizeMapDisable(this);
            }

            public boolean isSizeMapDefined()
            {
                return scala.collection.mutable.FlatHashTable.class.isSizeMapDefined(this);
            }

            public boolean alwaysInitSizeMap()
            {
                return scala.collection.mutable.FlatHashTable.class.alwaysInitSizeMap(this);
            }

            public final int index(int hcode)
            {
                return scala.collection.mutable.FlatHashTable.class.index(this, hcode);
            }

            public void clearTable()
            {
                scala.collection.mutable.FlatHashTable.class.clearTable(this);
            }

            public scala.collection.mutable.FlatHashTable.Contents hashTableContents()
            {
                return scala.collection.mutable.FlatHashTable.class.hashTableContents(this);
            }

            public void initWithContents(scala.collection.mutable.FlatHashTable.Contents c)
            {
                scala.collection.mutable.FlatHashTable.class.initWithContents(this, c);
            }

            public final int sizeMapBucketBitSize()
            {
                return scala.collection.mutable.FlatHashTable.HashUtils.class.sizeMapBucketBitSize(this);
            }

            public final int sizeMapBucketSize()
            {
                return scala.collection.mutable.FlatHashTable.HashUtils.class.sizeMapBucketSize(this);
            }

            public int elemHashCode(Object elem)
            {
                return scala.collection.mutable.FlatHashTable.HashUtils.class.elemHashCode(this, elem);
            }

            public final int improve(int hcode, int seed)
            {
                return scala.collection.mutable.FlatHashTable.HashUtils.class.improve(this, hcode, seed);
            }

            private transient int _loadFactor;
            private transient Object table[];
            private transient int tableSize;
            private transient int threshold;
            private transient int sizemap[];
            private transient int seedvalue;

            public 
            {
                scala.collection.mutable.FlatHashTable.HashUtils.class.$init$(this);
                scala.collection.mutable.FlatHashTable.class.$init$(this);
                sizeMapInit(table().length);
                seedvalue_$eq(scala$collection$parallel$mutable$ParHashSetCombiner$$seedvalue());
                Predef$.MODULE$.refArrayOps((Object[])buckets()).withFilter(new Serializable() {

                    public final boolean apply(UnrolledBuffer buffer)
                    {
                        return buffer != null;
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return BoxesRunTime.boxToBoolean(apply((UnrolledBuffer)v1));
                    }

                    public static final long serialVersionUID = 0L;

                }
).foreach(new Serializable() {

                    public final void apply(UnrolledBuffer buffer)
                    {
                        buffer.foreach(new Serializable() {

                            public final boolean apply(Object elem)
                            {
                                return $outer.outer.addEntry(elem);
                            }

                            public final volatile Object apply(Object v1)
                            {
                                return BoxesRunTime.boxToBoolean(apply(v1));
                            }

                            public static final long serialVersionUID = 0L;
                            private final .anonfun._cls2 $outer;

                        public 
                        {
                            if(.anonfun._cls2.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun._cls2.this;
                                super();
                                return;
                            }
                        }
                        }
);
                    }

                    public .anon._cls2 scala$collection$parallel$mutable$ParHashSetCombiner$$anon$$anonfun$$$outer()
                    {
                        return $outer;
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply((UnrolledBuffer)v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    public final .anon._cls2 $outer;

                    public 
                    {
                        if(.anon._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls2.this;
                            super();
                            return;
                        }
                    }
                }
);
            }
        }
;
        return tbl.hashTableContents();
    }

    public volatile Object result()
    {
        return result();
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public ParHashSetCombiner(int tableLoadFactor)
    {
        this.tableLoadFactor = tableLoadFactor;
        super(ParHashSetCombiner$.MODULE$.numblocks());
        scala.collection.mutable.FlatHashTable.HashUtils.class.$init$(this);
        mask = ParHashSetCombiner$.MODULE$.discriminantmask();
        nonmasklen = ParHashSetCombiner$.MODULE$.nonmasklength();
        scala$collection$parallel$mutable$ParHashSetCombiner$$seedvalue = 27;
    }

    private final int tableLoadFactor;
    private int mask;
    private int nonmasklen;
    private int scala$collection$parallel$mutable$ParHashSetCombiner$$seedvalue;

    // Unreferenced inner class scala/collection/parallel/mutable/ParHashSetCombiner$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends ParHashSetCombiner
    {

    }

}
