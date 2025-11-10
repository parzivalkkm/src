// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Array.scala

package scala;

import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.Seq$;
import scala.collection.TraversableOnce;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.Growable;
import scala.collection.immutable.Range;
import scala.collection.immutable.Range$;
import scala.collection.mutable.ArrayBuilder;
import scala.collection.mutable.ArrayBuilder$;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.Builder;
import scala.compat.Platform$;
import scala.math.Numeric;
import scala.reflect.ClassTag;
import scala.reflect.ClassTag$;
import scala.runtime.AbstractFunction1;
import scala.runtime.AbstractFunction2;
import scala.runtime.AbstractFunction3;
import scala.runtime.AbstractFunction4;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.IntRef;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala:
//            FallbackArrayBuilding, Serializable, Predef$, Function0, 
//            Function1, None$, Some, Option, 
//            Function2, Function3, Function4, Function5

public final class Array$ extends FallbackArrayBuilding
    implements Serializable
{

    public boolean[] emptyBooleanArray()
    {
        return emptyBooleanArray;
    }

    public byte[] emptyByteArray()
    {
        return emptyByteArray;
    }

    public char[] emptyCharArray()
    {
        return emptyCharArray;
    }

    public double[] emptyDoubleArray()
    {
        return emptyDoubleArray;
    }

    public float[] emptyFloatArray()
    {
        return emptyFloatArray;
    }

    public int[] emptyIntArray()
    {
        return emptyIntArray;
    }

    public long[] emptyLongArray()
    {
        return emptyLongArray;
    }

    public short[] emptyShortArray()
    {
        return emptyShortArray;
    }

    public Object[] emptyObjectArray()
    {
        return emptyObjectArray;
    }

    public CanBuildFrom canBuildFrom(ClassTag t)
    {
        return new CanBuildFrom(t) {

            public ArrayBuilder apply(Object from)
            {
                return ArrayBuilder$.MODULE$.make(t$1);
            }

            public ArrayBuilder apply()
            {
                return ArrayBuilder$.MODULE$.make(t$1);
            }

            public volatile Builder apply()
            {
                return apply();
            }

            public volatile Builder apply(Object from)
            {
                return apply(from);
            }

            private final ClassTag t$1;

            public 
            {
                this.t$1 = t$1;
                super();
            }
        }
;
    }

    public ArrayBuilder newBuilder(ClassTag t)
    {
        return ArrayBuilder$.MODULE$.make(t);
    }

    private void slowcopy(Object src, int srcPos, Object dest, int destPos, int length)
    {
        int i = srcPos;
        int j = destPos;
        for(int srcUntil = srcPos + length; i < srcUntil;)
        {
            ScalaRunTime$.MODULE$.array_update(dest, j, ScalaRunTime$.MODULE$.array_apply(src, i));
            i++;
            j++;
        }

    }

    public void copy(Object src, int srcPos, Object dest, int destPos, int length)
    {
        Class srcClass = src.getClass();
        if(srcClass.isArray() && dest.getClass().isAssignableFrom(srcClass))
        {
            Platform$ platform$ = Platform$.MODULE$;
            System.arraycopy(src, srcPos, dest, destPos, length);
        } else
        {
            slowcopy(src, srcPos, dest, destPos, length);
        }
    }

    public Object empty(ClassTag evidence$1)
    {
        return evidence$1.newArray(0);
    }

    public Object apply(Seq xs, ClassTag evidence$2)
    {
        Object array = evidence$2.newArray(xs.length());
        IntRef i = new IntRef(0);
        xs.iterator().foreach(new Serializable(array, i) {

            public final void apply(Object x)
            {
                ScalaRunTime$.MODULE$.array_update(array$1, i$1.elem, x);
                i$1.elem = i$1.elem + 1;
            }

            public final volatile Object apply(Object v1)
            {
                apply(v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final Object array$1;
            private final IntRef i$1;

            public 
            {
                this.array$1 = array$1;
                this.i$1 = i$1;
                super();
            }
        }
);
        return array;
    }

    public boolean[] apply(boolean x, Seq xs)
    {
        boolean array[] = new boolean[xs.length() + 1];
        array[0] = x;
        IntRef i = new IntRef(1);
        xs.iterator().foreach(new Serializable(array, i) {

            public final void apply(boolean x)
            {
                array$2[i$2.elem] = x;
                i$2.elem = i$2.elem + 1;
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToBoolean(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final boolean array$2[];
            private final IntRef i$2;

            public 
            {
                this.array$2 = array$2;
                this.i$2 = i$2;
                super();
            }
        }
);
        return array;
    }

    public byte[] apply(byte x, Seq xs)
    {
        byte array[] = new byte[xs.length() + 1];
        array[0] = x;
        IntRef i = new IntRef(1);
        xs.iterator().foreach(new Serializable(array, i) {

            public final void apply(byte x)
            {
                array$3[i$3.elem] = x;
                i$3.elem = i$3.elem + 1;
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToByte(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final byte array$3[];
            private final IntRef i$3;

            public 
            {
                this.array$3 = array$3;
                this.i$3 = i$3;
                super();
            }
        }
);
        return array;
    }

    public short[] apply(short x, Seq xs)
    {
        short array[] = new short[xs.length() + 1];
        array[0] = x;
        IntRef i = new IntRef(1);
        xs.iterator().foreach(new Serializable(array, i) {

            public final void apply(short x)
            {
                array$4[i$4.elem] = x;
                i$4.elem = i$4.elem + 1;
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToShort(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final short array$4[];
            private final IntRef i$4;

            public 
            {
                this.array$4 = array$4;
                this.i$4 = i$4;
                super();
            }
        }
);
        return array;
    }

    public char[] apply(char x, Seq xs)
    {
        char array[] = new char[xs.length() + 1];
        array[0] = x;
        IntRef i = new IntRef(1);
        xs.iterator().foreach(new Serializable(array, i) {

            public final void apply(char x)
            {
                array$5[i$5.elem] = x;
                i$5.elem = i$5.elem + 1;
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToChar(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final char array$5[];
            private final IntRef i$5;

            public 
            {
                this.array$5 = array$5;
                this.i$5 = i$5;
                super();
            }
        }
);
        return array;
    }

    public int[] apply(int x, Seq xs)
    {
        int array[] = new int[xs.length() + 1];
        array[0] = x;
        IntRef i = new IntRef(1);
        xs.iterator().foreach(new Serializable(array, i) {

            public final void apply(int x)
            {
                apply$mcVI$sp(x);
            }

            public void apply$mcVI$sp(int x)
            {
                array$6[i$6.elem] = x;
                i$6.elem = i$6.elem + 1;
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToInt(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final int array$6[];
            private final IntRef i$6;

            public 
            {
                this.array$6 = array$6;
                this.i$6 = i$6;
                super();
            }
        }
);
        return array;
    }

    public long[] apply(long x, Seq xs)
    {
        long array[] = new long[xs.length() + 1];
        array[0] = x;
        IntRef i = new IntRef(1);
        xs.iterator().foreach(new Serializable(array, i) {

            public final void apply(long x)
            {
                apply$mcVJ$sp(x);
            }

            public void apply$mcVJ$sp(long x)
            {
                array$7[i$7.elem] = x;
                i$7.elem = i$7.elem + 1;
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToLong(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final long array$7[];
            private final IntRef i$7;

            public 
            {
                this.array$7 = array$7;
                this.i$7 = i$7;
                super();
            }
        }
);
        return array;
    }

    public float[] apply(float x, Seq xs)
    {
        float array[] = new float[xs.length() + 1];
        array[0] = x;
        IntRef i = new IntRef(1);
        xs.iterator().foreach(new Serializable(array, i) {

            public final void apply(float x)
            {
                apply$mcVF$sp(x);
            }

            public void apply$mcVF$sp(float x)
            {
                array$8[i$8.elem] = x;
                i$8.elem = i$8.elem + 1;
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToFloat(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final float array$8[];
            private final IntRef i$8;

            public 
            {
                this.array$8 = array$8;
                this.i$8 = i$8;
                super();
            }
        }
);
        return array;
    }

    public double[] apply(double x, Seq xs)
    {
        double array[] = new double[xs.length() + 1];
        array[0] = x;
        IntRef i = new IntRef(1);
        xs.iterator().foreach(new Serializable(array, i) {

            public final void apply(double x)
            {
                apply$mcVD$sp(x);
            }

            public void apply$mcVD$sp(double x)
            {
                array$9[i$9.elem] = x;
                i$9.elem = i$9.elem + 1;
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToDouble(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final double array$9[];
            private final IntRef i$9;

            public 
            {
                this.array$9 = array$9;
                this.i$9 = i$9;
                super();
            }
        }
);
        return array;
    }

    public BoxedUnit[] apply(BoxedUnit x, Seq xs)
    {
        BoxedUnit array[] = new BoxedUnit[xs.length() + 1];
        array[0] = x;
        IntRef i = new IntRef(1);
        xs.iterator().foreach(new Serializable(array, i) {

            public final void apply(BoxedUnit x)
            {
                array$10[i$10.elem] = x;
                i$10.elem = i$10.elem + 1;
            }

            public final volatile Object apply(Object v1)
            {
                apply((BoxedUnit)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final BoxedUnit array$10[];
            private final IntRef i$10;

            public 
            {
                this.array$10 = array$10;
                this.i$10 = i$10;
                super();
            }
        }
);
        return array;
    }

    public Object ofDim(int n1, ClassTag evidence$3)
    {
        return evidence$3.newArray(n1);
    }

    public Object[] ofDim(int n1, int n2, ClassTag evidence$4)
    {
        Object arr[] = (Object[])ClassTag$.MODULE$.apply(ScalaRunTime$.MODULE$.arrayClass(evidence$4.runtimeClass())).newArray(n1);
        Predef$ predef$ = Predef$.MODULE$;
        Range$ range$ = Range$.MODULE$;
        Serializable serializable;
        Range range1;
        Range range2 = new Range(0, n1, 1);
        serializable = new Serializable(n2, evidence$4, arr) {

            public final void apply(int i)
            {
                apply$mcVI$sp(i);
            }

            public void apply$mcVI$sp(int i)
            {
                arr$1[i] = evidence$4$1.newArray(n2$1);
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToInt(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            public final int n2$1;
            public final ClassTag evidence$4$1;
            public final Object arr$1[];

            public 
            {
                this.n2$1 = n2$1;
                this.evidence$4$1 = evidence$4$1;
                this.arr$1 = arr$1;
                super();
            }
        }
;
        range1 = range2;
        if(range2.validateRangeBoundaries(serializable))
        {
            int i1 = range1.start();
            int terminal1 = range1.terminalElement();
            int step1 = range1.step();
            for(; i1 != terminal1; i1 += step1)
                arr[i1] = evidence$4.newArray(n2);

        }
        return arr;
    }

    public Object[][] ofDim(int n1, int n2, int n3, ClassTag evidence$5)
    {
        return (Object[][])tabulate(n1, new Serializable(n2, n3, evidence$5) {

            public final Object[] apply(int x$1)
            {
                return Array$.MODULE$.ofDim(n2$2, n3$1, evidence$5$1);
            }

            public final volatile Object apply(Object v1)
            {
                return ((Object) (apply(BoxesRunTime.unboxToInt(v1))));
            }

            public static final long serialVersionUID = 0L;
            private final int n2$2;
            private final int n3$1;
            private final ClassTag evidence$5$1;

            public 
            {
                this.n2$2 = n2$2;
                this.n3$1 = n3$1;
                this.evidence$5$1 = evidence$5$1;
                super();
            }
        }
, ClassTag$.MODULE$.apply(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(evidence$5.runtimeClass()))));
    }

    public Object[][][] ofDim(int n1, int n2, int n3, int n4, ClassTag evidence$6)
    {
        return (Object[][][])tabulate(n1, new Serializable(n2, n3, n4, evidence$6) {

            public final Object[][] apply(int x$2)
            {
                return Array$.MODULE$.ofDim(n2$8, n3$6, n4$4, evidence$6$1);
            }

            public final volatile Object apply(Object v1)
            {
                return ((Object) (apply(BoxesRunTime.unboxToInt(v1))));
            }

            public static final long serialVersionUID = 0L;
            private final int n2$8;
            private final int n3$6;
            private final int n4$4;
            private final ClassTag evidence$6$1;

            public 
            {
                this.n2$8 = n2$8;
                this.n3$6 = n3$6;
                this.n4$4 = n4$4;
                this.evidence$6$1 = evidence$6$1;
                super();
            }
        }
, ClassTag$.MODULE$.apply(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(evidence$6.runtimeClass())))));
    }

    public Object[][][][] ofDim(int n1, int n2, int n3, int n4, int n5, ClassTag evidence$7)
    {
        return (Object[][][][])tabulate(n1, new Serializable(n2, n3, n4, n5, evidence$7) {

            public final Object[][][] apply(int x$3)
            {
                return Array$.MODULE$.ofDim(n2$7, n3$5, n4$3, n5$2, evidence$7$1);
            }

            public final volatile Object apply(Object v1)
            {
                return ((Object) (apply(BoxesRunTime.unboxToInt(v1))));
            }

            public static final long serialVersionUID = 0L;
            private final int n2$7;
            private final int n3$5;
            private final int n4$3;
            private final int n5$2;
            private final ClassTag evidence$7$1;

            public 
            {
                this.n2$7 = n2$7;
                this.n3$5 = n3$5;
                this.n4$3 = n4$3;
                this.n5$2 = n5$2;
                this.evidence$7$1 = evidence$7$1;
                super();
            }
        }
, ClassTag$.MODULE$.apply(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(evidence$7.runtimeClass()))))));
    }

    public Object concat(Seq xss, ClassTag evidence$8)
    {
        ArrayBuilder b = newBuilder(evidence$8);
        b.sizeHint(BoxesRunTime.unboxToInt(((TraversableOnce)xss.map(new Serializable() {

            public final int apply(Object x$4)
            {
                return Predef$.MODULE$.genericArrayOps(x$4).size();
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToInteger(apply(v1));
            }

            public static final long serialVersionUID = 0L;

        }
, Seq$.MODULE$.canBuildFrom())).sum(scala.math.Numeric.IntIsIntegral..MODULE$)));
        xss.foreach(new Serializable(b) {

            public final ArrayBuilder apply(Object xs)
            {
                return (ArrayBuilder)b$1.$plus$plus$eq(Predef$.MODULE$.genericArrayOps(xs));
            }

            public final volatile Object apply(Object v1)
            {
                return apply(v1);
            }

            public static final long serialVersionUID = 0L;
            private final ArrayBuilder b$1;

            public 
            {
                this.b$1 = b$1;
                super();
            }
        }
);
        return b.result();
    }

    public Object fill(int n, Function0 elem, ClassTag evidence$9)
    {
        ArrayBuilder b = newBuilder(evidence$9);
        b.sizeHint(n);
        for(int i = 0; i < n; i++)
            b.$plus$eq(elem.apply());

        return b.result();
    }

    public Object[] fill(int n1, int n2, Function0 elem, ClassTag evidence$10)
    {
        return (Object[])tabulate(n1, new Serializable(n2, elem, evidence$10) {

            public final Object apply(int x$5)
            {
                return Array$.MODULE$.fill(n2$9, elem$1, evidence$10$1);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final int n2$9;
            private final Function0 elem$1;
            private final ClassTag evidence$10$1;

            public 
            {
                this.n2$9 = n2$9;
                this.elem$1 = elem$1;
                this.evidence$10$1 = evidence$10$1;
                super();
            }
        }
, ClassTag$.MODULE$.apply(ScalaRunTime$.MODULE$.arrayClass(evidence$10.runtimeClass())));
    }

    public Object[][] fill(int n1, int n2, int n3, Function0 elem, ClassTag evidence$11)
    {
        return (Object[][])tabulate(n1, new Serializable(n2, n3, elem, evidence$11) {

            public final Object[] apply(int x$6)
            {
                return Array$.MODULE$.fill(n2$12, n3$9, elem$4, evidence$11$1);
            }

            public final volatile Object apply(Object v1)
            {
                return ((Object) (apply(BoxesRunTime.unboxToInt(v1))));
            }

            public static final long serialVersionUID = 0L;
            private final int n2$12;
            private final int n3$9;
            private final Function0 elem$4;
            private final ClassTag evidence$11$1;

            public 
            {
                this.n2$12 = n2$12;
                this.n3$9 = n3$9;
                this.elem$4 = elem$4;
                this.evidence$11$1 = evidence$11$1;
                super();
            }
        }
, ClassTag$.MODULE$.apply(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(evidence$11.runtimeClass()))));
    }

    public Object[][][] fill(int n1, int n2, int n3, int n4, Function0 elem, ClassTag evidence$12)
    {
        return (Object[][][])tabulate(n1, new Serializable(n2, n3, n4, elem, evidence$12) {

            public final Object[][] apply(int x$7)
            {
                return Array$.MODULE$.fill(n2$11, n3$8, n4$6, elem$3, evidence$12$1);
            }

            public final volatile Object apply(Object v1)
            {
                return ((Object) (apply(BoxesRunTime.unboxToInt(v1))));
            }

            public static final long serialVersionUID = 0L;
            private final int n2$11;
            private final int n3$8;
            private final int n4$6;
            private final Function0 elem$3;
            private final ClassTag evidence$12$1;

            public 
            {
                this.n2$11 = n2$11;
                this.n3$8 = n3$8;
                this.n4$6 = n4$6;
                this.elem$3 = elem$3;
                this.evidence$12$1 = evidence$12$1;
                super();
            }
        }
, ClassTag$.MODULE$.apply(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(evidence$12.runtimeClass())))));
    }

    public Object[][][][] fill(int n1, int n2, int n3, int n4, int n5, Function0 elem, ClassTag evidence$13)
    {
        return (Object[][][][])tabulate(n1, new Serializable(n2, n3, n4, n5, elem, evidence$13) {

            public final Object[][][] apply(int x$8)
            {
                return Array$.MODULE$.fill(n2$10, n3$7, n4$5, n5$3, elem$2, evidence$13$1);
            }

            public final volatile Object apply(Object v1)
            {
                return ((Object) (apply(BoxesRunTime.unboxToInt(v1))));
            }

            public static final long serialVersionUID = 0L;
            private final int n2$10;
            private final int n3$7;
            private final int n4$5;
            private final int n5$3;
            private final Function0 elem$2;
            private final ClassTag evidence$13$1;

            public 
            {
                this.n2$10 = n2$10;
                this.n3$7 = n3$7;
                this.n4$5 = n4$5;
                this.n5$3 = n5$3;
                this.elem$2 = elem$2;
                this.evidence$13$1 = evidence$13$1;
                super();
            }
        }
, ClassTag$.MODULE$.apply(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(evidence$13.runtimeClass()))))));
    }

    public Object tabulate(int n, Function1 f, ClassTag evidence$14)
    {
        ArrayBuilder b = newBuilder(evidence$14);
        b.sizeHint(n);
        for(int i = 0; i < n; i++)
            b.$plus$eq(f.apply(BoxesRunTime.boxToInteger(i)));

        return b.result();
    }

    public Object[] tabulate(int n1, int n2, Function2 f, ClassTag evidence$15)
    {
        return (Object[])tabulate(n1, ((Function1) (new Serializable(n2, f, evidence$15) {

            public final Object apply(int i1)
            {
                return Array$.MODULE$.tabulate(n2$6, new Serializable(i1) {

                    public final Object apply(int x$9)
                    {
                        return $outer._fld4.apply(BoxesRunTime.boxToInteger(i1$1), BoxesRunTime.boxToInteger(x$9));
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    public static final long serialVersionUID = 0L;
                    private final anonfun.tabulate._cls1 $outer;
                    private final int i1$1;

                    public 
                    {
                        if(anonfun.tabulate._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anonfun.tabulate._cls1.this;
                            this.i1$1 = i1$1;
                            super();
                            return;
                        }
                    }
                }
, evidence$15$1);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final int n2$6;
            public final Function2 f$4;
            private final ClassTag evidence$15$1;

            public 
            {
                this.n2$6 = n2$6;
                this.f$4 = f$4;
                this.evidence$15$1 = evidence$15$1;
                super();
            }
        }
)), ClassTag$.MODULE$.apply(ScalaRunTime$.MODULE$.arrayClass(evidence$15.runtimeClass())));
    }

    public Object[][] tabulate(int n1, int n2, int n3, Function3 f, ClassTag evidence$16)
    {
        return (Object[][])tabulate(n1, ((Function1) (new Serializable(n2, n3, f, evidence$16) {

            public final Object[] apply(int i1)
            {
                return Array$.MODULE$.tabulate(n2$5, n3$4, new Serializable(i1) {

                    public final Object apply(int x$10, int x$11)
                    {
                        return $outer._fld3.apply(BoxesRunTime.boxToInteger(i1$2), BoxesRunTime.boxToInteger(x$10), BoxesRunTime.boxToInteger(x$11));
                    }

                    public final volatile Object apply(Object v1, Object v2)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1), BoxesRunTime.unboxToInt(v2));
                    }

                    public static final long serialVersionUID = 0L;
                    private final anonfun.tabulate._cls2 $outer;
                    private final int i1$2;

                    public 
                    {
                        if(anonfun.tabulate._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anonfun.tabulate._cls2.this;
                            this.i1$2 = i1$2;
                            super();
                            return;
                        }
                    }
                }
, evidence$16$1);
            }

            public final volatile Object apply(Object v1)
            {
                return ((Object) (apply(BoxesRunTime.unboxToInt(v1))));
            }

            public static final long serialVersionUID = 0L;
            private final int n2$5;
            private final int n3$4;
            public final Function3 f$3;
            private final ClassTag evidence$16$1;

            public 
            {
                this.n2$5 = n2$5;
                this.n3$4 = n3$4;
                this.f$3 = f$3;
                this.evidence$16$1 = evidence$16$1;
                super();
            }
        }
)), ClassTag$.MODULE$.apply(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(evidence$16.runtimeClass()))));
    }

    public Object[][][] tabulate(int n1, int n2, int n3, int n4, Function4 f, ClassTag evidence$17)
    {
        return (Object[][][])tabulate(n1, ((Function1) (new Serializable(n2, n3, n4, f, evidence$17) {

            public final Object[][] apply(int i1)
            {
                return Array$.MODULE$.tabulate(n2$4, n3$3, n4$2, new Serializable(i1) {

                    public final Object apply(int x$12, int x$13, int x$14)
                    {
                        return $outer._fld2.apply(BoxesRunTime.boxToInteger(i1$3), BoxesRunTime.boxToInteger(x$12), BoxesRunTime.boxToInteger(x$13), BoxesRunTime.boxToInteger(x$14));
                    }

                    public final volatile Object apply(Object v1, Object v2, Object v3)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1), BoxesRunTime.unboxToInt(v2), BoxesRunTime.unboxToInt(v3));
                    }

                    public static final long serialVersionUID = 0L;
                    private final anonfun.tabulate._cls3 $outer;
                    private final int i1$3;

                    public 
                    {
                        if(anonfun.tabulate._cls3.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anonfun.tabulate._cls3.this;
                            this.i1$3 = i1$3;
                            super();
                            return;
                        }
                    }
                }
, evidence$17$1);
            }

            public final volatile Object apply(Object v1)
            {
                return ((Object) (apply(BoxesRunTime.unboxToInt(v1))));
            }

            public static final long serialVersionUID = 0L;
            private final int n2$4;
            private final int n3$3;
            private final int n4$2;
            public final Function4 f$2;
            private final ClassTag evidence$17$1;

            public 
            {
                this.n2$4 = n2$4;
                this.n3$3 = n3$3;
                this.n4$2 = n4$2;
                this.f$2 = f$2;
                this.evidence$17$1 = evidence$17$1;
                super();
            }
        }
)), ClassTag$.MODULE$.apply(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(evidence$17.runtimeClass())))));
    }

    public Object[][][][] tabulate(int n1, int n2, int n3, int n4, int n5, Function5 f, ClassTag evidence$18)
    {
        return (Object[][][][])tabulate(n1, ((Function1) (new Serializable(n2, n3, n4, n5, f, evidence$18) {

            public final Object[][][] apply(int i1)
            {
                return Array$.MODULE$.tabulate(n2$3, n3$2, n4$1, n5$1, new Serializable(i1) {

                    public final Object apply(int x$15, int x$16, int x$17, int x$18)
                    {
                        return $outer._fld1.apply(BoxesRunTime.boxToInteger(i1$4), BoxesRunTime.boxToInteger(x$15), BoxesRunTime.boxToInteger(x$16), BoxesRunTime.boxToInteger(x$17), BoxesRunTime.boxToInteger(x$18));
                    }

                    public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1), BoxesRunTime.unboxToInt(v2), BoxesRunTime.unboxToInt(v3), BoxesRunTime.unboxToInt(v4));
                    }

                    public static final long serialVersionUID = 0L;
                    private final anonfun.tabulate._cls4 $outer;
                    private final int i1$4;

                    public 
                    {
                        if(anonfun.tabulate._cls4.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anonfun.tabulate._cls4.this;
                            this.i1$4 = i1$4;
                            super();
                            return;
                        }
                    }
                }
, evidence$18$1);
            }

            public final volatile Object apply(Object v1)
            {
                return ((Object) (apply(BoxesRunTime.unboxToInt(v1))));
            }

            public static final long serialVersionUID = 0L;
            private final int n2$3;
            private final int n3$2;
            private final int n4$1;
            private final int n5$1;
            public final Function5 f$1;
            private final ClassTag evidence$18$1;

            public 
            {
                this.n2$3 = n2$3;
                this.n3$2 = n3$2;
                this.n4$1 = n4$1;
                this.n5$1 = n5$1;
                this.f$1 = f$1;
                this.evidence$18$1 = evidence$18$1;
                super();
            }
        }
)), ClassTag$.MODULE$.apply(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(ScalaRunTime$.MODULE$.arrayClass(evidence$18.runtimeClass()))))));
    }

    public int[] range(int start, int end)
    {
        return range(start, end, 1);
    }

    public int[] range(int start, int end, int step)
    {
        if(step == 0)
            throw new IllegalArgumentException("zero step");
        ArrayBuilder b = newBuilder(ClassTag$.MODULE$.Int());
        b.sizeHint(Range$.MODULE$.count(start, end, step, false));
        int i = start;
        while(step >= 0 ? i >= end : end >= i) 
        {
            b.$plus$eq(BoxesRunTime.boxToInteger(i));
            i += step;
        }
        return (int[])b.result();
    }

    public Object iterate(Object start, int len, Function1 f, ClassTag evidence$19)
    {
        ArrayBuilder b = newBuilder(evidence$19);
        if(len > 0)
        {
            b.sizeHint(len);
            Object acc = start;
            int i = 1;
            b.$plus$eq(start);
            while(i < len) 
            {
                acc = f.apply(acc);
                i++;
                b.$plus$eq(acc);
            }
        }
        return b.result();
    }

    public Option unapplySeq(Object x)
    {
        return ((Option) (x != null ? new Some(Predef$.MODULE$.genericArrayOps(x).toIndexedSeq()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Array$()
    {
    }

    public static final Array$ MODULE$ = this;
    private final boolean emptyBooleanArray[] = new boolean[0];
    private final byte emptyByteArray[] = new byte[0];
    private final char emptyCharArray[] = new char[0];
    private final double emptyDoubleArray[] = new double[0];
    private final float emptyFloatArray[] = new float[0];
    private final int emptyIntArray[] = new int[0];
    private final long emptyLongArray[] = new long[0];
    private final short emptyShortArray[] = new short[0];
    private final Object emptyObjectArray[] = new Object[0];

    static 
    {
        new Array$();
    }
}
