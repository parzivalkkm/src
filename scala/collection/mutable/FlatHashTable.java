// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlatHashTable.scala

package scala.collection.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.*;
import scala.collection.*;
import scala.runtime.*;
import scala.util.Random;
import scala.util.hashing.package$;

// Referenced classes of package scala.collection.mutable:
//            FlatHashTable$, StringBuilder, ArrayOps

public interface FlatHashTable
    extends HashUtils
{
    public static class Contents
    {

        public int loadFactor()
        {
            return loadFactor;
        }

        public Object[] table()
        {
            return table;
        }

        public int tableSize()
        {
            return tableSize;
        }

        public int threshold()
        {
            return threshold;
        }

        public int seedvalue()
        {
            return seedvalue;
        }

        public int[] sizemap()
        {
            return sizemap;
        }

        private final int loadFactor;
        private final Object table[];
        private final int tableSize;
        private final int threshold;
        private final int seedvalue;
        private final int sizemap[];

        public Contents(int loadFactor, Object table[], int tableSize, int threshold, int seedvalue, int sizemap[])
        {
            this.loadFactor = loadFactor;
            this.table = table;
            this.tableSize = tableSize;
            this.threshold = threshold;
            this.seedvalue = seedvalue;
            this.sizemap = sizemap;
            super();
        }
    }

    public static interface HashUtils
    {

        public abstract int sizeMapBucketBitSize();

        public abstract int sizeMapBucketSize();

        public abstract int elemHashCode(Object obj);

        public abstract int improve(int i, int j);
    }

    public static abstract class HashUtils.class
    {

        public static final int sizeMapBucketBitSize(HashUtils $this)
        {
            return 5;
        }

        public static final int sizeMapBucketSize(HashUtils $this)
        {
            return 1 << $this.sizeMapBucketBitSize();
        }

        public static int elemHashCode(HashUtils $this, Object elem)
        {
            if(elem == null)
                throw new IllegalArgumentException("Flat hash tables cannot contain null elements.");
            else
                return elem.hashCode();
        }

        public static final int improve(HashUtils $this, int hcode, int seed)
        {
            int improved = package$.MODULE$.byteswap32(hcode);
            int rotation = seed % 32;
            int rotated = improved >>> rotation | improved << 32 - rotation;
            return rotated;
        }

        public static void $init$(HashUtils hashutils)
        {
        }
    }


    public abstract int _loadFactor();

    public abstract void _loadFactor_$eq(int i);

    public abstract Object[] table();

    public abstract void table_$eq(Object aobj[]);

    public abstract int tableSize();

    public abstract void tableSize_$eq(int i);

    public abstract int threshold();

    public abstract void threshold_$eq(int i);

    public abstract int[] sizemap();

    public abstract void sizemap_$eq(int ai[]);

    public abstract int seedvalue();

    public abstract void seedvalue_$eq(int i);

    public abstract int capacity(int i);

    public abstract int initialSize();

    public abstract int randomSeed();

    public abstract int tableSizeSeed();

    public abstract void init(ObjectInputStream objectinputstream, Function1 function1);

    public abstract void serializeTo(ObjectOutputStream objectoutputstream);

    public abstract Option findEntry(Object obj);

    public abstract boolean containsEntry(Object obj);

    public abstract boolean addEntry(Object obj);

    public abstract Option removeEntry(Object obj);

    public abstract Iterator iterator();

    public abstract void nnSizeMapAdd(int i);

    public abstract void nnSizeMapRemove(int i);

    public abstract void nnSizeMapReset(int i);

    public abstract int totalSizeMapBuckets();

    public abstract int calcSizeMapSize(int i);

    public abstract void sizeMapInit(int i);

    public abstract void sizeMapInitAndRebuild();

    public abstract void printSizeMap();

    public abstract void printContents();

    public abstract void sizeMapDisable();

    public abstract boolean isSizeMapDefined();

    public abstract boolean alwaysInitSizeMap();

    public abstract int index(int i);

    public abstract void clearTable();

    public abstract Contents hashTableContents();

    public abstract void initWithContents(Contents contents);

    // Unreferenced inner class scala/collection/mutable/FlatHashTable$$anon$1

/* anonymous class */
    public class .anon._cls1 extends AbstractIterator
    {

        private int i()
        {
            return i;
        }

        private void i_$eq(int x$1)
        {
            i = x$1;
        }

        public boolean hasNext()
        {
            for(; i() < $outer.table().length && $outer.table()[i()] == null; i_$eq(i() + 1));
            return i() < $outer.table().length;
        }

        public Object next()
        {
            if(!hasNext()) goto _L2; else goto _L1
_L1:
            i_$eq(i() + 1);
            $outer.table()[i() - 1];
              goto _L3
_L2:
            Iterator$.MODULE$.empty().next();
_L3:
            return;
        }

        private int i;
        private final FlatHashTable $outer;

            public 
            {
                if(FlatHashTable.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = FlatHashTable.this;
                    super();
                    i = 0;
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/FlatHashTable$$anon$2

/* anonymous class */
    public static class .anon._cls2 extends ThreadLocal
    {

        public Random initialValue()
        {
            return new Random();
        }

        public volatile Object initialValue()
        {
            return initialValue();
        }

    }


    // Unreferenced inner class scala/collection/mutable/FlatHashTable$$anonfun$serializeTo$1

/* anonymous class */
    public class .anonfun.serializeTo._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x$1)
        {
            out$1.writeObject(x$1);
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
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


    // Unreferenced inner class scala/collection/mutable/FlatHashTable$$anonfun$checkConsistent$1

/* anonymous class */
    public class .anonfun.checkConsistent._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int i)
        {
            apply$mcVI$sp(i);
        }

        public void apply$mcVI$sp(int i)
        {
            Serializable serializable;
label0:
            {
                if($outer.table()[i] != null && !$outer.containsEntry($outer.table()[i]))
                {
                    serializable = new Serializable(i) {

                        public final String apply()
                        {
    public class .anonfun.checkConsistent._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int i)
        {
            apply$mcVI$sp(i);
        }

        public void apply$mcVI$sp(int i)
        {
            Serializable serializable;
label0:
            {
                if($outer.table()[i] != null && !$outer.containsEntry($outer.table()[i]))
                {
                    serializable = new Serializable(i)                             return (new StringBuilder()).append(i$1).append(" ").append($outer.outer.table()[i$1]).append(" ").append(Predef$.MODULE$.refArrayOps($outer.outer.table()).mkString()).toString();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        public final .anonfun.checkConsistent._cls1 $outer;
                        public final int i$1;

                    public 
                    {
                        if(.anonfun.checkConsistent._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.checkConsistent._cls1.this;
                            this.i$1 = i$1;
                            super();
                            return;
                        }
                    }
                    }
;
                    Predef$ predef$ = Predef$.MODULE$;
                    if(true)
                        break label0;
                }
                return;
            }
            throw new AssertionError((new StringBuilder()).append("assertion failed: ").append(serializable.apply()).toString());
        }

        public FlatHashTable scala$collection$mutable$FlatHashTable$$anonfun$$$outer()
        {
            return $outer;
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToInt(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final FlatHashTable $outer;

            public 
            {
                if(FlatHashTable.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = FlatHashTable.this;
                    super();
                    return;
                }
            }
    }

}
