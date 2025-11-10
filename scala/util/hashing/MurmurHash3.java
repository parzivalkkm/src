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
//            MurmurHash3$, Hashing

public class MurmurHash3
{
    public static class ArrayHashing
        implements Hashing
    {

        public int hash(Object a)
        {
            return MurmurHash3$.MODULE$.arrayHash(a);
        }

        public int hash$mcZ$sp(boolean a[])
        {
            return hash(a);
        }

        public int hash$mcB$sp(byte a[])
        {
            return hash(a);
        }

        public int hash$mcC$sp(char a[])
        {
            return hash(a);
        }

        public int hash$mcD$sp(double a[])
        {
            return hash(a);
        }

        public int hash$mcF$sp(float a[])
        {
            return hash(a);
        }

        public int hash$mcI$sp(int a[])
        {
            return hash(a);
        }

        public int hash$mcJ$sp(long a[])
        {
            return hash(a);
        }

        public int hash$mcS$sp(short a[])
        {
            return hash(a);
        }

        public int hash$mcV$sp(BoxedUnit a[])
        {
            return hash(a);
        }

        public ArrayHashing()
        {
        }
    }


    public static int traversableHash$default$2()
    {
        return MurmurHash3$.MODULE$.traversableHash$default$2();
    }

    public static int symmetricHash$default$2()
    {
        return MurmurHash3$.MODULE$.symmetricHash$default$2();
    }

    public static int traversableHash(GenTraversableOnce gentraversableonce, int i)
    {
        return MurmurHash3$.MODULE$.traversableHash(gentraversableonce, i);
    }

    public static int symmetricHash(GenTraversableOnce gentraversableonce, int i)
    {
        return MurmurHash3$.MODULE$.symmetricHash(gentraversableonce, i);
    }

    public static Hashing unorderedHashing()
    {
        return MurmurHash3$.MODULE$.unorderedHashing();
    }

    public static Hashing stringHashing()
    {
        return MurmurHash3$.MODULE$.stringHashing();
    }

    public static Hashing productHashing()
    {
        return MurmurHash3$.MODULE$.productHashing();
    }

    public static Hashing orderedHashing()
    {
        return MurmurHash3$.MODULE$.orderedHashing();
    }

    public static Hashing bytesHashing()
    {
        return MurmurHash3$.MODULE$.bytesHashing();
    }

    public static ArrayHashing arrayHashing()
    {
        return MurmurHash3$.MODULE$.arrayHashing();
    }

    public static int setHash(Set set)
    {
        return MurmurHash3$.MODULE$.setHash(set);
    }

    public static int mapHash(Map map)
    {
        return MurmurHash3$.MODULE$.mapHash(map);
    }

    public static int seqHash(Seq seq)
    {
        return MurmurHash3$.MODULE$.seqHash(seq);
    }

    public static int setSeed()
    {
        return MurmurHash3$.MODULE$.setSeed();
    }

    public static int mapSeed()
    {
        return MurmurHash3$.MODULE$.mapSeed();
    }

    public static int seqSeed()
    {
        return MurmurHash3$.MODULE$.seqSeed();
    }

    public static int traversableSeed()
    {
        return MurmurHash3$.MODULE$.traversableSeed();
    }

    public static int symmetricSeed()
    {
        return MurmurHash3$.MODULE$.symmetricSeed();
    }

    public static int productSeed()
    {
        return MurmurHash3$.MODULE$.productSeed();
    }

    public static int stringSeed()
    {
        return MurmurHash3$.MODULE$.stringSeed();
    }

    public static int arraySeed()
    {
        return MurmurHash3$.MODULE$.arraySeed();
    }

    public final int mix(int hash, int data)
    {
        int h = mixLast(hash, data);
        return Integer.rotateLeft(h, 13) * 5 + 0xe6546b64;
    }

    public final int mixLast(int hash, int data)
    {
        int k = Integer.rotateLeft(data * 0xcc9e2d51, 15) * 0x1b873593;
        return hash ^ k;
    }

    public final int finalizeHash(int hash, int length)
    {
        return avalanche(hash ^ length);
    }

    private final int avalanche(int hash)
    {
        int h = (hash ^ hash >>> 16) * 0x85ebca6b;
        h = (h ^ h >>> 13) * 0xc2b2ae35;
        return h ^ h >>> 16;
    }

    public final int productHash(Product x, int seed)
    {
        int arr = x.productArity();
        if(arr != 0) goto _L2; else goto _L1
_L1:
        x.productPrefix().hashCode();
          goto _L3
_L2:
        int h;
        h = seed;
        for(int i = 0; i < arr; i++)
            h = mix(h, ScalaRunTime$.MODULE$.hash(x.productElement(i)));

        finalizeHash(h, arr);
_L3:
        return;
    }

    public final int stringHash(String str, int seed)
    {
        int h = seed;
        int i;
        for(i = 0; i + 1 < str.length(); i += 2)
        {
            int data = (str.charAt(i) << 16) + str.charAt(i + 1);
            h = mix(h, data);
        }

        if(i < str.length())
            h = mixLast(h, str.charAt(i));
        return finalizeHash(h, str.length());
    }

    public final int unorderedHash(TraversableOnce xs, int seed)
    {
        IntRef a = new IntRef(0);
        IntRef b = new IntRef(0);
        IntRef n = new IntRef(0);
        IntRef c = new IntRef(1);
        xs.foreach(new Serializable(a, b, n, c) {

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
);
        int h = mix(seed, a.elem);
        h = mix(h, b.elem);
        h = mixLast(h, c.elem);
        return finalizeHash(h, n.elem);
    }

    public final int orderedHash(TraversableOnce xs, int seed)
    {
        IntRef n = new IntRef(0);
        IntRef h = new IntRef(seed);
        xs.foreach(new Serializable(n, h) {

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
                if(MurmurHash3.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = MurmurHash3.this;
                    this.n$2 = n$2;
                    this.h$1 = h$1;
                    super();
                    return;
                }
            }
        }
);
        return finalizeHash(h.elem, n.elem);
    }

    public final int arrayHash(Object a, int seed)
    {
        int h = seed;
        for(int i = 0; i < ScalaRunTime$.MODULE$.array_length(a); i++)
            h = mix(h, ScalaRunTime$.MODULE$.hash(ScalaRunTime$.MODULE$.array_apply(a, i)));

        return finalizeHash(h, ScalaRunTime$.MODULE$.array_length(a));
    }

    public final int bytesHash(byte data[], int seed)
    {
        int len = data.length;
        int h = seed;
        int i = 0;
        for(; len >= 4; len -= 4)
        {
            int k = data[i + 0] & 0xff;
            k = k | (data[i + 1] & 0xff) << 8 | (data[i + 2] & 0xff) << 16 | (data[i + 3] & 0xff) << 24;
            h = mix(h, k);
            i += 4;
        }

        int k = 0;
        if(len == 3)
            k = 0 ^ (data[i + 2] & 0xff) << 16;
        if(len >= 2)
            k ^= (data[i + 1] & 0xff) << 8;
        if(len >= 1)
        {
            k ^= data[i + 0] & 0xff;
            h = mixLast(h, k);
        }
        return finalizeHash(h, data.length);
    }

    public final int listHash(List xs, int seed)
    {
        int n = 0;
        int h = seed;
        List elems = xs;
        do
        {
            if(elems.isEmpty())
                return finalizeHash(h, n);
            Object head = elems.head();
            List tail = (List)elems.tail();
            h = mix(h, ScalaRunTime$.MODULE$.hash(head));
            n++;
            elems = tail;
        } while(true);
    }

    public final int arrayHash$mZc$sp(boolean a[], int seed)
    {
        int h = seed;
        for(int i = 0; i < a.length; i++)
            h = mix(h, a[i] ? 1231 : 1237);

        return finalizeHash(h, a.length);
    }

    public final int arrayHash$mBc$sp(byte a[], int seed)
    {
        int h = seed;
        for(int i = 0; i < a.length; i++)
            h = mix(h, a[i]);

        return finalizeHash(h, a.length);
    }

    public final int arrayHash$mCc$sp(char a[], int seed)
    {
        int h = seed;
        for(int i = 0; i < a.length; i++)
            h = mix(h, a[i]);

        return finalizeHash(h, a.length);
    }

    public final int arrayHash$mDc$sp(double a[], int seed)
    {
        int h = seed;
        for(int i = 0; i < a.length; i++)
            h = mix(h, ScalaRunTime$.MODULE$.hash(a[i]));

        return finalizeHash(h, a.length);
    }

    public final int arrayHash$mFc$sp(float a[], int seed)
    {
        int h = seed;
        for(int i = 0; i < a.length; i++)
            h = mix(h, ScalaRunTime$.MODULE$.hash(a[i]));

        return finalizeHash(h, a.length);
    }

    public final int arrayHash$mIc$sp(int a[], int seed)
    {
        int h = seed;
        for(int i = 0; i < a.length; i++)
            h = mix(h, a[i]);

        return finalizeHash(h, a.length);
    }

    public final int arrayHash$mJc$sp(long a[], int seed)
    {
        int h = seed;
        for(int i = 0; i < a.length; i++)
            h = mix(h, ScalaRunTime$.MODULE$.hash(a[i]));

        return finalizeHash(h, a.length);
    }

    public final int arrayHash$mSc$sp(short a[], int seed)
    {
        int h = seed;
        for(int i = 0; i < a.length; i++)
            h = mix(h, a[i]);

        return finalizeHash(h, a.length);
    }

    public final int arrayHash$mVc$sp(BoxedUnit a[], int seed)
    {
        int h = seed;
        for(int i = 0; i < a.length; i++)
            h = mix(h, 0);

        return finalizeHash(h, a.length);
    }

    public MurmurHash3()
    {
    }

    // Unreferenced inner class scala/util/hashing/MurmurHash3$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements Hashing
    {

        public int hash(byte data[])
        {
            return MurmurHash3$.MODULE$.bytesHash(data);
        }

        public volatile int hash(Object x)
        {
            return hash((byte[])x);
        }

    }


    // Unreferenced inner class scala/util/hashing/MurmurHash3$$anon$2

/* anonymous class */
    public static class .anon._cls2
        implements Hashing
    {

        public int hash(TraversableOnce xs)
        {
            return MurmurHash3$.MODULE$.orderedHash(xs);
        }

        public volatile int hash(Object x)
        {
            return hash((TraversableOnce)x);
        }

    }


    // Unreferenced inner class scala/util/hashing/MurmurHash3$$anon$3

/* anonymous class */
    public static class .anon._cls3
        implements Hashing
    {

        public int hash(Product x)
        {
            return MurmurHash3$.MODULE$.productHash(x);
        }

        public volatile int hash(Object x)
        {
            return hash((Product)x);
        }

    }


    // Unreferenced inner class scala/util/hashing/MurmurHash3$$anon$4

/* anonymous class */
    public static class .anon._cls4
        implements Hashing
    {

        public int hash(String x)
        {
            return MurmurHash3$.MODULE$.stringHash(x);
        }

        public volatile int hash(Object x)
        {
            return hash((String)x);
        }

    }


    // Unreferenced inner class scala/util/hashing/MurmurHash3$$anon$5

/* anonymous class */
    public static class .anon._cls5
        implements Hashing
    {

        public int hash(TraversableOnce xs)
        {
            return MurmurHash3$.MODULE$.unorderedHash(xs);
        }

        public volatile int hash(Object x)
        {
            return hash((TraversableOnce)x);
        }

    }


    // Unreferenced inner class scala/util/hashing/MurmurHash3$ArrayHashing$mcZ$sp
    public static class ArrayHashing.mcZ.sp extends ArrayHashing
    {

        public int hash(boolean a[])
        {
            return hash$mcZ$sp(a);
        }

        public int hash$mcZ$sp(boolean a[])
        {
            return MurmurHash3$.MODULE$.arrayHash$mZc$sp(a);
        }

        public volatile int hash(Object a)
        {
            return hash((boolean[])a);
        }

            public ArrayHashing.mcZ.sp()
            {
            }
    }


    // Unreferenced inner class scala/util/hashing/MurmurHash3$ArrayHashing$mcB$sp
    public static class ArrayHashing.mcB.sp extends ArrayHashing
    {

        public int hash(byte a[])
        {
            return hash$mcB$sp(a);
        }

        public int hash$mcB$sp(byte a[])
        {
            return MurmurHash3$.MODULE$.arrayHash$mBc$sp(a);
        }

        public volatile int hash(Object a)
        {
            return hash((byte[])a);
        }

            public ArrayHashing.mcB.sp()
            {
            }
    }


    // Unreferenced inner class scala/util/hashing/MurmurHash3$ArrayHashing$mcC$sp
    public static class ArrayHashing.mcC.sp extends ArrayHashing
    {

        public int hash(char a[])
        {
            return hash$mcC$sp(a);
        }

        public int hash$mcC$sp(char a[])
        {
            return MurmurHash3$.MODULE$.arrayHash$mCc$sp(a);
        }

        public volatile int hash(Object a)
        {
            return hash((char[])a);
        }

            public ArrayHashing.mcC.sp()
            {
            }
    }


    // Unreferenced inner class scala/util/hashing/MurmurHash3$ArrayHashing$mcD$sp
    public static class ArrayHashing.mcD.sp extends ArrayHashing
    {

        public int hash(double a[])
        {
            return hash$mcD$sp(a);
        }

        public int hash$mcD$sp(double a[])
        {
            return MurmurHash3$.MODULE$.arrayHash$mDc$sp(a);
        }

        public volatile int hash(Object a)
        {
            return hash((double[])a);
        }

            public ArrayHashing.mcD.sp()
            {
            }
    }


    // Unreferenced inner class scala/util/hashing/MurmurHash3$ArrayHashing$mcF$sp
    public static class ArrayHashing.mcF.sp extends ArrayHashing
    {

        public int hash(float a[])
        {
            return hash$mcF$sp(a);
        }

        public int hash$mcF$sp(float a[])
        {
            return MurmurHash3$.MODULE$.arrayHash$mFc$sp(a);
        }

        public volatile int hash(Object a)
        {
            return hash((float[])a);
        }

            public ArrayHashing.mcF.sp()
            {
            }
    }


    // Unreferenced inner class scala/util/hashing/MurmurHash3$ArrayHashing$mcI$sp
    public static class ArrayHashing.mcI.sp extends ArrayHashing
    {

        public int hash(int a[])
        {
            return hash$mcI$sp(a);
        }

        public int hash$mcI$sp(int a[])
        {
            return MurmurHash3$.MODULE$.arrayHash$mIc$sp(a);
        }

        public volatile int hash(Object a)
        {
            return hash((int[])a);
        }

            public ArrayHashing.mcI.sp()
            {
            }
    }


    // Unreferenced inner class scala/util/hashing/MurmurHash3$ArrayHashing$mcJ$sp
    public static class ArrayHashing.mcJ.sp extends ArrayHashing
    {

        public int hash(long a[])
        {
            return hash$mcJ$sp(a);
        }

        public int hash$mcJ$sp(long a[])
        {
            return MurmurHash3$.MODULE$.arrayHash$mJc$sp(a);
        }

        public volatile int hash(Object a)
        {
            return hash((long[])a);
        }

            public ArrayHashing.mcJ.sp()
            {
            }
    }


    // Unreferenced inner class scala/util/hashing/MurmurHash3$ArrayHashing$mcS$sp
    public static class ArrayHashing.mcS.sp extends ArrayHashing
    {

        public int hash(short a[])
        {
            return hash$mcS$sp(a);
        }

        public int hash$mcS$sp(short a[])
        {
            return MurmurHash3$.MODULE$.arrayHash$mSc$sp(a);
        }

        public volatile int hash(Object a)
        {
            return hash((short[])a);
        }

            public ArrayHashing.mcS.sp()
            {
            }
    }


    // Unreferenced inner class scala/util/hashing/MurmurHash3$ArrayHashing$mcV$sp
    public static class ArrayHashing.mcV.sp extends ArrayHashing
    {

        public int hash(BoxedUnit a[])
        {
            return hash$mcV$sp(a);
        }

        public int hash$mcV$sp(BoxedUnit a[])
        {
            return MurmurHash3$.MODULE$.arrayHash$mVc$sp(a);
        }

        public volatile int hash(Object a)
        {
            return hash((BoxedUnit[])a);
        }

            public ArrayHashing.mcV.sp()
            {
            }
    }

}
