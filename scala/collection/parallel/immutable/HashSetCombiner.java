// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParHashSet.scala

package scala.collection.parallel.immutable;

import scala.*;
import scala.collection.Seq;
import scala.collection.generic.Growable;
import scala.collection.immutable.*;
import scala.collection.mutable.*;
import scala.collection.parallel.*;
import scala.reflect.ClassTag$;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel.immutable:
//            HashSetCombiner$, ParHashSet

public abstract class HashSetCombiner extends BucketCombiner
{
    public class CreateTrie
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

        public void merge(Object that)
        {
            scala.collection.parallel.Task.class.merge(this, that);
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

        public void result()
        {
        }

        public void result_$eq(BoxedUnit x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            int i = offset;
            for(int until = offset + howmany; i < until; i++)
                root[i] = createTrie(bucks[i]);

        }

        private HashSet createTrie(scala.collection.mutable.UnrolledBuffer.Unrolled elems)
        {
            HashSet trie = new HashSet();
            scala.collection.mutable.UnrolledBuffer.Unrolled unrolled = elems;
            int i = 0;
            for(; unrolled != null; unrolled = unrolled.next())
            {
                Object chunkarr[] = (Object[])unrolled.array();
                for(int chunksz = unrolled.size(); i < chunksz; i++)
                {
                    Object v = chunkarr[i];
                    int hc = trie.computeHash(v);
                    trie = trie.updated0(v, hc, HashSetCombiner$.MODULE$.rootbits());
                }

                i = 0;
            }

            return trie;
        }

        public List split()
        {
            int fp = howmany / 2;
            return List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new CreateTrie[] {
                scala$collection$parallel$immutable$HashSetCombiner$CreateTrie$$$outer(). new CreateTrie(bucks, root, offset, fp), scala$collection$parallel$immutable$HashSetCombiner$CreateTrie$$$outer(). new CreateTrie(bucks, root, offset + fp, howmany - fp)
            })));
        }

        public boolean shouldSplitFurther()
        {
            return howmany > package$.MODULE$.thresholdFromSize(root.length, scala$collection$parallel$immutable$HashSetCombiner$CreateTrie$$$outer().combinerTaskSupport().parallelismLevel());
        }

        public HashSetCombiner scala$collection$parallel$immutable$HashSetCombiner$CreateTrie$$$outer()
        {
            return $outer;
        }

        public volatile Seq split()
        {
            return split();
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((BoxedUnit)x$1);
        }

        public volatile Object result()
        {
            result();
            return BoxedUnit.UNIT;
        }

        private final scala.collection.mutable.UnrolledBuffer.Unrolled bucks[];
        private final HashSet root[];
        private final int offset;
        private final int howmany;
        private BoxedUnit result;
        public final HashSetCombiner $outer;
        private volatile Throwable throwable;

        public CreateTrie(scala.collection.mutable.UnrolledBuffer.Unrolled bucks[], HashSet root[], int offset, int howmany)
        {
            this.bucks = bucks;
            this.root = root;
            this.offset = offset;
            this.howmany = howmany;
            if(HashSetCombiner.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = HashSetCombiner.this;
                super();
                scala.collection.parallel.Task.class.$init$(this);
                result = BoxedUnit.UNIT;
                return;
            }
        }
    }


    public static HashSetCombiner apply()
    {
        return HashSetCombiner$.MODULE$.apply();
    }

    public HashSet emptyTrie()
    {
        return emptyTrie;
    }

    public HashSetCombiner $plus$eq(Object elem)
    {
        sz_$eq(sz() + 1);
        int hc = emptyTrie().computeHash(elem);
        int pos = hc & 0x1f;
        if(buckets()[pos] == null)
            buckets()[pos] = new UnrolledBuffer(ClassTag$.MODULE$.Any());
        buckets()[pos].$plus$eq(elem);
        return this;
    }

    public ParHashSet result()
    {
        scala.collection.mutable.UnrolledBuffer.Unrolled bucks[] = (scala.collection.mutable.UnrolledBuffer.Unrolled[])Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])buckets()).filter(new Serializable() {

            public final boolean apply(UnrolledBuffer x$3)
            {
                return x$3 != null;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((UnrolledBuffer)v1));
            }

            public static final long serialVersionUID = 0L;

        }
)).map(new Serializable() {

            public final scala.collection.mutable.UnrolledBuffer.Unrolled apply(UnrolledBuffer x$4)
            {
                return x$4.headPtr();
            }

            public final volatile Object apply(Object v1)
            {
                return apply((UnrolledBuffer)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply(scala/collection/mutable/UnrolledBuffer$Unrolled)));
        HashSet root[] = new HashSet[bucks.length];
        combinerTaskSupport().executeAndWaitResult(new CreateTrie(bucks, root, 0, bucks.length));
        int bitmap = 0;
        for(int i = 0; i < HashSetCombiner$.MODULE$.rootsize(); i++)
            if(buckets()[i] != null)
                bitmap |= 1 << i;

        int sz = BoxesRunTime.unboxToInt(Predef$.MODULE$.refArrayOps((Object[])root).foldLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

            public final int apply(int x$5, HashSet x$6)
            {
                return x$5 + x$6.size();
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (HashSet)v2));
            }

            public static final long serialVersionUID = 0L;

        }
));
        scala.collection.immutable.HashSet.HashTrieSet trie;
        return sz != 0 ? sz != 1 ? new ParHashSet(trie = new scala.collection.immutable.HashSet.HashTrieSet(bitmap, root, sz)) : new ParHashSet(root[0]) : new ParHashSet();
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

    public HashSetCombiner()
    {
        super(HashSetCombiner$.MODULE$.rootsize());
        emptyTrie = HashSet$.MODULE$.empty();
    }

    private final HashSet emptyTrie;

    // Unreferenced inner class scala/collection/parallel/immutable/HashSetCombiner$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends HashSetCombiner
    {

    }

}
