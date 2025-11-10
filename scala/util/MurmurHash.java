// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MurmurHash.scala

package scala.util;

import scala.Function1;
import scala.Serializable;
import scala.collection.TraversableOnce;
import scala.runtime.*;

// Referenced classes of package scala.util:
//            MurmurHash$

/**
 * @deprecated Class MurmurHash is deprecated
 */

public class MurmurHash
    implements Function1
{

    public static int symmetricHash(TraversableOnce traversableonce, int i)
    {
        return MurmurHash$.MODULE$.symmetricHash(traversableonce, i);
    }

    public static int stringHash(String s)
    {
        return MurmurHash$.MODULE$.stringHash(s);
    }

    public static int arrayHash(Object obj)
    {
        return MurmurHash$.MODULE$.arrayHash(obj);
    }

    public static int finalizeHash(int i)
    {
        return MurmurHash$.MODULE$.finalizeHash(i);
    }

    public static int nextMagicB(int i)
    {
        return MurmurHash$.MODULE$.nextMagicB(i);
    }

    public static int nextMagicA(int i)
    {
        return MurmurHash$.MODULE$.nextMagicA(i);
    }

    public static int extendHash(int i, int j, int k, int l)
    {
        return MurmurHash$.MODULE$.extendHash(i, j, k, l);
    }

    public static int startMagicB()
    {
        return MurmurHash$.MODULE$.startMagicB();
    }

    public static int startMagicA()
    {
        return MurmurHash$.MODULE$.startMagicA();
    }

    public static int startHash(int i)
    {
        return MurmurHash$.MODULE$.startHash(i);
    }

    public static int[] storedMagicB()
    {
        return MurmurHash$.MODULE$.storedMagicB();
    }

    public static int[] storedMagicA()
    {
        return MurmurHash$.MODULE$.storedMagicA();
    }

    public boolean apply$mcZD$sp(double v1)
    {
        return scala.Function1.class.apply$mcZD$sp(this, v1);
    }

    public double apply$mcDD$sp(double v1)
    {
        return scala.Function1.class.apply$mcDD$sp(this, v1);
    }

    public float apply$mcFD$sp(double v1)
    {
        return scala.Function1.class.apply$mcFD$sp(this, v1);
    }

    public int apply$mcID$sp(double v1)
    {
        return scala.Function1.class.apply$mcID$sp(this, v1);
    }

    public long apply$mcJD$sp(double v1)
    {
        return scala.Function1.class.apply$mcJD$sp(this, v1);
    }

    public void apply$mcVD$sp(double v1)
    {
        scala.Function1.class.apply$mcVD$sp(this, v1);
    }

    public boolean apply$mcZF$sp(float v1)
    {
        return scala.Function1.class.apply$mcZF$sp(this, v1);
    }

    public double apply$mcDF$sp(float v1)
    {
        return scala.Function1.class.apply$mcDF$sp(this, v1);
    }

    public float apply$mcFF$sp(float v1)
    {
        return scala.Function1.class.apply$mcFF$sp(this, v1);
    }

    public int apply$mcIF$sp(float v1)
    {
        return scala.Function1.class.apply$mcIF$sp(this, v1);
    }

    public long apply$mcJF$sp(float v1)
    {
        return scala.Function1.class.apply$mcJF$sp(this, v1);
    }

    public void apply$mcVF$sp(float v1)
    {
        scala.Function1.class.apply$mcVF$sp(this, v1);
    }

    public boolean apply$mcZI$sp(int v1)
    {
        return scala.Function1.class.apply$mcZI$sp(this, v1);
    }

    public double apply$mcDI$sp(int v1)
    {
        return scala.Function1.class.apply$mcDI$sp(this, v1);
    }

    public float apply$mcFI$sp(int v1)
    {
        return scala.Function1.class.apply$mcFI$sp(this, v1);
    }

    public int apply$mcII$sp(int v1)
    {
        return scala.Function1.class.apply$mcII$sp(this, v1);
    }

    public long apply$mcJI$sp(int v1)
    {
        return scala.Function1.class.apply$mcJI$sp(this, v1);
    }

    public void apply$mcVI$sp(int v1)
    {
        scala.Function1.class.apply$mcVI$sp(this, v1);
    }

    public boolean apply$mcZJ$sp(long v1)
    {
        return scala.Function1.class.apply$mcZJ$sp(this, v1);
    }

    public double apply$mcDJ$sp(long v1)
    {
        return scala.Function1.class.apply$mcDJ$sp(this, v1);
    }

    public float apply$mcFJ$sp(long v1)
    {
        return scala.Function1.class.apply$mcFJ$sp(this, v1);
    }

    public int apply$mcIJ$sp(long v1)
    {
        return scala.Function1.class.apply$mcIJ$sp(this, v1);
    }

    public long apply$mcJJ$sp(long v1)
    {
        return scala.Function1.class.apply$mcJJ$sp(this, v1);
    }

    public void apply$mcVJ$sp(long v1)
    {
        scala.Function1.class.apply$mcVJ$sp(this, v1);
    }

    public Function1 compose(Function1 g)
    {
        return scala.Function1.class.compose(this, g);
    }

    public Function1 compose$mcZD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcZD$sp(this, g);
    }

    public Function1 compose$mcDD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcDD$sp(this, g);
    }

    public Function1 compose$mcFD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcFD$sp(this, g);
    }

    public Function1 compose$mcID$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcID$sp(this, g);
    }

    public Function1 compose$mcJD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcJD$sp(this, g);
    }

    public Function1 compose$mcVD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcVD$sp(this, g);
    }

    public Function1 compose$mcZF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcZF$sp(this, g);
    }

    public Function1 compose$mcDF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcDF$sp(this, g);
    }

    public Function1 compose$mcFF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcFF$sp(this, g);
    }

    public Function1 compose$mcIF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcIF$sp(this, g);
    }

    public Function1 compose$mcJF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcJF$sp(this, g);
    }

    public Function1 compose$mcVF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcVF$sp(this, g);
    }

    public Function1 compose$mcZI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcZI$sp(this, g);
    }

    public Function1 compose$mcDI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcDI$sp(this, g);
    }

    public Function1 compose$mcFI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcFI$sp(this, g);
    }

    public Function1 compose$mcII$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcII$sp(this, g);
    }

    public Function1 compose$mcJI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcJI$sp(this, g);
    }

    public Function1 compose$mcVI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcVI$sp(this, g);
    }

    public Function1 compose$mcZJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcZJ$sp(this, g);
    }

    public Function1 compose$mcDJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcDJ$sp(this, g);
    }

    public Function1 compose$mcFJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcFJ$sp(this, g);
    }

    public Function1 compose$mcIJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcIJ$sp(this, g);
    }

    public Function1 compose$mcJJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcJJ$sp(this, g);
    }

    public Function1 compose$mcVJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcVJ$sp(this, g);
    }

    public Function1 andThen(Function1 g)
    {
        return scala.Function1.class.andThen(this, g);
    }

    public Function1 andThen$mcZD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcZD$sp(this, g);
    }

    public Function1 andThen$mcDD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcDD$sp(this, g);
    }

    public Function1 andThen$mcFD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcFD$sp(this, g);
    }

    public Function1 andThen$mcID$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcID$sp(this, g);
    }

    public Function1 andThen$mcJD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcJD$sp(this, g);
    }

    public Function1 andThen$mcVD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcVD$sp(this, g);
    }

    public Function1 andThen$mcZF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcZF$sp(this, g);
    }

    public Function1 andThen$mcDF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcDF$sp(this, g);
    }

    public Function1 andThen$mcFF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcFF$sp(this, g);
    }

    public Function1 andThen$mcIF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcIF$sp(this, g);
    }

    public Function1 andThen$mcJF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcJF$sp(this, g);
    }

    public Function1 andThen$mcVF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcVF$sp(this, g);
    }

    public Function1 andThen$mcZI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcZI$sp(this, g);
    }

    public Function1 andThen$mcDI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcDI$sp(this, g);
    }

    public Function1 andThen$mcFI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcFI$sp(this, g);
    }

    public Function1 andThen$mcII$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcII$sp(this, g);
    }

    public Function1 andThen$mcJI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcJI$sp(this, g);
    }

    public Function1 andThen$mcVI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcVI$sp(this, g);
    }

    public Function1 andThen$mcZJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcZJ$sp(this, g);
    }

    public Function1 andThen$mcDJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcDJ$sp(this, g);
    }

    public Function1 andThen$mcFJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcFJ$sp(this, g);
    }

    public Function1 andThen$mcIJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcIJ$sp(this, g);
    }

    public Function1 andThen$mcJJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcJJ$sp(this, g);
    }

    public Function1 andThen$mcVJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcVJ$sp(this, g);
    }

    public String toString()
    {
        return scala.Function1.class.toString(this);
    }

    public int scala$util$MurmurHash$$h()
    {
        return scala$util$MurmurHash$$h;
    }

    public void scala$util$MurmurHash$$h_$eq(int x$1)
    {
        scala$util$MurmurHash$$h = x$1;
    }

    public int scala$util$MurmurHash$$c()
    {
        return scala$util$MurmurHash$$c;
    }

    public void scala$util$MurmurHash$$c_$eq(int x$1)
    {
        scala$util$MurmurHash$$c = x$1;
    }

    public int scala$util$MurmurHash$$k()
    {
        return scala$util$MurmurHash$$k;
    }

    public void scala$util$MurmurHash$$k_$eq(int x$1)
    {
        scala$util$MurmurHash$$k = x$1;
    }

    private boolean scala$util$MurmurHash$$hashed()
    {
        return scala$util$MurmurHash$$hashed;
    }

    public void scala$util$MurmurHash$$hashed_$eq(boolean x$1)
    {
        scala$util$MurmurHash$$hashed = x$1;
    }

    private int hashvalue()
    {
        return hashvalue;
    }

    private void hashvalue_$eq(int x$1)
    {
        hashvalue = x$1;
    }

    public void reset()
    {
        scala$util$MurmurHash$$h_$eq(MurmurHash$.MODULE$.startHash(seed));
        scala$util$MurmurHash$$c_$eq(0x95543787);
        scala$util$MurmurHash$$k_$eq(0x2ad7eb25);
        scala$util$MurmurHash$$hashed_$eq(false);
    }

    public void apply(Object t)
    {
        scala$util$MurmurHash$$h_$eq(MurmurHash$.MODULE$.extendHash(scala$util$MurmurHash$$h(), ScalaRunTime$.MODULE$.hash(t), scala$util$MurmurHash$$c(), scala$util$MurmurHash$$k()));
        scala$util$MurmurHash$$c_$eq(MurmurHash$.MODULE$.nextMagicA(scala$util$MurmurHash$$c()));
        scala$util$MurmurHash$$k_$eq(MurmurHash$.MODULE$.nextMagicB(scala$util$MurmurHash$$k()));
        scala$util$MurmurHash$$hashed_$eq(false);
    }

    public void append(int i)
    {
        scala$util$MurmurHash$$h_$eq(MurmurHash$.MODULE$.extendHash(scala$util$MurmurHash$$h(), i, scala$util$MurmurHash$$c(), scala$util$MurmurHash$$k()));
        scala$util$MurmurHash$$c_$eq(MurmurHash$.MODULE$.nextMagicA(scala$util$MurmurHash$$c()));
        scala$util$MurmurHash$$k_$eq(MurmurHash$.MODULE$.nextMagicB(scala$util$MurmurHash$$k()));
        scala$util$MurmurHash$$hashed_$eq(false);
    }

    public int hash()
    {
        if(!scala$util$MurmurHash$$hashed())
        {
            hashvalue_$eq(MurmurHash$.MODULE$.finalizeHash(scala$util$MurmurHash$$h()));
            scala$util$MurmurHash$$hashed_$eq(true);
        }
        return hashvalue();
    }

    public int hashCode()
    {
        return hash();
    }

    public void apply$mcD$sp(double t)
    {
        apply(BoxesRunTime.boxToDouble(t));
    }

    public void apply$mcF$sp(float t)
    {
        apply(BoxesRunTime.boxToFloat(t));
    }

    public void apply$mcI$sp(int t)
    {
        apply(BoxesRunTime.boxToInteger(t));
    }

    public void apply$mcJ$sp(long t)
    {
        apply(BoxesRunTime.boxToLong(t));
    }

    public volatile Object apply(Object v1)
    {
        apply(v1);
        return BoxedUnit.UNIT;
    }

    public MurmurHash(int seed)
    {
        this.seed = seed;
        super();
        scala.Function1.class.$init$(this);
        scala$util$MurmurHash$$h = MurmurHash$.MODULE$.startHash(seed);
        scala$util$MurmurHash$$c = 0x95543787;
        scala$util$MurmurHash$$k = 0x2ad7eb25;
        scala$util$MurmurHash$$hashed = false;
        hashvalue = scala$util$MurmurHash$$h();
    }

    private final int seed;
    private int scala$util$MurmurHash$$h;
    private int scala$util$MurmurHash$$c;
    private int scala$util$MurmurHash$$k;
    private boolean scala$util$MurmurHash$$hashed;
    private int hashvalue;

    // Unreferenced inner class scala/util/MurmurHash$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends scala.runtime.AbstractFunction1.mcII.sp
        implements Serializable
    {

        public final int apply(int magicA)
        {
            return MurmurHash$.MODULE$.nextMagicA(magicA);
        }

        public int apply$mcII$sp(int magicA)
        {
            return MurmurHash$.MODULE$.nextMagicA(magicA);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1)));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/MurmurHash$$anonfun$2

/* anonymous class */
    public static class .anonfun._cls2 extends scala.runtime.AbstractFunction1.mcII.sp
        implements Serializable
    {

        public final int apply(int magicB)
        {
            return MurmurHash$.MODULE$.nextMagicB(magicB);
        }

        public int apply$mcII$sp(int magicB)
        {
            return MurmurHash$.MODULE$.nextMagicB(magicB);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1)));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/MurmurHash$$anonfun$symmetricHash$1

/* anonymous class */
    public static class .anonfun.symmetricHash._cls1 extends AbstractFunction1
        implements Serializable
    {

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

}
