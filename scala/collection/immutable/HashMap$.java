// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashMap.scala

package scala.collection.immutable;

import scala.*;
import scala.collection.GenMap;
import scala.collection.Map;
import scala.collection.generic.*;

// Referenced classes of package scala.collection.immutable:
//            HashMap, IndexedSeq

public final class HashMap$ extends ImmutableMapFactory
    implements scala.collection.generic.BitOperations.Int, Serializable
{

    public boolean zero(int i, int mask)
    {
        return scala.collection.generic.BitOperations.Int.class.zero(this, i, mask);
    }

    public int mask(int i, int mask)
    {
        return scala.collection.generic.BitOperations.Int.class.mask(this, i, mask);
    }

    public boolean hasMatch(int key, int prefix, int m)
    {
        return scala.collection.generic.BitOperations.Int.class.hasMatch(this, key, prefix, m);
    }

    public boolean unsignedCompare(int i, int j)
    {
        return scala.collection.generic.BitOperations.Int.class.unsignedCompare(this, i, j);
    }

    public boolean shorter(int m1, int m2)
    {
        return scala.collection.generic.BitOperations.Int.class.shorter(this, m1, m2);
    }

    public int complement(int i)
    {
        return scala.collection.generic.BitOperations.Int.class.complement(this, i);
    }

    public IndexedSeq bits(int num)
    {
        return scala.collection.generic.BitOperations.Int.class.bits(this, num);
    }

    public String bitString(int num, String sep)
    {
        return scala.collection.generic.BitOperations.Int.class.bitString(this, num, sep);
    }

    public int highestOneBit(int j)
    {
        return scala.collection.generic.BitOperations.Int.class.highestOneBit(this, j);
    }

    public String bitString$default$2()
    {
        return scala.collection.generic.BitOperations.Int.class.bitString$default$2(this);
    }

    public HashMap.Merger scala$collection$immutable$HashMap$$liftMerger(Function2 mergef)
    {
        return ((HashMap.Merger) (mergef != null ? new HashMap.Merger(mergef) {

            public Tuple2 apply(Tuple2 kv1, Tuple2 kv2)
            {
                return (Tuple2)mergef$1.apply(kv1, kv2);
            }

            public HashMap.Merger invert()
            {
                return invert;
            }

            private final HashMap.Merger invert = new HashMap.Merger() {

                public Tuple2 apply(Tuple2 kv1, Tuple2 kv2)
                {
                    return (Tuple2)$outer._fld1.apply(kv2, kv1);
                }

                public HashMap.Merger invert()
                {
                    return $outer;
                }

                private final anon._cls2 $outer;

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
;
            public final Function2 mergef$1;

            public 
            {
                this.mergef$1 = mergef$1;
                super();
            }
        }
 : defaultMerger));
    }

    private HashMap.Merger liftMerger0(Function2 mergef)
    {
        return new anon._cls2(mergef);
    }

    public CanBuildFrom canBuildFrom()
    {
        return new scala.collection.generic.GenMapFactory.MapCanBuildFrom(this);
    }

    public HashMap empty()
    {
        return HashMap.EmptyHashMap..MODULE$;
    }

    public HashMap.HashTrieMap scala$collection$immutable$HashMap$$makeHashTrieMap(int hash0, HashMap elem0, int hash1, HashMap elem1, int level, int size)
    {
        int index0;
        int index1;
        index0 = hash0 >>> level & 0x1f;
        index1 = hash1 >>> level & 0x1f;
        if(index0 == index1) goto _L2; else goto _L1
_L1:
        int bitmap;
        HashMap elems[];
        bitmap = 1 << index0 | 1 << index1;
        elems = new HashMap[2];
        if(index0 < index1)
        {
            elems[0] = elem0;
            elems[1] = elem1;
        } else
        {
            elems[0] = elem1;
            elems[1] = elem0;
        }
        new HashMap.HashTrieMap(bitmap, elems, size);
          goto _L3
_L2:
        HashMap elems[];
        int bitmap;
        elems = new HashMap[1];
        bitmap = 1 << index0;
        elems[0] = scala$collection$immutable$HashMap$$makeHashTrieMap(hash0, elem0, hash1, elem1, level + 5, size);
        new HashMap.HashTrieMap(bitmap, elems, size);
_L3:
        return;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile GenMap empty()
    {
        return empty();
    }

    public volatile Map empty()
    {
        return empty();
    }

    private HashMap$()
    {
        scala.collection.generic.BitOperations.Int.class.$init$(this);
        anonfun._cls1 _lcls1;
        defaultMerger = new anon._cls2(_lcls1 = new anonfun._cls1());
    }

    public static final HashMap$ MODULE$ = this;
    private final HashMap.Merger defaultMerger;

    static 
    {
        new HashMap$();
    }
}
