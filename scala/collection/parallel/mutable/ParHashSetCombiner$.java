// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParHashSet.scala

package scala.collection.parallel.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.*;
import scala.collection.Iterator;
import scala.collection.generic.FilterMonadic;
import scala.collection.mutable.*;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParHashSetCombiner

public final class ParHashSetCombiner$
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

    public ParHashSetCombiner apply()
    {
        return new ParHashSetCombiner() {

        }
;
    }

    private ParHashSetCombiner$()
    {
    }

    public static final ParHashSetCombiner$ MODULE$ = this;
    private final int discriminantbits = 5;
    private final int numblocks = 1 << discriminantbits();
    private final int discriminantmask = (1 << discriminantbits()) - 1;
    private final int nonmasklength = 32 - discriminantbits();

    static 
    {
        new ParHashSetCombiner$();
    }

    // Unreferenced inner class scala/collection/parallel/mutable/ParHashSetCombiner$$anon$2

/* anonymous class */
    public class anon._cls2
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
                seedvalue_$eq($outer.scala$collection$parallel$mutable$ParHashSetCombiner$$seedvalue());
                Predef$.MODULE$.refArrayOps((Object[])$outer.buckets()).withFilter(new Serializable() {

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

                    public anon._cls2 scala$collection$parallel$mutable$ParHashSetCombiner$$anon$$anonfun$$$outer()
                    {
                        return $outer;
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply((UnrolledBuffer)v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    public final anon._cls2 $outer;

                    public 
                    {
                        if(anon._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anon._cls2.this;
                            super();
                            return;
                        }
                    }
                }
);
            }
    }


    // Unreferenced inner class scala/collection/parallel/mutable/ParHashSetCombiner$$anonfun$parPopulate$1

/* anonymous class */
    public class anonfun.parPopulate._cls1 extends AbstractFunction1
        implements Serializable
    {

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
        private final ParHashSetCombiner.AddingFlatHashTable table$1;
        private final IntRef leftinserts$1;

            public 
            {
                this.table$1 = table$1;
                this.leftinserts$1 = leftinserts$1;
                super();
            }
    }

}
