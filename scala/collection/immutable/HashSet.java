// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashSet.scala

package scala.collection.immutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.Array$;
import scala.Function1;
import scala.LowPriorityImplicits;
import scala.Predef$;
import scala.Serializable;
import scala.collection.AbstractSet;
import scala.collection.CustomParallelizable;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenSetLike;
import scala.collection.GenTraversable;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.Iterator;
import scala.collection.Iterator$;
import scala.collection.Parallel;
import scala.collection.Seq;
import scala.collection.Set;
import scala.collection.SetLike;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.Subtractable;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.immutable.ParHashSet;
import scala.collection.parallel.immutable.ParHashSet$;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;
import scala.sys.package$;

// Referenced classes of package scala.collection.immutable:
//            Set, HashSet$, Traversable, Iterable, 
//            ListSet$, ListSet, TrieIterator, Range$, 
//            Range

public class HashSet extends AbstractSet
    implements scala.collection.immutable.Set, CustomParallelizable, Serializable
{
    public static class HashSet1 extends HashSet
    {

        public Object key()
        {
            return key;
        }

        public int hash()
        {
            return hash;
        }

        public int size()
        {
            return 1;
        }

        public boolean get0(Object key, int hash, int level)
        {
            if(hash != hash()) goto _L2; else goto _L1
_L1:
            Object obj = key();
            if(key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public HashSet updated0(Object key, int hash, int level)
        {
            if(hash != hash()) goto _L2; else goto _L1
_L1:
            Object obj = key();
            if(key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) goto _L2; else goto _L3
_L3:
            this;
              goto _L4
_L2:
            hash == hash() ? new HashSetCollision1(hash, ListSet$.MODULE$.empty().$plus(key()).$plus(key)) : HashSet$.MODULE$.scala$collection$immutable$HashSet$$makeHashTrieSet(hash(), this, hash, new HashSet1(key, hash), level);
_L4:
            return;
        }

        public HashSet removed0(Object key, int hash, int level)
        {
            if(hash != hash()) goto _L2; else goto _L1
_L1:
            Object obj = key();
            if(key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) goto _L2; else goto _L3
_L3:
            HashSet$.MODULE$.empty();
              goto _L4
_L2:
            this;
_L4:
            return;
        }

        public Iterator iterator()
        {
            return Iterator$.MODULE$.apply(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                key()
            }))));
        }

        public void foreach(Function1 f)
        {
            f.apply(key());
        }

        private final Object key;
        private final int hash;

        public HashSet1(Object key, int hash)
        {
            this.key = key;
            this.hash = hash;
            super();
        }
    }

    public static class HashTrieSet extends HashSet
    {

        private int bitmap()
        {
            return bitmap;
        }

        public HashSet[] elems()
        {
            return elems;
        }

        private int size0()
        {
            return size0;
        }

        public int size()
        {
            return size0();
        }

        public boolean get0(Object key, int hash, int level)
        {
            int index = hash >>> level & 0x1f;
            int mask = 1 << index;
            int offset;
            return bitmap() != -1 ? (bitmap() & mask) == 0 ? false : elems()[offset = Integer.bitCount(bitmap() & mask - 1)].get0(key, hash, level + 5) : elems()[index & 0x1f].get0(key, hash, level + 5);
        }

        public HashSet updated0(Object key, int hash, int level)
        {
            int mask;
            int offset;
            int index = hash >>> level & 0x1f;
            mask = 1 << index;
            offset = Integer.bitCount(bitmap() & mask - 1);
            if((bitmap() & mask) == 0) goto _L2; else goto _L1
_L1:
            HashSet sub;
            HashSet subNew;
            sub = elems()[offset];
            subNew = sub.updated0(key, hash, level + 5);
            if(sub != subNew) goto _L4; else goto _L3
_L3:
            this;
              goto _L5
_L4:
            HashSet elemsNew[];
            elemsNew = new HashSet[elems().length];
            Array$.MODULE$.copy(elems(), 0, elemsNew, 0, elems().length);
            elemsNew[offset] = subNew;
            new HashTrieSet(bitmap(), elemsNew, size() + (subNew.size() - sub.size()));
              goto _L5
_L2:
            HashSet elemsNew[];
            int bitmapNew;
            elemsNew = new HashSet[elems().length + 1];
            Array$.MODULE$.copy(elems(), 0, elemsNew, 0, offset);
            elemsNew[offset] = new HashSet1(key, hash);
            Array$.MODULE$.copy(elems(), offset, elemsNew, offset + 1, elems().length - offset);
            bitmapNew = bitmap() | mask;
            new HashTrieSet(bitmapNew, elemsNew, size() + 1);
_L5:
            return;
        }

        public HashSet removed0(Object key, int hash, int level)
        {
            int mask;
            int offset;
            int index = hash >>> level & 0x1f;
            mask = 1 << index;
            offset = Integer.bitCount(bitmap() & mask - 1);
            if((bitmap() & mask) == 0) goto _L2; else goto _L1
_L1:
            HashSet sub;
            HashSet subNew;
            sub = elems()[offset];
            subNew = sub.removed0(key, hash, level + 5);
            if(sub != subNew) goto _L4; else goto _L3
_L3:
            this;
              goto _L5
_L4:
            if(!subNew.isEmpty()) goto _L7; else goto _L6
_L6:
            int bitmapNew = bitmap() ^ mask;
            if(bitmapNew == 0) goto _L9; else goto _L8
_L8:
            HashSet elemsNew[];
            int sizeNew;
            elemsNew = new HashSet[elems().length - 1];
            Array$.MODULE$.copy(elems(), 0, elemsNew, 0, offset);
            Array$.MODULE$.copy(elems(), offset + 1, elemsNew, offset, elems().length - offset - 1);
            sizeNew = size() - sub.size();
            elemsNew.length != 1 || (elemsNew[0] instanceof HashTrieSet) ? new HashTrieSet(bitmapNew, elemsNew, sizeNew) : elemsNew[0];
              goto _L5
_L9:
            HashSet$.MODULE$.empty();
              goto _L5
_L7:
            HashSet elemsNew[];
            int sizeNew;
            elemsNew = new HashSet[elems().length];
            Array$.MODULE$.copy(elems(), 0, elemsNew, 0, elems().length);
            elemsNew[offset] = subNew;
            sizeNew = size() + (subNew.size() - sub.size());
            new HashTrieSet(bitmap(), elemsNew, sizeNew);
              goto _L5
_L2:
            this;
_L5:
            return;
        }

        public TrieIterator iterator()
        {
            return new TrieIterator() {

                public final Object getElem(Object cc)
                {
                    return ((HashSet1)cc).key();
                }

            }
;
        }

        public void foreach(Function1 f)
        {
            for(int i = 0; i < elems().length; i++)
                elems()[i].foreach(f);

        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        private final int bitmap;
        private final HashSet elems[];
        private final int size0;

        public HashTrieSet(int bitmap, HashSet elems[], int size0)
        {
            this.bitmap = bitmap;
            this.elems = elems;
            this.size0 = size0;
            super();
            Predef$.MODULE$.assert(Integer.bitCount(bitmap) == elems.length);
        }
    }

    public static class EmptyHashSet. extends HashSet
    {

        private Object readResolve()
        {
            return MODULE$;
        }

        public static final EmptyHashSet. MODULE$ = this;

        static 
        {
            new EmptyHashSet.();
        }

        public EmptyHashSet.()
        {
        }
    }

    public static class HashSetCollision1 extends HashSet
    {

        public int hash()
        {
            return hash;
        }

        public ListSet ks()
        {
            return ks;
        }

        public int size()
        {
            return ks().size();
        }

        public boolean get0(Object key, int hash, int level)
        {
            return hash != hash() ? false : ks().contains(key);
        }

        public HashSet updated0(Object key, int hash, int level)
        {
            return ((HashSet) (hash != hash() ? HashSet$.MODULE$.scala$collection$immutable$HashSet$$makeHashTrieSet(hash(), this, hash, new HashSet1(key, hash), level) : new HashSetCollision1(hash, ks().$plus(key))));
        }

        public HashSet removed0(Object key, int hash, int level)
        {
            ListSet ks1;
            return ((HashSet) (hash != hash() ? this : (ks1 = ks().$minus(key)).isEmpty() ? HashSet$.MODULE$.empty() : ks1.tail().isEmpty() ? new HashSet1(ks1.head(), hash) : new HashSetCollision1(hash, ks1)));
        }

        public Iterator iterator()
        {
            return ks().iterator();
        }

        public void foreach(Function1 f)
        {
            ks().foreach(f);
        }

        private void writeObject(ObjectOutputStream out)
        {
            throw package$.MODULE$.error("cannot serialize an immutable.HashSet where all items have the same 32-bit hash code");
        }

        private void readObject(ObjectInputStream in)
        {
            throw package$.MODULE$.error("cannot deserialize an immutable.HashSet where all items have the same 32-bit hash code");
        }

        private final int hash;
        private final ListSet ks;

        public HashSetCollision1(int hash, ListSet ks)
        {
            this.hash = hash;
            this.ks = ks;
            super();
        }
    }

    public static class SerializationProxy
        implements Serializable
    {

        public HashSet scala$collection$immutable$HashSet$SerializationProxy$$orig()
        {
            return scala$collection$immutable$HashSet$SerializationProxy$$orig;
        }

        public void scala$collection$immutable$HashSet$SerializationProxy$$orig_$eq(HashSet x$1)
        {
            scala$collection$immutable$HashSet$SerializationProxy$$orig = x$1;
        }

        private void writeObject(ObjectOutputStream out)
        {
            int s = scala$collection$immutable$HashSet$SerializationProxy$$orig().size();
            out.writeInt(s);
            scala$collection$immutable$HashSet$SerializationProxy$$orig().foreach(new Serializable(out) {

                public final void apply(Object e)
                {
                    out$1.writeObject(e);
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
);
        }

        private void readObject(ObjectInputStream in)
        {
            HashSet$ hashset$ = HashSet$.MODULE$;
            scala$collection$immutable$HashSet$SerializationProxy$$orig_$eq(EmptyHashSet..MODULE.);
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
                    Object e = in$1.readObject();
                    $outer.eq($outer.orig().$plus(e));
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
                    Object e1 = in.readObject();
                    scala$collection$immutable$HashSet$SerializationProxy$$orig_$eq(scala$collection$immutable$HashSet$SerializationProxy$$orig().$plus(e1));
                }

            }
        }

        private Object readResolve()
        {
            return scala$collection$immutable$HashSet$SerializationProxy$$orig();
        }

        public static final long serialVersionUID = 2L;
        private transient HashSet scala$collection$immutable$HashSet$SerializationProxy$$orig;

        public SerializationProxy(HashSet orig)
        {
            scala$collection$immutable$HashSet$SerializationProxy$$orig = orig;
            super();
        }
    }


    public static CanBuildFrom canBuildFrom()
    {
        return HashSet$.MODULE$.canBuildFrom();
    }

    public static CanBuildFrom setCanBuildFrom()
    {
        return HashSet$.MODULE$.setCanBuildFrom();
    }

    public Combiner parCombiner()
    {
        return scala.collection.CustomParallelizable.class.parCombiner(this);
    }

    public scala.collection.immutable.Set toSet()
    {
        return Set.class.toSet(this);
    }

    public scala.collection.immutable.Set seq()
    {
        return Set.class.seq(this);
    }

    public GenericCompanion companion()
    {
        return HashSet$.MODULE$;
    }

    public ParHashSet par()
    {
        return ParHashSet$.MODULE$.fromTrie(this);
    }

    public int size()
    {
        return 0;
    }

    public HashSet empty()
    {
        return HashSet$.MODULE$.empty();
    }

    public Iterator iterator()
    {
        return Iterator$.MODULE$.empty();
    }

    public void foreach(Function1 function1)
    {
    }

    public boolean contains(Object e)
    {
        return get0(e, computeHash(e), 0);
    }

    public HashSet $plus(Object e)
    {
        return updated0(e, computeHash(e), 0);
    }

    public HashSet $plus(Object elem1, Object elem2, Seq elems)
    {
        return (HashSet)$plus(elem1).$plus(elem2).$plus$plus(elems);
    }

    public HashSet $minus(Object e)
    {
        return removed0(e, computeHash(e), 0);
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

    public boolean get0(Object key, int hash, int level)
    {
        return false;
    }

    public HashSet updated0(Object key, int hash, int level)
    {
        return new HashSet1(key, hash);
    }

    public HashSet removed0(Object key, int hash, int level)
    {
        return this;
    }

    public Object writeReplace()
    {
        return new SerializationProxy(this);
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

    public volatile Object apply(Object v1)
    {
        return BoxesRunTime.boxToBoolean(apply(v1));
    }

    public volatile Object diff(GenSet that)
    {
        return diff(that);
    }

    public volatile Object union(GenSet that)
    {
        return union(that);
    }

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile TraversableOnce seq()
    {
        return seq();
    }

    public volatile Traversable seq()
    {
        return seq();
    }

    public volatile Iterable seq()
    {
        return seq();
    }

    public volatile Set seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Traversable seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Iterable seq()
    {
        return seq();
    }

    public volatile GenSet toSet()
    {
        return toSet();
    }

    public volatile Object $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Subtractable $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Set $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Set $plus(Object elem1, Object elem2, Seq elems)
    {
        return $plus(elem1, elem2, elems);
    }

    public volatile Object $plus(Object elem)
    {
        return $plus(elem);
    }

    public volatile Set $plus(Object elem)
    {
        return $plus(elem);
    }

    public volatile Set empty()
    {
        return empty();
    }

    public volatile GenSet empty()
    {
        return empty();
    }

    public volatile Parallel par()
    {
        return par();
    }

    public HashSet()
    {
        Traversable.class.$init$(this);
        Iterable.class.$init$(this);
        Set.class.$init$(this);
        scala.collection.CustomParallelizable.class.$init$(this);
    }

    public static final long serialVersionUID = 2L;
}
