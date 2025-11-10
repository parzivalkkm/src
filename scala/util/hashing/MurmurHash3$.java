// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MurmurHash3.scala

package scala.util.hashing;

import scala.Product;
import scala.Serializable;
import scala.collection.*;
import scala.collection.immutable.List;
import scala.runtime.*;

// Referenced classes of package scala.util.hashing:
//            MurmurHash3, Hashing

public final class MurmurHash3$ extends MurmurHash3
{

    public final int arraySeed()
    {
        return 0x3c074a61;
    }

    public final int stringSeed()
    {
        return 0xf7ca7fd2;
    }

    public final int productSeed()
    {
        return 0xcafebabe;
    }

    public final int symmetricSeed()
    {
        return 0xb592f7ae;
    }

    public final int traversableSeed()
    {
        return 0xe73a8b15;
    }

    public final int seqSeed()
    {
        return seqSeed;
    }

    public final int mapSeed()
    {
        return mapSeed;
    }

    public final int setSeed()
    {
        return setSeed;
    }

    public int arrayHash(Object a)
    {
        return arrayHash(a, 0x3c074a61);
    }

    public int bytesHash(byte data[])
    {
        return bytesHash(data, 0x3c074a61);
    }

    public int orderedHash(TraversableOnce xs)
    {
        return orderedHash(xs, 0xb592f7ae);
    }

    public int productHash(Product x)
    {
        return productHash(x, 0xcafebabe);
    }

    public int stringHash(String x)
    {
        return stringHash(x, 0xf7ca7fd2);
    }

    public int unorderedHash(TraversableOnce xs)
    {
        return unorderedHash(xs, 0xe73a8b15);
    }

    public int seqHash(Seq xs)
    {
        int i;
        if(xs instanceof List)
        {
            List list = (List)xs;
            i = listHash(list, seqSeed());
        } else
        {
            i = orderedHash(xs, seqSeed());
        }
        return i;
    }

    public int mapHash(Map xs)
    {
        return unorderedHash(xs, mapSeed());
    }

    public int setHash(Set xs)
    {
        return unorderedHash(xs, setSeed());
    }

    public MurmurHash3.ArrayHashing arrayHashing()
    {
        return new MurmurHash3.ArrayHashing();
    }

    public Hashing bytesHashing()
    {
        return new Hashing() {

            public int hash(byte data[])
            {
                return MurmurHash3$.MODULE$.bytesHash(data);
            }

            public volatile int hash(Object x)
            {
                return hash((byte[])x);
            }

        }
;
    }

    public Hashing orderedHashing()
    {
        return new Hashing() {

            public int hash(TraversableOnce xs)
            {
                return MurmurHash3$.MODULE$.orderedHash(xs);
            }

            public volatile int hash(Object x)
            {
                return hash((TraversableOnce)x);
            }

        }
;
    }

    public Hashing productHashing()
    {
        return new Hashing() {

            public int hash(Product x)
            {
                return MurmurHash3$.MODULE$.productHash(x);
            }

            public volatile int hash(Object x)
            {
                return hash((Product)x);
            }

        }
;
    }

    public Hashing stringHashing()
    {
        return new Hashing() {

            public int hash(String x)
            {
                return MurmurHash3$.MODULE$.stringHash(x);
            }

            public volatile int hash(Object x)
            {
                return hash((String)x);
            }

        }
;
    }

    public Hashing unorderedHashing()
    {
        return new Hashing() {

            public int hash(TraversableOnce xs)
            {
                return MurmurHash3$.MODULE$.unorderedHash(xs);
            }

            public volatile int hash(Object x)
            {
                return hash((TraversableOnce)x);
            }

        }
;
    }

    /**
     * @deprecated Method symmetricHash is deprecated
     */

    public final int symmetricHash(GenTraversableOnce xs, int seed)
    {
        return unorderedHash(xs.seq(), seed);
    }

    public final int symmetricHash$default$2()
    {
        return 0xb592f7ae;
    }

    /**
     * @deprecated Method traversableHash is deprecated
     */

    public final int traversableHash(GenTraversableOnce xs, int seed)
    {
        return orderedHash(xs.seq(), seed);
    }

    public final int traversableHash$default$2()
    {
        return 0xe73a8b15;
    }

    public int arrayHash$mZc$sp(boolean a[])
    {
        return arrayHash$mZc$sp(a, 0x3c074a61);
    }

    public int arrayHash$mBc$sp(byte a[])
    {
        return arrayHash$mBc$sp(a, 0x3c074a61);
    }

    public int arrayHash$mCc$sp(char a[])
    {
        return arrayHash$mCc$sp(a, 0x3c074a61);
    }

    public int arrayHash$mDc$sp(double a[])
    {
        return arrayHash$mDc$sp(a, 0x3c074a61);
    }

    public int arrayHash$mFc$sp(float a[])
    {
        return arrayHash$mFc$sp(a, 0x3c074a61);
    }

    public int arrayHash$mIc$sp(int a[])
    {
        return arrayHash$mIc$sp(a, 0x3c074a61);
    }

    public int arrayHash$mJc$sp(long a[])
    {
        return arrayHash$mJc$sp(a, 0x3c074a61);
    }

    public int arrayHash$mSc$sp(short a[])
    {
        return arrayHash$mSc$sp(a, 0x3c074a61);
    }

    public int arrayHash$mVc$sp(BoxedUnit a[])
    {
        return arrayHash$mVc$sp(a, 0x3c074a61);
    }

    public MurmurHash3.ArrayHashing arrayHashing$mZc$sp()
    {
        return new MurmurHash3.ArrayHashing.mcZ.sp();
    }

    public MurmurHash3.ArrayHashing arrayHashing$mBc$sp()
    {
        return new MurmurHash3.ArrayHashing.mcB.sp();
    }

    public MurmurHash3.ArrayHashing arrayHashing$mCc$sp()
    {
        return new MurmurHash3.ArrayHashing.mcC.sp();
    }

    public MurmurHash3.ArrayHashing arrayHashing$mDc$sp()
    {
        return new MurmurHash3.ArrayHashing.mcD.sp();
    }

    public MurmurHash3.ArrayHashing arrayHashing$mFc$sp()
    {
        return new MurmurHash3.ArrayHashing.mcF.sp();
    }

    public MurmurHash3.ArrayHashing arrayHashing$mIc$sp()
    {
        return new MurmurHash3.ArrayHashing.mcI.sp();
    }

    public MurmurHash3.ArrayHashing arrayHashing$mJc$sp()
    {
        return new MurmurHash3.ArrayHashing.mcJ.sp();
    }

    public MurmurHash3.ArrayHashing arrayHashing$mSc$sp()
    {
        return new MurmurHash3.ArrayHashing.mcS.sp();
    }

    public MurmurHash3.ArrayHashing arrayHashing$mVc$sp()
    {
        return new MurmurHash3.ArrayHashing.mcV.sp();
    }

    private MurmurHash3$()
    {
    }

    public static final MurmurHash3$ MODULE$ = this;
    private final int arraySeed;
    private final int stringSeed;
    private final int productSeed;
    private final int symmetricSeed;
    private final int traversableSeed;
    private final int seqSeed = "Seq".hashCode();
    private final int mapSeed = "Map".hashCode();
    private final int setSeed = "Set".hashCode();

    static 
    {
        new MurmurHash3$();
    }

    // Unreferenced inner class scala/util/hashing/MurmurHash3$$anonfun$orderedHash$1

/* anonymous class */
    public class anonfun.orderedHash._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x)
        {
            h$1.elem = $outer.mix(h$1.elem, ScalaRunTime$.MODULE$.hash(x));
            n$2.elem = n$2.elem + 1;
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final MurmurHash3 $outer;
        private final IntRef n$2;
        private final IntRef h$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.n$2 = n$2;
                    this.h$1 = h$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/hashing/MurmurHash3$$anonfun$unorderedHash$1

/* anonymous class */
    public class anonfun.unorderedHash._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x)
        {
            int h = ScalaRunTime$.MODULE$.hash(x);
            a$1.elem = a$1.elem + h;
            b$1.elem = b$1.elem ^ h;
            if(h != 0)
                c$1.elem = c$1.elem * h;
            n$1.elem = n$1.elem + 1;
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final IntRef a$1;
        private final IntRef b$1;
        private final IntRef n$1;
        private final IntRef c$1;

            public 
            {
                this.a$1 = a$1;
                this.b$1 = b$1;
                this.n$1 = n$1;
                this.c$1 = c$1;
                super();
            }
    }

}
