// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashTable.scala

package scala.collection.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import scala.*;
import scala.collection.*;
import scala.runtime.*;
import scala.util.hashing.package$;

// Referenced classes of package scala.collection.mutable:
//            HashEntry, StringBuilder, HashTable$, ArrayOps

public interface HashTable
    extends HashUtils
{
    public static class Contents
    {

        public int loadFactor()
        {
            return loadFactor;
        }

        public HashEntry[] table()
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

        public String debugInformation()
        {
            return DebugUtils$.MODULE$.buildString(new Serializable() {

                public final void apply(Function1 append)
                {
                    append.apply("Hash table contents");
                    append.apply("-------------------");
                    append.apply((new StringBuilder()).append("Table: [").append(DebugUtils$.MODULE$.arrayString($outer.table(), 0, $outer.table().length)).append("]").toString());
                    append.apply((new StringBuilder()).append("Table size: ").append(BoxesRunTime.boxToInteger($outer.tableSize())).toString());
                    append.apply((new StringBuilder()).append("Load factor: ").append(BoxesRunTime.boxToInteger($outer.loadFactor())).toString());
                    append.apply((new StringBuilder()).append("Seedvalue: ").append(BoxesRunTime.boxToInteger($outer.seedvalue())).toString());
                    append.apply((new StringBuilder()).append("Threshold: ").append(BoxesRunTime.boxToInteger($outer.threshold())).toString());
                    append.apply((new StringBuilder()).append("Sizemap: [").append(DebugUtils$.MODULE$.arrayString($outer.sizemap(), 0, $outer.sizemap().length)).append("]").toString());
                }

                public final volatile Object apply(Object v1)
                {
                    apply((Function1)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final Contents $outer;

                public 
                {
                    if(Contents.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Contents.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        private final int loadFactor;
        private final HashEntry table[];
        private final int tableSize;
        private final int threshold;
        private final int seedvalue;
        private final int sizemap[];

        public Contents(int loadFactor, HashEntry table[], int tableSize, int threshold, int seedvalue, int sizemap[])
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

        public static int elemHashCode(HashUtils $this, Object key)
        {
            return ScalaRunTime$.MODULE$.hash(key);
        }

        public static final int improve(HashUtils $this, int hcode, int seed)
        {
            int i = package$.MODULE$.byteswap32(hcode);
            int rotation = seed % 32;
            int rotated = i >>> rotation | i << 32 - rotation;
            return rotated;
        }

        public static void $init$(HashUtils hashutils)
        {
        }
    }


    public abstract int _loadFactor();

    public abstract void _loadFactor_$eq(int i);

    public abstract HashEntry[] table();

    public abstract void table_$eq(HashEntry ahashentry[]);

    public abstract int tableSize();

    public abstract void tableSize_$eq(int i);

    public abstract int threshold();

    public abstract void threshold_$eq(int i);

    public abstract int[] sizemap();

    public abstract void sizemap_$eq(int ai[]);

    public abstract int seedvalue();

    public abstract void seedvalue_$eq(int i);

    public abstract int tableSizeSeed();

    public abstract int initialSize();

    public abstract void init(ObjectInputStream objectinputstream, Function0 function0);

    public abstract void serializeTo(ObjectOutputStream objectoutputstream, Function1 function1);

    public abstract HashEntry findEntry(Object obj);

    public abstract void addEntry(HashEntry hashentry);

    public abstract HashEntry findOrAddEntry(Object obj, Object obj1);

    public abstract HashEntry createNewEntry(Object obj, Object obj1);

    public abstract HashEntry removeEntry(Object obj);

    public abstract Iterator entriesIterator();

    public abstract void foreachEntry(Function1 function1);

    public abstract void clearTable();

    public abstract void nnSizeMapAdd(int i);

    public abstract void nnSizeMapRemove(int i);

    public abstract void nnSizeMapReset(int i);

    public abstract int totalSizeMapBuckets();

    public abstract int calcSizeMapSize(int i);

    public abstract void sizeMapInit(int i);

    public abstract void sizeMapInitAndRebuild();

    public abstract void printSizeMap();

    public abstract void sizeMapDisable();

    public abstract boolean isSizeMapDefined();

    public abstract boolean alwaysInitSizeMap();

    public abstract boolean elemEquals(Object obj, Object obj1);

    public abstract int index(int i);

    public abstract void initWithContents(Contents contents);

    public abstract Contents hashTableContents();

    // Unreferenced inner class scala/collection/mutable/HashTable$$anon$1

/* anonymous class */
    public class .anon._cls1 extends AbstractIterator
    {
            private class class
            {

                public static int tableSizeSeed(HashTable $this)
                {
                    return Integer.bitCount($this.table().length - 1);
                }

                public static int initialSize(HashTable $this)
                {
                    return 16;
                }

                private static int initialThreshold(HashTable $this, int _loadFactor)
                {
                    return HashTable$.MODULE$.newThreshold(_loadFactor, initialCapacity($this));
                }

                private static int initialCapacity(HashTable $this)
                {
                    return HashTable$.MODULE$.capacity($this.initialSize());
                }

                public static int scala$collection$mutable$HashTable$$lastPopulatedIndex(HashTable $this)
                {
                    int idx;
                    for(idx = $this.table().length - 1; $this.table()[idx] == null && idx > 0; idx--);
                    return idx;
                }

                public static void init(HashTable $this, ObjectInputStream in, Function0 readEntry)
                {
                    in.defaultReadObject();
                    $this._loadFactor_$eq(in.readInt());
                    Predef$.MODULE$.assert($this._loadFactor() > 0);
                    int size = in.readInt();
                    $this.tableSize_$eq(0);
                    Predef$.MODULE$.assert(size >= 0);
                    $this.seedvalue_$eq(in.readInt());
                    boolean smDefined = in.readBoolean();
                    $this.table_$eq(new HashEntry[HashTable$.MODULE$.capacity(HashTable$.MODULE$.sizeForThreshold($this._loadFactor(), size))]);
                    $this.threshold_$eq(HashTable$.MODULE$.newThreshold($this._loadFactor(), Predef$.MODULE$.refArrayOps((Object[])$this.table()).size()));
                    if(smDefined)
                        $this.sizeMapInit($this.table().length);
                    else
                        $this.sizemap_$eq(null);
                    for(int index = 0; index < size; index++)
                        $this.addEntry((HashEntry)readEntry.apply());

                }

                public static void serializeTo(HashTable $this, ObjectOutputStream out, Function1 writeEntry)
                {
                    out.defaultWriteObject();
                    out.writeInt($this._loadFactor());
                    out.writeInt($this.tableSize());
                    out.writeInt($this.seedvalue());
                    out.writeBoolean($this.isSizeMapDefined());
                    $this.foreachEntry(writeEntry);
                }

                public static HashEntry findEntry(HashTable $this, Object key)
                {
                    return scala$collection$mutable$HashTable$$findEntry0($this, key, $this.index($this.elemHashCode(key)));
                }

                public static HashEntry scala$collection$mutable$HashTable$$findEntry0(HashTable $this, Object key, int h)
                {
                    HashEntry e = $this.table()[h];
                    do
                    {
                        if(e == null || $this.elemEquals(e.key(), key))
                            return e;
                        e = (HashEntry)e.next();
                    } while(true);
                }

                public static void addEntry(HashTable $this, HashEntry e)
                {
                    scala$collection$mutable$HashTable$$addEntry0($this, e, $this.index($this.elemHashCode(e.key())));
                }

                public static void scala$collection$mutable$HashTable$$addEntry0(HashTable $this, HashEntry e, int h)
                {
                    e.next_$eq($this.table()[h]);
                    $this.table()[h] = e;
                    $this.tableSize_$eq($this.tableSize() + 1);
                    $this.nnSizeMapAdd(h);
                    if($this.tableSize() > $this.threshold())
                        resize($this, 2 * $this.table().length);
                }

                public static HashEntry findOrAddEntry(HashTable $this, Object key, Object value)
                {
                    int h;
                    HashEntry e;
                    h = $this.index($this.elemHashCode(key));
                    e = scala$collection$mutable$HashTable$$findEntry0($this, key, h);
                    if(e == null) goto _L2; else goto _L1
_L1:
                    e;
                      goto _L3
_L2:
                    scala$collection$mutable$HashTable$$addEntry0($this, $this.createNewEntry(key, value), h);
                    null;
_L3:
                    return;
                }

                public static HashEntry removeEntry(HashTable $this, Object key)
                {
                    int h;
                    HashEntry e;
                    h = $this.index($this.elemHashCode(key));
                    e = $this.table()[h];
                    if(e == null) goto _L2; else goto _L1
_L1:
                    HashEntry e1;
                    if($this.elemEquals(e.key(), key))
                    {
                        $this.table()[h] = (HashEntry)e.next();
                        $this.tableSize_$eq($this.tableSize() - 1);
                        $this.nnSizeMapRemove(h);
                        return e;
                    }
                    e1 = (HashEntry)e.next();
_L7:
                    if(e1 != null && !$this.elemEquals(e1.key(), key)) goto _L4; else goto _L3
_L3:
                    if(e1 != null) goto _L5; else goto _L2
_L2:
                    return null;
_L5:
                    e.next_$eq(e1.next());
                    $this.tableSize_$eq($this.tableSize() - 1);
                    $this.nnSizeMapRemove(h);
                    return e1;
_L4:
                    e = e1;
                    e1 = (HashEntry)e1.next();
                    if(true) goto _L7; else goto _L6
_L6:
                }

                public static Iterator entriesIterator(HashTable $this)
                {
                    return $this. new AbstractIterator()     public class .anon._cls1 extends AbstractIterator
    {;
                }

                public static void foreachEntry(HashTable $this, Function1 f)
                {
                    HashEntry iterTable[] = $this.table();
                    int idx = scala$collection$mutable$HashTable$$lastPopulatedIndex($this);
                    HashEntry es = iterTable[idx];
                    do
                    {
                        if(es == null)
                            return;
                        f.apply(es);
                        es = (HashEntry)es.next();
                        while(es == null && idx > 0) 
                        {
                            idx--;
                            es = iterTable[idx];
                        }
                    } while(true);
                }

                public static void clearTable(HashTable $this)
                {
                    for(int i = $this.table().length - 1; i >= 0; i--)
                        $this.table()[i] = null;

                    $this.tableSize_$eq(0);
                    $this.nnSizeMapReset(0);
                }

                private static void resize(HashTable $this, int newSize)
                {
                    HashEntry oldTable[] = $this.table();
                    $this.table_$eq(new HashEntry[newSize]);
                    $this.nnSizeMapReset($this.table().length);
                    int i = oldTable.length - 1;
label0:
                    do
                    {
                        if(i >= 0)
                        {
                            HashEntry e = oldTable[i];
                            do
                            {
                                if(e == null)
                                {
                                    i--;
                                    continue label0;
                                }
                                int h = $this.index($this.elemHashCode(e.key()));
                                HashEntry e1 = (HashEntry)e.next();
                                e.next_$eq($this.table()[h]);
                                $this.table()[h] = e;
                                e = e1;
                                $this.nnSizeMapAdd(h);
                            } while(true);
                        }
                        $this.threshold_$eq(HashTable$.MODULE$.newThreshold($this._loadFactor(), newSize));
                        return;
                    } while(true);
                }

                public static void nnSizeMapAdd(HashTable $this, int h)
                {
                    if($this.sizemap() != null)
                    {
                        int ai[] = $this.sizemap();
                        int i = h >> $this.sizeMapBucketBitSize();
                        ai[i] = ai[i] + 1;
                    }
                }

                public static void nnSizeMapRemove(HashTable $this, int h)
                {
                    if($this.sizemap() != null)
                    {
                        int ai[] = $this.sizemap();
                        int i = h >> $this.sizeMapBucketBitSize();
                        ai[i] = ai[i] - 1;
                    }
                }

                public static void nnSizeMapReset(HashTable $this, int tableLength)
                {
                    if($this.sizemap() != null)
                    {
                        int nsize = $this.calcSizeMapSize(tableLength);
                        if($this.sizemap().length != nsize)
                            $this.sizemap_$eq(new int[nsize]);
                        else
                            Arrays.fill($this.sizemap(), 0);
                    }
                }

                public static final int totalSizeMapBuckets(HashTable $this)
                {
                    return $this.sizeMapBucketSize() >= $this.table().length ? $this.table().length / $this.sizeMapBucketSize() : 1;
                }

                public static int calcSizeMapSize(HashTable $this, int tableLength)
                {
                    return (tableLength >> $this.sizeMapBucketBitSize()) + 1;
                }

                public static void sizeMapInit(HashTable $this, int tableLength)
                {
                    $this.sizemap_$eq(new int[$this.calcSizeMapSize(tableLength)]);
                }

                public static void sizeMapInitAndRebuild(HashTable $this)
                {
                    $this.sizeMapInit($this.table().length);
                    int tableidx = 0;
                    int bucketidx = 0;
                    HashEntry tbl[] = $this.table();
                    int tableuntil;
                    if(tbl.length < $this.sizeMapBucketSize())
                        tableuntil = tbl.length;
                    else
                        tableuntil = $this.sizeMapBucketSize();
                    for(int totalbuckets = $this.totalSizeMapBuckets(); bucketidx < totalbuckets; bucketidx++)
                    {
                        int currbucketsize = 0;
                        for(; tableidx < tableuntil; tableidx++)
                        {
                            for(HashEntry e = tbl[tableidx]; e != null; e = (HashEntry)e.next())
                                currbucketsize++;

                        }

                        $this.sizemap()[bucketidx] = currbucketsize;
                        tableuntil += $this.sizeMapBucketSize();
                    }

                }

                public static void printSizeMap(HashTable $this)
                {
                    Predef$.MODULE$.println(Predef$.MODULE$.intArrayOps($this.sizemap()).toList());
                }

                public static void sizeMapDisable(HashTable $this)
                {
                    $this.sizemap_$eq(null);
                }

                public static boolean isSizeMapDefined(HashTable $this)
                {
                    return $this.sizemap() != null;
                }

                public static boolean alwaysInitSizeMap(HashTable $this)
                {
                    return false;
                }

                public static boolean elemEquals(HashTable $this, Object key1, Object key2)
                {
                    return key1 != key2 ? key1 != null ? (key1 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key1, key2) : (key1 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key1, key2) : !key1.equals(key2) : true : false;
                }

                public static final int index(HashTable $this, int hcode)
                {
                    int ones = $this.table().length - 1;
                    int improved = $this.improve(hcode, $this.seedvalue());
                    int shifted = improved >> 32 - Integer.bitCount(ones) & ones;
                    return shifted;
                }

                public static void initWithContents(HashTable $this, Contents c)
                {
                    if(c != null)
                    {
                        $this._loadFactor_$eq(c.loadFactor());
                        $this.table_$eq(c.table());
                        $this.tableSize_$eq(c.tableSize());
                        $this.threshold_$eq(c.threshold());
                        $this.seedvalue_$eq(c.seedvalue());
                        $this.sizemap_$eq(c.sizemap());
                    }
                    if($this.alwaysInitSizeMap() && $this.sizemap() == null)
                        $this.sizeMapInitAndRebuild();
                }

                public static Contents hashTableContents(HashTable $this)
                {
                    return new Contents($this._loadFactor(), $this.table(), $this.tableSize(), $this.threshold(), $this.seedvalue(), $this.sizemap());
                }

                public static void $init$(HashTable $this)
                {
                    $this._loadFactor_$eq(HashTable$.MODULE$.defaultLoadFactor());
                    $this.table_$eq(new HashEntry[initialCapacity($this)]);
                    $this.tableSize_$eq(0);
                    $this.threshold_$eq(initialThreshold($this, $this._loadFactor()));
                    $this.sizemap_$eq(null);
                    $this.seedvalue_$eq($this.tableSizeSeed());
                }
            }


        private HashEntry[] iterTable()
        {
            return iterTable;
        }

        private int idx()
        {
            return idx;
        }

        private void idx_$eq(int x$1)
        {
            idx = x$1;
        }

        private HashEntry es()
        {
            return es;
        }

        private void es_$eq(HashEntry x$1)
        {
            es = x$1;
        }

        public boolean hasNext()
        {
            return es() != null;
        }

        public HashEntry next()
        {
            HashEntry res = es();
            es_$eq((HashEntry)es().next());
            for(; es() == null && idx() > 0; es_$eq(iterTable()[idx()]))
                idx_$eq(idx() - 1);

            return res;
        }

        public volatile Object next()
        {
            return next();
        }

        private final HashEntry iterTable[];
        private int idx;
        private HashEntry es;

            public 
            {
                iterTable = table();
                idx = class.scala.collection.mutable.HashTable..lastPopulatedIndex(HashTable.this);
                es = iterTable()[idx()];
            }
    }

}
