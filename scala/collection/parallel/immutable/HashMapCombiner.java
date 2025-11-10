// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParHashMap.scala

package scala.collection.parallel.immutable;

import scala.*;
import scala.collection.Seq;
import scala.collection.TraversableLike;
import scala.collection.generic.Growable;
import scala.collection.immutable.*;
import scala.collection.mutable.*;
import scala.collection.parallel.*;
import scala.reflect.ClassTag$;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel.immutable:
//            HashMapCombiner$, ParHashMap

public abstract class HashMapCombiner extends BucketCombiner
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

            result();
            result_$eq(BoxedUnit.UNIT);
        }

        private HashMap createTrie(scala.collection.mutable.UnrolledBuffer.Unrolled elems)
        {
            HashMap trie = new HashMap();
            scala.collection.mutable.UnrolledBuffer.Unrolled unrolled = elems;
            int i = 0;
            for(; unrolled != null; unrolled = unrolled.next())
            {
                Tuple2 chunkarr[] = (Tuple2[])unrolled.array();
                for(int chunksz = unrolled.size(); i < chunksz; i++)
                {
                    Tuple2 kv = chunkarr[i];
                    int hc = trie.computeHash(kv._1());
                    trie = trie.updated0(kv._1(), hc, HashMapCombiner$.MODULE$.rootbits(), kv._2(), kv, null);
                }

                i = 0;
            }

            return trie;
        }

        public List split()
        {
            int fp = howmany / 2;
            return List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new CreateTrie[] {
                scala$collection$parallel$immutable$HashMapCombiner$CreateTrie$$$outer(). new CreateTrie(bucks, root, offset, fp), scala$collection$parallel$immutable$HashMapCombiner$CreateTrie$$$outer(). new CreateTrie(bucks, root, offset + fp, howmany - fp)
            })));
        }

        public boolean shouldSplitFurther()
        {
            return howmany > package$.MODULE$.thresholdFromSize(root.length, scala$collection$parallel$immutable$HashMapCombiner$CreateTrie$$$outer().combinerTaskSupport().parallelismLevel());
        }

        public HashMapCombiner scala$collection$parallel$immutable$HashMapCombiner$CreateTrie$$$outer()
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
        private final HashMap root[];
        private final int offset;
        private final int howmany;
        private volatile BoxedUnit result;
        public final HashMapCombiner $outer;
        private volatile Throwable throwable;

        public CreateTrie(scala.collection.mutable.UnrolledBuffer.Unrolled bucks[], HashMap root[], int offset, int howmany)
        {
            this.bucks = bucks;
            this.root = root;
            this.offset = offset;
            this.howmany = howmany;
            if(HashMapCombiner.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = HashMapCombiner.this;
                super();
                scala.collection.parallel.Task.class.$init$(this);
                result = BoxedUnit.UNIT;
                return;
            }
        }
    }

    public class CreateGroupedTrie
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
                root[i] = createGroupedTrie(bucks[i]);

            result();
            result_$eq(BoxedUnit.UNIT);
        }

        private HashMap createGroupedTrie(scala.collection.mutable.UnrolledBuffer.Unrolled elems)
        {
            int i;
            scala.collection.mutable.UnrolledBuffer.Unrolled unrolled;
            HashMap trie;
            trie = new HashMap();
            unrolled = elems;
            i = 0;
_L6:
            int chunksz;
            Tuple2 chunkarr[];
            if(unrolled == null)
                break; /* Loop/switch isn't completed */
            chunkarr = (Tuple2[])unrolled.array();
            chunksz = unrolled.size();
_L4:
            int hc;
            Combiner combiner;
            Tuple2 kv;
            Option option;
            if(i >= chunksz)
                break MISSING_BLOCK_LABEL_205;
            kv = chunkarr[i];
            hc = trie.computeHash(kv._1());
            option = trie.get0(kv._1(), hc, HashMapCombiner$.MODULE$.rootbits());
            if(option instanceof Some)
            {
                Some some = (Some)option;
                combiner = (Combiner)some.x();
                break MISSING_BLOCK_LABEL_173;
            }
            None$.MODULE$;
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_123;
            JVM INSTR pop ;
            if(option != null)
                break; /* Loop/switch isn't completed */
            break MISSING_BLOCK_LABEL_131;
            option;
            equals();
            JVM INSTR ifeq 195;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_131;
_L2:
            break; /* Loop/switch isn't completed */
            Combiner cmb = (Combiner)cbf.apply();
            trie = trie.updated0(kv._1(), hc, HashMapCombiner$.MODULE$.rootbits(), cmb, null, null);
            combiner = cmb;
            combiner.$plus$eq(kv._2());
            i++;
            if(true) goto _L4; else goto _L3
_L3:
            throw new MatchError(option);
            i = 0;
            unrolled = unrolled.next();
            if(true) goto _L6; else goto _L5
_L5:
            return evaluateCombiners(trie);
        }

        private HashMap evaluateCombiners(HashMap trie)
        {
            Object obj;
            if(trie instanceof scala.collection.immutable.HashMap.HashMap1)
            {
                scala.collection.immutable.HashMap.HashMap1 hashmap1 = (scala.collection.immutable.HashMap.HashMap1)trie;
                Object evaledvalue = ((Builder)hashmap1.value()).result();
                obj = new scala.collection.immutable.HashMap.HashMap1(hashmap1.key(), hashmap1.hash(), evaledvalue, null);
            } else
            if(trie instanceof scala.collection.immutable.HashMap.HashMapCollision1)
            {
                scala.collection.immutable.HashMap.HashMapCollision1 hashmapcollision1 = (scala.collection.immutable.HashMap.HashMapCollision1)trie;
                ListMap evaledkvs = (ListMap)hashmapcollision1.kvs().map(new Serializable() {

                    public final Tuple2 apply(Tuple2 p)
                    {
                        return new Tuple2(p._1(), ((Builder)p._2()).result());
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((Tuple2)v1);
                    }

                    public static final long serialVersionUID = 0L;

                }
, ListMap$.MODULE$.canBuildFrom());
                obj = new scala.collection.immutable.HashMap.HashMapCollision1(hashmapcollision1.hash(), evaledkvs);
            } else
            if(trie instanceof scala.collection.immutable.HashMap.HashTrieMap)
            {
                scala.collection.immutable.HashMap.HashTrieMap hashtriemap = (scala.collection.immutable.HashMap.HashTrieMap)trie;
                for(int i = 0; i < hashtriemap.elems().length; i++)
                    hashtriemap.elems()[i] = evaluateCombiners(hashtriemap.elems()[i]);

                obj = hashtriemap;
            } else
            {
                obj = trie;
            }
            return ((HashMap) (obj));
        }

        public List split()
        {
            int fp = howmany / 2;
            return List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new CreateGroupedTrie[] {
                scala$collection$parallel$immutable$HashMapCombiner$CreateGroupedTrie$$$outer(). new CreateGroupedTrie(cbf, bucks, root, offset, fp), scala$collection$parallel$immutable$HashMapCombiner$CreateGroupedTrie$$$outer(). new CreateGroupedTrie(cbf, bucks, root, offset + fp, howmany - fp)
            })));
        }

        public boolean shouldSplitFurther()
        {
            return howmany > package$.MODULE$.thresholdFromSize(root.length, scala$collection$parallel$immutable$HashMapCombiner$CreateGroupedTrie$$$outer().combinerTaskSupport().parallelismLevel());
        }

        public HashMapCombiner scala$collection$parallel$immutable$HashMapCombiner$CreateGroupedTrie$$$outer()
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

        private final Function0 cbf;
        private final scala.collection.mutable.UnrolledBuffer.Unrolled bucks[];
        private final HashMap root[];
        private final int offset;
        private final int howmany;
        private volatile BoxedUnit result;
        public final HashMapCombiner $outer;
        private volatile Throwable throwable;

        public CreateGroupedTrie(Function0 cbf, scala.collection.mutable.UnrolledBuffer.Unrolled bucks[], HashMap root[], int offset, int howmany)
        {
            this.cbf = cbf;
            this.bucks = bucks;
            this.root = root;
            this.offset = offset;
            this.howmany = howmany;
            if(HashMapCombiner.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = HashMapCombiner.this;
                super();
                scala.collection.parallel.Task.class.$init$(this);
                result = BoxedUnit.UNIT;
                return;
            }
        }
    }


    public static HashMapCombiner apply()
    {
        return HashMapCombiner$.MODULE$.apply();
    }

    public HashMap emptyTrie()
    {
        return emptyTrie;
    }

    public HashMapCombiner $plus$eq(Tuple2 elem)
    {
        sz_$eq(sz() + 1);
        int hc = emptyTrie().computeHash(elem._1());
        int pos = hc & 0x1f;
        if(buckets()[pos] == null)
            buckets()[pos] = new UnrolledBuffer(ClassTag$.MODULE$.apply(scala/Tuple2));
        buckets()[pos].$plus$eq(elem);
        return this;
    }

    public ParHashMap result()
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
        HashMap root[] = new HashMap[bucks.length];
        combinerTaskSupport().executeAndWaitResult(new CreateTrie(bucks, root, 0, bucks.length));
        int bitmap = 0;
        for(int i = 0; i < HashMapCombiner$.MODULE$.rootsize(); i++)
            if(buckets()[i] != null)
                bitmap |= 1 << i;

        int sz = BoxesRunTime.unboxToInt(Predef$.MODULE$.refArrayOps((Object[])root).foldLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

            public final int apply(int x$5, HashMap x$6)
            {
                return x$5 + x$6.size();
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (HashMap)v2));
            }

            public static final long serialVersionUID = 0L;

        }
));
        scala.collection.immutable.HashMap.HashTrieMap trie;
        return sz != 0 ? sz != 1 ? new ParHashMap(trie = new scala.collection.immutable.HashMap.HashTrieMap(bitmap, root, sz)) : new ParHashMap(root[0]) : new ParHashMap();
    }

    public ParHashMap groupByKey(Function0 cbf)
    {
        scala.collection.mutable.UnrolledBuffer.Unrolled bucks[] = (scala.collection.mutable.UnrolledBuffer.Unrolled[])Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])buckets()).filter(new Serializable() {

            public final boolean apply(UnrolledBuffer x$7)
            {
                return x$7 != null;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((UnrolledBuffer)v1));
            }

            public static final long serialVersionUID = 0L;

        }
)).map(new Serializable() {

            public final scala.collection.mutable.UnrolledBuffer.Unrolled apply(UnrolledBuffer x$8)
            {
                return x$8.headPtr();
            }

            public final volatile Object apply(Object v1)
            {
                return apply((UnrolledBuffer)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply(scala/collection/mutable/UnrolledBuffer$Unrolled)));
        HashMap root[] = new HashMap[bucks.length];
        combinerTaskSupport().executeAndWaitResult(new CreateGroupedTrie(cbf, bucks, root, 0, bucks.length));
        int bitmap = 0;
        for(int i = 0; i < HashMapCombiner$.MODULE$.rootsize(); i++)
            if(buckets()[i] != null)
                bitmap |= 1 << i;

        int sz = BoxesRunTime.unboxToInt(Predef$.MODULE$.refArrayOps((Object[])root).foldLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

            public final int apply(int x$9, HashMap x$10)
            {
                return x$9 + x$10.size();
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (HashMap)v2));
            }

            public static final long serialVersionUID = 0L;

        }
));
        scala.collection.immutable.HashMap.HashTrieMap trie;
        return sz != 0 ? sz != 1 ? new ParHashMap(trie = new scala.collection.immutable.HashMap.HashTrieMap(bitmap, root, sz)) : new ParHashMap(root[0]) : new ParHashMap();
    }

    public String toString()
    {
        return (new StringBuilder()).append("HashTrieCombiner(sz: ").append(BoxesRunTime.boxToInteger(size())).append(")").toString();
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

    public HashMapCombiner()
    {
        super(HashMapCombiner$.MODULE$.rootsize());
        emptyTrie = HashMap$.MODULE$.empty();
    }

    private final HashMap emptyTrie;

    // Unreferenced inner class scala/collection/parallel/immutable/HashMapCombiner$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends HashMapCombiner
    {

    }

}
