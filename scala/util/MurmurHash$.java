// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MurmurHash.scala

package scala.util;

import scala.Serializable;
import scala.collection.*;
import scala.reflect.ClassTag$;
import scala.runtime.*;

// Referenced classes of package scala.util:
//            MurmurHash

/**
 * @deprecated Class MurmurHash$ is deprecated
 */

public final class MurmurHash$
{

    private final int visibleMagic()
    {
        return 0x971e137b;
    }

    private final int hiddenMagicA()
    {
        return 0x95543787;
    }

    private final int hiddenMagicB()
    {
        return 0x2ad7eb25;
    }

    private final int visibleMixer()
    {
        return 0x52dce729;
    }

    private final int hiddenMixerA()
    {
        return 0x7b7d159c;
    }

    private final int hiddenMixerB()
    {
        return 0x6bce6396;
    }

    private final int finalMixer1()
    {
        return 0x85ebca6b;
    }

    private final int finalMixer2()
    {
        return 0xc2b2ae35;
    }

    private final int seedString()
    {
        return 0xf7ca7fd2;
    }

    private final int seedArray()
    {
        return 0x3c074a61;
    }

    public int[] storedMagicA()
    {
        return storedMagicA;
    }

    public int[] storedMagicB()
    {
        return storedMagicB;
    }

    public int startHash(int seed)
    {
        return seed ^ 0x971e137b;
    }

    public int startMagicA()
    {
        return 0x95543787;
    }

    public int startMagicB()
    {
        return 0x2ad7eb25;
    }

    public int extendHash(int hash, int value, int magicA, int magicB)
    {
        return (hash ^ Integer.rotateLeft(value * magicA, 11) * magicB) * 3 + 0x52dce729;
    }

    public int nextMagicA(int magicA)
    {
        return magicA * 5 + 0x7b7d159c;
    }

    public int nextMagicB(int magicB)
    {
        return magicB * 5 + 0x6bce6396;
    }

    public int finalizeHash(int hash)
    {
        int i = hash ^ hash >>> 16;
        i *= 0x85ebca6b;
        i = (i ^ i >>> 13) * 0xc2b2ae35;
        return i ^ i >>> 16;
    }

    public int arrayHash(Object a)
    {
        int h = startHash(ScalaRunTime$.MODULE$.array_length(a) * 0x3c074a61);
        int c = 0x95543787;
        int k = 0x2ad7eb25;
        for(int j = 0; j < ScalaRunTime$.MODULE$.array_length(a); j++)
        {
            h = extendHash(h, ScalaRunTime$.MODULE$.hash(ScalaRunTime$.MODULE$.array_apply(a, j)), c, k);
            c = nextMagicA(c);
            k = nextMagicB(k);
        }

        return finalizeHash(h);
    }

    public int stringHash(String s)
    {
        int h = startHash(s.length() * 0xf7ca7fd2);
        int c = 0x95543787;
        int k = 0x2ad7eb25;
        int j;
        for(j = 0; j + 1 < s.length(); j += 2)
        {
            int i = (s.charAt(j) << 16) + s.charAt(j + 1);
            h = extendHash(h, i, c, k);
            c = nextMagicA(c);
            k = nextMagicB(k);
        }

        if(j < s.length())
            h = extendHash(h, s.charAt(j), c, k);
        return finalizeHash(h);
    }

    public int symmetricHash(TraversableOnce xs, int seed)
    {
        IntRef a = new IntRef(0);
        IntRef b = new IntRef(0);
        IntRef n = new IntRef(0);
        IntRef c = new IntRef(1);
        xs.seq().foreach(new Serializable(a, b, n, c) {

            public final void apply(Object i)
            {
                int h = ScalaRunTime$.MODULE$.hash(i);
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
        int h = startHash(seed * n.elem);
        h = extendHash(h, a.elem, storedMagicA()[0], storedMagicB()[0]);
        h = extendHash(h, b.elem, storedMagicA()[1], storedMagicB()[1]);
        h = extendHash(h, c.elem, storedMagicA()[2], storedMagicB()[2]);
        return finalizeHash(h);
    }

    public int arrayHash$mZc$sp(boolean a[])
    {
        int h = startHash(a.length * 0x3c074a61);
        int c = 0x95543787;
        int k = 0x2ad7eb25;
        for(int j = 0; j < a.length; j++)
        {
            h = extendHash(h, a[j] ? 1231 : 1237, c, k);
            c = nextMagicA(c);
            k = nextMagicB(k);
        }

        return finalizeHash(h);
    }

    public int arrayHash$mBc$sp(byte a[])
    {
        int h = startHash(a.length * 0x3c074a61);
        int c = 0x95543787;
        int k = 0x2ad7eb25;
        for(int j = 0; j < a.length; j++)
        {
            h = extendHash(h, a[j], c, k);
            c = nextMagicA(c);
            k = nextMagicB(k);
        }

        return finalizeHash(h);
    }

    public int arrayHash$mCc$sp(char a[])
    {
        int h = startHash(a.length * 0x3c074a61);
        int c = 0x95543787;
        int k = 0x2ad7eb25;
        for(int j = 0; j < a.length; j++)
        {
            h = extendHash(h, a[j], c, k);
            c = nextMagicA(c);
            k = nextMagicB(k);
        }

        return finalizeHash(h);
    }

    public int arrayHash$mDc$sp(double a[])
    {
        int h = startHash(a.length * 0x3c074a61);
        int c = 0x95543787;
        int k = 0x2ad7eb25;
        for(int j = 0; j < a.length; j++)
        {
            h = extendHash(h, ScalaRunTime$.MODULE$.hash(a[j]), c, k);
            c = nextMagicA(c);
            k = nextMagicB(k);
        }

        return finalizeHash(h);
    }

    public int arrayHash$mFc$sp(float a[])
    {
        int h = startHash(a.length * 0x3c074a61);
        int c = 0x95543787;
        int k = 0x2ad7eb25;
        for(int j = 0; j < a.length; j++)
        {
            h = extendHash(h, ScalaRunTime$.MODULE$.hash(a[j]), c, k);
            c = nextMagicA(c);
            k = nextMagicB(k);
        }

        return finalizeHash(h);
    }

    public int arrayHash$mIc$sp(int a[])
    {
        int h = startHash(a.length * 0x3c074a61);
        int c = 0x95543787;
        int k = 0x2ad7eb25;
        for(int j = 0; j < a.length; j++)
        {
            h = extendHash(h, a[j], c, k);
            c = nextMagicA(c);
            k = nextMagicB(k);
        }

        return finalizeHash(h);
    }

    public int arrayHash$mJc$sp(long a[])
    {
        int h = startHash(a.length * 0x3c074a61);
        int c = 0x95543787;
        int k = 0x2ad7eb25;
        for(int j = 0; j < a.length; j++)
        {
            h = extendHash(h, ScalaRunTime$.MODULE$.hash(a[j]), c, k);
            c = nextMagicA(c);
            k = nextMagicB(k);
        }

        return finalizeHash(h);
    }

    public int arrayHash$mSc$sp(short a[])
    {
        int h = startHash(a.length * 0x3c074a61);
        int c = 0x95543787;
        int k = 0x2ad7eb25;
        for(int j = 0; j < a.length; j++)
        {
            h = extendHash(h, a[j], c, k);
            c = nextMagicA(c);
            k = nextMagicB(k);
        }

        return finalizeHash(h);
    }

    public int arrayHash$mVc$sp(BoxedUnit a[])
    {
        int h = startHash(a.length * 0x3c074a61);
        int c = 0x95543787;
        int k = 0x2ad7eb25;
        for(int j = 0; j < a.length; j++)
        {
            h = extendHash(h, 0, c, k);
            c = nextMagicA(c);
            k = nextMagicB(k);
        }

        return finalizeHash(h);
    }

    private MurmurHash$()
    {
        anonfun._cls1 _lcls1 = new anonfun._cls1();
        Integer integer = BoxesRunTime.boxToInteger(0x95543787);
        Iterator$ iterator$ = Iterator$.MODULE$;
        storedMagicA = (int[])(new scala.collection.Iterator..anon._cls7(integer, _lcls1)).take(23).toArray(ClassTag$.MODULE$.Int());
        anonfun._cls2 _lcls2 = new anonfun._cls2();
        Integer integer1 = BoxesRunTime.boxToInteger(0x2ad7eb25);
        Iterator$ iterator$1 = Iterator$.MODULE$;
        storedMagicB = (int[])(new scala.collection.Iterator..anon._cls7(integer1, _lcls2)).take(23).toArray(ClassTag$.MODULE$.Int());
    }

    public static final MurmurHash$ MODULE$ = this;
    private final int visibleMagic;
    private final int hiddenMagicA;
    private final int hiddenMagicB;
    private final int visibleMixer;
    private final int hiddenMixerA;
    private final int hiddenMixerB;
    private final int finalMixer1;
    private final int finalMixer2;
    private final int seedString;
    private final int seedArray;
    private final int storedMagicA[];
    private final int storedMagicB[];

    static 
    {
        new MurmurHash$();
    }
}
