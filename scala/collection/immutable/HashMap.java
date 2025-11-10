// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashMap.scala

package scala.collection.immutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.mutable.ArrayOps;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.immutable.ParHashMap;
import scala.collection.parallel.immutable.ParHashMap$;
import scala.runtime.*;
import scala.sys.package$;

// Referenced classes of package scala.collection.immutable:
//            AbstractMap, HashMap$, Seq$, Seq, 
//            MapLike, Map, IndexedSeq, ListMap$, 
//            ListMap, List$, TrieIterator, Range$, 
//            Range

public class HashMap extends AbstractMap
    implements Serializable, CustomParallelizable
{
    public static abstract class Merger
    {

        public abstract Tuple2 apply(Tuple2 tuple2, Tuple2 tuple2_1);

        public abstract Merger invert();

        public Merger()
        {
        }
    }

    public static class HashMap1 extends HashMap
    {

        public Object key()
        {
            return key;
        }

        public int hash()
        {
            return hash;
        }

        public Object value()
        {
            return value;
        }

        public Tuple2 kv()
        {
            return kv;
        }

        public void kv_$eq(Tuple2 x$1)
        {
            kv = x$1;
        }

        public int size()
        {
            return 1;
        }

        public Object getKey()
        {
            return key();
        }

        public int getHash()
        {
            return hash();
        }

        public int computeHashFor(Object k)
        {
            return computeHash(k);
        }

        public Option get0(Object key, int hash, int level)
        {
            if(hash != hash()) goto _L2; else goto _L1
_L1:
            Object obj = key();
            if(key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) goto _L2; else goto _L3
_L3:
            new Some(value());
              goto _L4
_L2:
            None$.MODULE$;
_L4:
            return;
        }

        public HashMap updated0(Object key, int hash, int level, Object value, Tuple2 kv, Merger merger)
        {
            if(hash != hash()) goto _L2; else goto _L1
_L1:
            Object obj = key();
            if(key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) goto _L2; else goto _L3
_L3:
            Tuple2 nkv;
            merger != null ? new HashMap1((nkv = merger.apply(kv(), kv))._1(), hash, nkv._2(), nkv) : value() != value ? new HashMap1(key, hash, value, kv) : this;
              goto _L4
_L2:
            HashMap1 that;
            hash == hash() ? new HashMapCollision1(hash, ListMap$.MODULE$.empty().updated(key(), value()).updated(key, value)) : HashMap$.MODULE$.scala$collection$immutable$HashMap$$makeHashTrieMap(hash(), this, hash, that = new HashMap1(key, hash, value, kv), level, 2);
_L4:
            return;
        }

        public HashMap removed0(Object key, int hash, int level)
        {
            if(hash != hash()) goto _L2; else goto _L1
_L1:
            Object obj = key();
            if(key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) goto _L2; else goto _L3
_L3:
            HashMap$.MODULE$.empty();
              goto _L4
_L2:
            this;
_L4:
            return;
        }

        public Iterator iterator()
        {
            return Iterator$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Tuple2[] {
                ensurePair()
            })));
        }

        public void foreach(Function1 f)
        {
            f.apply(ensurePair());
        }

        public Tuple2 ensurePair()
        {
            if(kv() == null) goto _L2; else goto _L1
_L1:
            kv();
              goto _L3
_L2:
            kv_$eq(new Tuple2(key(), value()));
            kv();
_L3:
            return;
        }

        public HashMap merge0(HashMap that, int level, Merger merger)
        {
            return that.updated0(key(), hash(), level, value(), kv(), merger.invert());
        }

        private final Object key;
        private final int hash;
        private final Object value;
        private Tuple2 kv;

        public HashMap1(Object key, int hash, Object value, Tuple2 kv)
        {
            this.key = key;
            this.hash = hash;
            this.value = value;
            this.kv = kv;
            super();
        }
    }

    public static class HashTrieMap extends HashMap
    {

        public int bitmap()
        {
            return bitmap;
        }

        public HashMap[] elems()
        {
            return elems;
        }

        public int size0()
        {
            return size0;
        }

        public int size()
        {
            return size0();
        }

        public Option get0(Object key, int hash, int level)
        {
            int index = hash >>> level & 0x1f;
            int mask = 1 << index;
            int offset;
            return ((Option) (bitmap() != -1 ? (bitmap() & mask) == 0 ? None$.MODULE$ : elems()[offset = Integer.bitCount(bitmap() & mask - 1)].get0(key, hash, level + 5) : elems()[index & 0x1f].get0(key, hash, level + 5)));
        }

        public HashMap updated0(Object key, int hash, int level, Object value, Tuple2 kv, Merger merger)
        {
            int mask;
            int offset;
            int index = hash >>> level & 0x1f;
            mask = 1 << index;
            offset = Integer.bitCount(bitmap() & mask - 1);
            if((bitmap() & mask) == 0) goto _L2; else goto _L1
_L1:
            HashMap sub;
            HashMap subNew;
            sub = elems()[offset];
            subNew = sub.updated0(key, hash, level + 5, value, kv, merger);
            if(subNew != sub) goto _L4; else goto _L3
_L3:
            this;
              goto _L5
_L4:
            HashMap elemsNew[];
            elemsNew = new HashMap[elems().length];
            Array$.MODULE$.copy(elems(), 0, elemsNew, 0, elems().length);
            elemsNew[offset] = subNew;
            new HashTrieMap(bitmap(), elemsNew, size() + (subNew.size() - sub.size()));
              goto _L5
_L2:
            HashMap elemsNew[];
            elemsNew = new HashMap[elems().length + 1];
            Array$.MODULE$.copy(elems(), 0, elemsNew, 0, offset);
            elemsNew[offset] = new HashMap1(key, hash, value, kv);
            Array$.MODULE$.copy(elems(), offset, elemsNew, offset + 1, elems().length - offset);
            new HashTrieMap(bitmap() | mask, elemsNew, size() + 1);
_L5:
            return;
        }

        public HashMap removed0(Object key, int hash, int level)
        {
            int mask;
            int offset;
            int index = hash >>> level & 0x1f;
            mask = 1 << index;
            offset = Integer.bitCount(bitmap() & mask - 1);
            if((bitmap() & mask) == 0) goto _L2; else goto _L1
_L1:
            HashMap sub;
            HashMap subNew;
            sub = elems()[offset];
            subNew = sub.removed0(key, hash, level + 5);
            if(subNew != sub) goto _L4; else goto _L3
_L3:
            this;
              goto _L5
_L4:
            if(!subNew.isEmpty()) goto _L7; else goto _L6
_L6:
            int bitmapNew = bitmap() ^ mask;
            if(bitmapNew == 0) goto _L9; else goto _L8
_L8:
            HashMap elemsNew[];
            int sizeNew;
            elemsNew = new HashMap[elems().length - 1];
            Array$.MODULE$.copy(elems(), 0, elemsNew, 0, offset);
            Array$.MODULE$.copy(elems(), offset + 1, elemsNew, offset, elems().length - offset - 1);
            sizeNew = size() - sub.size();
            elemsNew.length != 1 || (elemsNew[0] instanceof HashTrieMap) ? new HashTrieMap(bitmapNew, elemsNew, sizeNew) : elemsNew[0];
              goto _L5
_L9:
            HashMap$.MODULE$.empty();
              goto _L5
_L7:
            if(elems().length != 1 || (subNew instanceof HashTrieMap)) goto _L11; else goto _L10
_L10:
            subNew;
              goto _L5
_L11:
            HashMap elemsNew[];
            int sizeNew;
            elemsNew = new HashMap[elems().length];
            Array$.MODULE$.copy(elems(), 0, elemsNew, 0, elems().length);
            elemsNew[offset] = subNew;
            sizeNew = size() + (subNew.size() - sub.size());
            new HashTrieMap(bitmap(), elemsNew, sizeNew);
              goto _L5
_L2:
            this;
_L5:
            return;
        }

        public Iterator iterator()
        {
            return new TrieIterator() {

                public final Tuple2 getElem(Object cc)
                {
                    return ((HashMap1)cc).ensurePair();
                }

                public final volatile Object getElem(Object x)
                {
                    return getElem(x);
                }

            }
;
        }

        public void foreach(Function1 f)
        {
            for(int i = 0; i < elems().length; i++)
                elems()[i].foreach(f);

        }

        private int posOf(int n, int bm)
        {
            int left = n;
            int i = -1;
            for(int b = bm; left >= 0; b >>>= 1)
            {
                i++;
                if((b & 1) != 0)
                    left--;
            }

            return i;
        }

        public scala.collection.immutable.Seq split()
        {
            if(size() != 1) goto _L2; else goto _L1
_L1:
            (scala.collection.immutable.Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new HashTrieMap[] {
                this
            })));
              goto _L3
_L2:
            int nodesize = Integer.bitCount(bitmap());
            if(nodesize <= 1) goto _L5; else goto _L4
_L4:
            int bm1;
            int bm2;
            Tuple2 tuple2_1;
            int splitpoint = nodesize / 2;
            int bitsplitpoint = posOf(nodesize / 2, bitmap());
            bm1 = bitmap() & -1 << bitsplitpoint;
            bm2 = bitmap() & -1 >>> 32 - bitsplitpoint;
            tuple2_1 = Predef$.MODULE$.refArrayOps((Object[])elems()).splitAt(splitpoint);
            if(tuple2_1 == null) goto _L7; else goto _L6
_L6:
            HashTrieMap hm1;
            HashTrieMap hm2;
            Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
            HashMap e1[] = (HashMap[])tuple2._1();
            HashMap e2[] = (HashMap[])tuple2._2();
            hm1 = new HashTrieMap(bm1, e1, BoxesRunTime.unboxToInt(Predef$.MODULE$.refArrayOps((Object[])e1).foldLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

                public final int apply(int x$3, HashMap x$4)
                {
                    return x$3 + x$4.size();
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (HashMap)v2));
                }

                public static final long serialVersionUID = 0L;

            }
)));
            hm2 = new HashTrieMap(bm2, e2, BoxesRunTime.unboxToInt(Predef$.MODULE$.refArrayOps((Object[])e2).foldLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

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
)));
            List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new HashTrieMap[] {
                hm1, hm2
            })));
              goto _L3
_L7:
            throw new MatchError(tuple2_1);
_L5:
            elems()[0].split();
_L3:
            return;
        }

        public HashMap merge0(HashMap that, int level, Merger merger)
        {
label0:
            {
                Object obj;
                if(that instanceof HashMap1)
                {
                    HashMap1 hashmap1 = (HashMap1)that;
                    obj = updated0(hashmap1.key(), hashmap1.hash(), level, hashmap1.value(), hashmap1.kv(), merger);
                } else
                if(that instanceof HashTrieMap)
                {
                    HashTrieMap hashtriemap = (HashTrieMap)that;
                    HashMap thiselems[] = elems();
                    HashMap thatelems[] = hashtriemap.elems();
                    int thisbm = bitmap();
                    int thatbm = hashtriemap.bitmap();
                    int subcount = Integer.bitCount(thisbm | thatbm);
                    HashMap merged[] = new HashMap[subcount];
                    int i = 0;
                    int thisi = 0;
                    int thati = 0;
                    int totalelems = 0;
                    for(; i < subcount; i++)
                    {
                        int thislsb = thisbm ^ thisbm & thisbm - 1;
                        int thatlsb = thatbm ^ thatbm & thatbm - 1;
                        if(thislsb == thatlsb)
                        {
                            HashMap m = thiselems[thisi].merge0(thatelems[thati], level + 5, merger);
                            totalelems += m.size();
                            merged[i] = m;
                            thisbm &= ~thislsb;
                            thatbm &= ~thatlsb;
                            thati++;
                            thisi++;
                            continue;
                        }
                        if(HashMap$.MODULE$.unsignedCompare(thislsb - 1, thatlsb - 1))
                        {
                            HashMap m = thiselems[thisi];
                            totalelems += m.size();
                            merged[i] = m;
                            thisbm &= ~thislsb;
                            thisi++;
                        } else
                        {
                            HashMap m = thatelems[thati];
                            totalelems += m.size();
                            merged[i] = m;
                            thatbm &= ~thatlsb;
                            thati++;
                        }
                    }

                    obj = new HashTrieMap(bitmap() | hashtriemap.bitmap(), merged, totalelems);
                } else
                if(that instanceof HashMapCollision1)
                {
                    obj = that.merge0(this, level, merger.invert());
                } else
                {
                    if(!(that instanceof HashMap))
                        break label0;
                    obj = this;
                }
                return ((HashMap) (obj));
            }
            throw package$.MODULE$.error("section supposed to be unreachable.");
        }

        private final int bitmap;
        private final HashMap elems[];
        private final int size0;

        public HashTrieMap(int bitmap, HashMap elems[], int size0)
        {
            this.bitmap = bitmap;
            this.elems = elems;
            this.size0 = size0;
            super();
        }
    }

    public static class EmptyHashMap. extends HashMap
    {

        private Object readResolve()
        {
            return MODULE$;
        }

        public static final EmptyHashMap. MODULE$ = this;

        static 
        {
            new EmptyHashMap.();
        }

        public EmptyHashMap.()
        {
        }
    }

    public static class HashMapCollision1 extends HashMap
    {

        public int hash()
        {
            return hash;
        }

        public ListMap kvs()
        {
            return kvs;
        }

        public int size()
        {
            return kvs().size();
        }

        public Option get0(Object key, int hash, int level)
        {
            return ((Option) (hash != hash() ? None$.MODULE$ : kvs().get(key)));
        }

        public HashMap updated0(Object key, int hash, int level, Object value, Tuple2 kv, Merger merger)
        {
            HashMap1 that;
            return ((HashMap) (hash != hash() ? HashMap$.MODULE$.scala$collection$immutable$HashMap$$makeHashTrieMap(hash(), this, hash, that = new HashMap1(key, hash, value, kv), level, size() + 1) : merger == null || !kvs().contains(key) ? new HashMapCollision1(hash, kvs().updated(key, value)) : new HashMapCollision1(hash, kvs().$plus(merger.apply(new Tuple2(key, kvs().apply(key)), kv)))));
        }

        public HashMap removed0(Object key, int hash, int level)
        {
            ListMap kvs1;
            Tuple2 kv;
            return ((HashMap) (hash != hash() ? this : (kvs1 = kvs().$minus(key)).isEmpty() ? HashMap$.MODULE$.empty() : kvs1.tail().isEmpty() ? new HashMap1((kv = (Tuple2)kvs1.head())._1(), hash, kv._2(), kv) : new HashMapCollision1(hash, kvs1)));
        }

        public Iterator iterator()
        {
            return kvs().iterator();
        }

        public void foreach(Function1 f)
        {
            kvs().foreach(f);
        }

        public scala.collection.immutable.Seq split()
        {
            Tuple2 tuple2_1 = kvs().splitAt(kvs().size() / 2);
            if(tuple2_1 != null)
            {
                Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                ListMap x = (ListMap)tuple2._1();
                ListMap y = (ListMap)tuple2._2();
                return List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new HashMapCollision1[] {
                    newhm$1(x), newhm$1(y)
                })));
            } else
            {
                throw new MatchError(tuple2_1);
            }
        }

        public HashMap merge0(HashMap that, int level, Merger merger)
        {
            ObjectRef m = new ObjectRef(that);
            kvs().foreach(new Serializable(level, merger, m) {

                public final void apply(Tuple2 p)
                {
                    m$1.elem = ((HashMap)m$1.elem).updated0(p._1(), $outer.hash(), level$1, p._2(), p, merger$1);
                }

                public final volatile Object apply(Object v1)
                {
                    apply((Tuple2)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final HashMapCollision1 $outer;
                private final int level$1;
                private final Merger merger$1;
                private final ObjectRef m$1;

                public 
                {
                    if(HashMapCollision1.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = HashMapCollision1.this;
                        this.level$1 = level$1;
                        this.merger$1 = merger$1;
                        this.m$1 = m$1;
                        super();
                        return;
                    }
                }
            }
);
            return (HashMap)m.elem;
        }

        private final HashMapCollision1 newhm$1(ListMap lm)
        {
            return new HashMapCollision1(hash(), lm);
        }

        private final int hash;
        private final ListMap kvs;

        public HashMapCollision1(int hash, ListMap kvs)
        {
            this.hash = hash;
            this.kvs = kvs;
            super();
        }
    }

    public static class SerializationProxy
        implements Serializable
    {

        public HashMap scala$collection$immutable$HashMap$SerializationProxy$$orig()
        {
            return scala$collection$immutable$HashMap$SerializationProxy$$orig;
        }

        public void scala$collection$immutable$HashMap$SerializationProxy$$orig_$eq(HashMap x$1)
        {
            scala$collection$immutable$HashMap$SerializationProxy$$orig = x$1;
        }

        private void writeObject(ObjectOutputStream out)
        {
            int s = scala$collection$immutable$HashMap$SerializationProxy$$orig().size();
            out.writeInt(s);
            scala$collection$immutable$HashMap$SerializationProxy$$orig().withFilter(new Serializable() {

                public final boolean apply(Tuple2 check$ifrefutable$1)
                {
                    boolean flag;
                    if(check$ifrefutable$1 != null)
                        flag = true;
                    else
                        flag = false;
                    return flag;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;

            }
).foreach(new Serializable(out) {

                public final void apply(Tuple2 x$7)
                {
                    if(x$7 != null)
                    {
                        out$1.writeObject(x$7._1());
                        out$1.writeObject(x$7._2());
                        return;
                    } else
                    {
                        throw new MatchError(x$7);
                    }
                }

                public final volatile Object apply(Object v1)
                {
                    apply((Tuple2)v1);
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
            HashMap$ hashmap$ = HashMap$.MODULE$;
            scala$collection$immutable$HashMap$SerializationProxy$$orig_$eq(EmptyHashMap..MODULE.);
            int s = in.readInt();
            Predef$ predef$ = Predef$.MODULE$;
            Range$ range$ = Range$.MODULE$;
            Serializable serializable;
            Range range;
            Range range1 = new Range(0, s, 1);
            serializable = new Serializable(in) {

                public final void apply(int i)
                {
                    apply$mcVI$sp(i);
                }

                public void apply$mcVI$sp(int i)
                {
                    Object key = in$1.readObject();
                    Object value = in$1.readObject();
                    $outer.eq($outer.orig().updated(key, value));
                }

                public final volatile Object apply(Object v1)
                {
                    apply(BoxesRunTime.unboxToInt(v1));
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                public final SerializationProxy $outer;
                public final ObjectInputStream in$1;

                public 
                {
                    if(SerializationProxy.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = SerializationProxy.this;
                        this.in$1 = in$1;
                        super();
                        return;
                    }
                }
            }
;
            range = range1;
            if(range1.validateRangeBoundaries(serializable))
            {
                int i1 = range.start();
                int terminal1 = range.terminalElement();
                int step1 = range.step();
                for(; i1 != terminal1; i1 += step1)
                {
                    Object key1 = in.readObject();
                    Object value1 = in.readObject();
                    scala$collection$immutable$HashMap$SerializationProxy$$orig_$eq(scala$collection$immutable$HashMap$SerializationProxy$$orig().updated(key1, value1));
                }

            }
        }

        private Object readResolve()
        {
            return scala$collection$immutable$HashMap$SerializationProxy$$orig();
        }

        public static final long serialVersionUID = 2L;
        private transient HashMap scala$collection$immutable$HashMap$SerializationProxy$$orig;

        public SerializationProxy(HashMap orig)
        {
            scala$collection$immutable$HashMap$SerializationProxy$$orig = orig;
            super();
        }
    }


    public static String bitString$default$2()
    {
        return HashMap$.MODULE$.bitString$default$2();
    }

    public static int highestOneBit(int i)
    {
        return HashMap$.MODULE$.highestOneBit(i);
    }

    public static String bitString(int i, String s)
    {
        return HashMap$.MODULE$.bitString(i, s);
    }

    public static IndexedSeq bits(int i)
    {
        return HashMap$.MODULE$.bits(i);
    }

    public static int complement(int i)
    {
        return HashMap$.MODULE$.complement(i);
    }

    public static boolean shorter(int i, int j)
    {
        return HashMap$.MODULE$.shorter(i, j);
    }

    public static boolean unsignedCompare(int i, int j)
    {
        return HashMap$.MODULE$.unsignedCompare(i, j);
    }

    public static boolean hasMatch(int i, int j, int k)
    {
        return HashMap$.MODULE$.hasMatch(i, j, k);
    }

    public static int mask(int i, int j)
    {
        return HashMap$.MODULE$.mask(i, j);
    }

    public static boolean zero(int i, int j)
    {
        return HashMap$.MODULE$.zero(i, j);
    }

    public static CanBuildFrom canBuildFrom()
    {
        return HashMap$.MODULE$.canBuildFrom();
    }

    public Combiner parCombiner()
    {
        return scala.collection.CustomParallelizable.class.parCombiner(this);
    }

    public int size()
    {
        return 0;
    }

    public HashMap empty()
    {
        return HashMap$.MODULE$.empty();
    }

    public Iterator iterator()
    {
        return Iterator$.MODULE$.empty();
    }

    public void foreach(Function1 function1)
    {
    }

    public Option get(Object key)
    {
        return get0(key, computeHash(key), 0);
    }

    public HashMap updated(Object key, Object value)
    {
        return updated0(key, computeHash(key), 0, value, null, null);
    }

    public HashMap $plus(Tuple2 kv)
    {
        return updated0(kv._1(), computeHash(kv._1()), 0, kv._2(), kv, null);
    }

    public HashMap $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
    {
        return (HashMap)$plus(elem1).$plus(elem2).$plus$plus(elems, HashMap$.MODULE$.canBuildFrom());
    }

    public HashMap $minus(Object key)
    {
        return removed0(key, computeHash(key), 0);
    }

    public int elemHashCode(Object key)
    {
        return ScalaRunTime$.MODULE$.hash(key);
    }

    public final int improve(int hcode)
    {
        int h = hcode + ~(hcode << 9);
        h ^= h >>> 14;
        h += h << 4;
        return h ^ h >>> 10;
    }

    public int computeHash(Object key)
    {
        return improve(elemHashCode(key));
    }

    public Option get0(Object key, int hash, int level)
    {
        return None$.MODULE$;
    }

    public HashMap updated0(Object key, int hash, int level, Object value, Tuple2 kv, Merger merger)
    {
        return new HashMap1(key, hash, value, kv);
    }

    public HashMap removed0(Object key, int hash, int level)
    {
        return this;
    }

    public Object writeReplace()
    {
        return new SerializationProxy(this);
    }

    public scala.collection.immutable.Seq split()
    {
        return (scala.collection.immutable.Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new HashMap[] {
            this
        })));
    }

    /**
     * @deprecated Method merge is deprecated
     */

    public HashMap merge(HashMap that, Function2 mergef)
    {
        return merge0(that, 0, HashMap$.MODULE$.scala$collection$immutable$HashMap$$liftMerger(mergef));
    }

    public Null$ merge$default$2()
    {
        return null;
    }

    public HashMap merged(HashMap that, Function2 mergef)
    {
        return merge0(that, 0, HashMap$.MODULE$.scala$collection$immutable$HashMap$$liftMerger(mergef));
    }

    public HashMap merge0(HashMap that, int level, Merger merger)
    {
        return that;
    }

    public ParHashMap par()
    {
        return ParHashMap$.MODULE$.fromTrie(this);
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

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile Object filterNot(Function1 p)
    {
        return filterNot(p);
    }

    public volatile GenIterable values()
    {
        return values();
    }

    public volatile GenIterable keys()
    {
        return keys();
    }

    public volatile GenSet keySet()
    {
        return keySet();
    }

    public volatile Set keySet()
    {
        return keySet();
    }

    public volatile GenMap mapValues(Function1 f)
    {
        return mapValues(f);
    }

    public volatile Map mapValues(Function1 f)
    {
        return mapValues(f);
    }

    public volatile GenMap filterKeys(Function1 p)
    {
        return filterKeys(p);
    }

    public volatile Map filterKeys(Function1 p)
    {
        return filterKeys(p);
    }

    public volatile Map $plus$plus(GenTraversableOnce xs)
    {
        return $plus$plus(xs);
    }

    public volatile TraversableOnce seq()
    {
        return seq();
    }

    public volatile Map seq()
    {
        return seq();
    }

    public volatile Parallel par()
    {
        return par();
    }

    public volatile Object $minus(Object key)
    {
        return $minus(key);
    }

    public volatile Subtractable $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Map $minus(Object key)
    {
        return $minus(key);
    }

    public volatile Map $plus(Tuple2 kv1, Tuple2 kv2, Seq kvs)
    {
        return $plus(kv1, kv2, kvs);
    }

    public volatile scala.collection.immutable.Map $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
    {
        return $plus(elem1, elem2, elems);
    }

    public volatile GenMap $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile Map $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile scala.collection.immutable.Map $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile GenMap updated(Object key, Object value)
    {
        return updated(key, value);
    }

    public volatile Map updated(Object key, Object value)
    {
        return updated(key, value);
    }

    public volatile scala.collection.immutable.Map updated(Object key, Object value)
    {
        return updated(key, value);
    }

    public volatile Map empty()
    {
        return empty();
    }

    public volatile scala.collection.immutable.Map empty()
    {
        return empty();
    }

    public HashMap()
    {
        scala.collection.CustomParallelizable.class.$init$(this);
    }

    public static final long serialVersionUID = 2L;

    // Unreferenced inner class scala/collection/immutable/HashMap$$anon$2

/* anonymous class */
    public static class .anon._cls2 extends Merger
    {

        public Tuple2 apply(Tuple2 kv1, Tuple2 kv2)
        {
            return (Tuple2)mergef$1.apply(kv1, kv2);
        }

        public Merger invert()
        {
            return invert;
        }

        private final Merger invert = new Merger() {

            public Tuple2 apply(Tuple2 kv1, Tuple2 kv2)
            {
    public static class .anon._cls2 extends Merger
    {

        public Tuple2 apply(Tuple2 kv1, Tuple2 kv2)
        {
            return (Tuple2)mergef$1.apply(kv1, kv2);
        }

        public Merger invert()
        {
            return invert;
        }

        private final Merger invert = new Merger()                 return (Tuple2)$outer._fld1.apply(kv2, kv1);
            }

            public Merger invert()
            {
                return $outer;
            }

            private final .anon._cls2 $outer;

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
;
        public final Function2 mergef$1;

            public 
            {
                this.mergef$1 = mergef$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/immutable/HashMap$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Tuple2 apply(Tuple2 a, Tuple2 b)
        {
            return a;
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((Tuple2)v1, (Tuple2)v2);
        }

        public static final long serialVersionUID = 0L;

    }

}
