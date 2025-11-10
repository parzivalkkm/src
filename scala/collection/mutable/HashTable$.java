// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashTable.scala

package scala.collection.mutable;

import scala.collection.AbstractIterator;

// Referenced classes of package scala.collection.mutable:
//            HashTable, HashEntry

public final class HashTable$
{

    public final int defaultLoadFactor()
    {
        return 750;
    }

    public final int loadFactorDenum()
    {
        return 1000;
    }

    public final int newThreshold(int _loadFactor, int size)
    {
        return (int)(((long)size * (long)_loadFactor) / (long)loadFactorDenum());
    }

    public final int sizeForThreshold(int _loadFactor, int thr)
    {
        return (int)(((long)thr * (long)loadFactorDenum()) / (long)_loadFactor);
    }

    public final int capacity(int expectedSize)
    {
        return expectedSize != 0 ? powerOfTwo(expectedSize) : 1;
    }

    public int powerOfTwo(int target)
    {
        int c = target - 1;
        c |= c >>> 1;
        c |= c >>> 2;
        c |= c >>> 4;
        c |= c >>> 8;
        return (c | c >>> 16) + 1;
    }

    private HashTable$()
    {
    }

    public static final HashTable$ MODULE$ = this;

    static 
    {
        new HashTable$();
    }

    // Unreferenced inner class scala/collection/mutable/HashTable$$anon$1

/* anonymous class */
    public class anon._cls1 extends AbstractIterator
    {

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
                iterTable = $outer.table();
                idx = HashTable.class.scala$collection$mutable$HashTable$$lastPopulatedIndex($outer);
                es = iterTable()[idx()];
            }
    }

}
