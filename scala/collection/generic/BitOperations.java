// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BitOperations.scala

package scala.collection.generic;

import scala.Predef$;
import scala.Serializable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.immutable.*;
import scala.runtime.*;

public final class BitOperations
{
    public static interface Int
    {

        public abstract boolean zero(int i, int j);

        public abstract int mask(int i, int j);

        public abstract boolean hasMatch(int i, int j, int k);

        public abstract boolean unsignedCompare(int i, int j);

        public abstract boolean shorter(int i, int j);

        public abstract int complement(int i);

        public abstract IndexedSeq bits(int i);

        public abstract String bitString(int i, String s);

        public abstract String bitString$default$2();

        public abstract int highestOneBit(int i);

        // Unreferenced inner class scala/collection/generic/BitOperations$Int$$anonfun$bits$1

/* anonymous class */
        public class .anonfun.bits._cls1 extends scala.runtime.AbstractFunction1.mcZI.sp
            implements Serializable
        {

            public final boolean apply(int i)
            {
                return apply$mcZI$sp(i);
            }

            public boolean apply$mcZI$sp(int i)
            {
                return (num$1 >>> i & 1) != 0;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToInt(v1)));
            }

            public static final long serialVersionUID = 0L;
            private final int num$1;

                public 
                {
                    this.num$1 = num$1;
                    super();
                }
        }


        // Unreferenced inner class scala/collection/generic/BitOperations$Int$$anonfun$bitString$1

/* anonymous class */
        public class .anonfun.bitString._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final String apply(boolean b)
            {
                return b ? "1" : "0";
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToBoolean(v1));
            }

            public static final long serialVersionUID = 0L;

        }

    }

    public static class Int.
        implements Int
    {

        public boolean zero(int i, int mask)
        {
            return Int.class.zero(this, i, mask);
        }

        public int mask(int i, int mask)
        {
            return Int.class.mask(this, i, mask);
        }

        public boolean hasMatch(int key, int prefix, int m)
        {
            return Int.class.hasMatch(this, key, prefix, m);
        }

        public boolean unsignedCompare(int i, int j)
        {
            return Int.class.unsignedCompare(this, i, j);
        }

        public boolean shorter(int m1, int m2)
        {
            return Int.class.shorter(this, m1, m2);
        }

        public int complement(int i)
        {
            return Int.class.complement(this, i);
        }

        public IndexedSeq bits(int num)
        {
            return Int.class.bits(this, num);
        }

        public String bitString(int num, String sep)
        {
            return Int.class.bitString(this, num, sep);
        }

        public int highestOneBit(int j)
        {
            return Int.class.highestOneBit(this, j);
        }

        public String bitString$default$2()
        {
            return Int.class.bitString.default._mth2(this);
        }

        public static final Int. MODULE$ = this;

        static 
        {
            new Int.();
        }

        public Int.()
        {
            Int.class..init.(this);
        }
    }

    public static interface Long
    {

        public abstract boolean zero(long l, long l1);

        public abstract long mask(long l, long l1);

        public abstract boolean hasMatch(long l, long l1, long l2);

        public abstract boolean unsignedCompare(long l, long l1);

        public abstract boolean shorter(long l, long l1);

        public abstract long complement(long l);

        public abstract IndexedSeq bits(long l);

        public abstract String bitString(long l, String s);

        public abstract String bitString$default$2();

        public abstract long highestOneBit(long l);

        // Unreferenced inner class scala/collection/generic/BitOperations$Long$$anonfun$bits$2

/* anonymous class */
        public class .anonfun.bits._cls2 extends scala.runtime.AbstractFunction1.mcZJ.sp
            implements Serializable
        {

            public final boolean apply(long i)
            {
                return apply$mcZJ$sp(i);
            }

            public boolean apply$mcZJ$sp(long i)
            {
                return (num$2 >>> (int)i & 1L) != 0L;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToLong(v1)));
            }

            public static final long serialVersionUID = 0L;
            private final long num$2;

                public 
                {
                    this.num$2 = num$2;
                    super();
                }
        }


        // Unreferenced inner class scala/collection/generic/BitOperations$Long$$anonfun$bitString$2

/* anonymous class */
        public class .anonfun.bitString._cls2 extends AbstractFunction1
            implements Serializable
        {

            public final String apply(boolean b)
            {
                return b ? "1" : "0";
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToBoolean(v1));
            }

            public static final long serialVersionUID = 0L;

        }

    }

    public static class Long.
        implements Long
    {

        public boolean zero(long i, long mask)
        {
            return Long.class.zero(this, i, mask);
        }

        public long mask(long i, long mask)
        {
            return Long.class.mask(this, i, mask);
        }

        public boolean hasMatch(long key, long prefix, long m)
        {
            return Long.class.hasMatch(this, key, prefix, m);
        }

        public boolean unsignedCompare(long i, long j)
        {
            return Long.class.unsignedCompare(this, i, j);
        }

        public boolean shorter(long m1, long m2)
        {
            return Long.class.shorter(this, m1, m2);
        }

        public long complement(long i)
        {
            return Long.class.complement(this, i);
        }

        public IndexedSeq bits(long num)
        {
            return Long.class.bits(this, num);
        }

        public String bitString(long num, String sep)
        {
            return Long.class.bitString(this, num, sep);
        }

        public long highestOneBit(long j)
        {
            return Long.class.highestOneBit(this, j);
        }

        public String bitString$default$2()
        {
            return Long.class.bitString.default._mth2(this);
        }

        public static final Long. MODULE$ = this;

        static 
        {
            new Long.();
        }

        public Long.()
        {
            Long.class..init.(this);
        }
    }

    public static abstract class Int.class
    {

        public static boolean zero(Int $this, int i, int mask)
        {
            return (i & mask) == 0;
        }

        public static int mask(Int $this, int i, int mask)
        {
            return i & ($this.complement(mask - 1) ^ mask);
        }

        public static boolean hasMatch(Int $this, int key, int prefix, int m)
        {
            return $this.mask(key, m) == prefix;
        }

        public static boolean unsignedCompare(Int $this, int i, int j)
        {
            return (i < j) ^ (i < 0) ^ (j < 0);
        }

        public static boolean shorter(Int $this, int m1, int m2)
        {
            return $this.unsignedCompare(m2, m1);
        }

        public static int complement(Int $this, int i)
        {
            return -1 ^ i;
        }

        public static IndexedSeq bits(Int $this, int num)
        {
            Predef$ predef$ = Predef$.MODULE$;
            return (IndexedSeq)RichInt$.MODULE$.to$extension0(31, 0).by(-1).map($this. new Serializable(num)         public class .anonfun.bits._cls1 extends scala.runtime.AbstractFunction1.mcZI.sp
            implements Serializable
        {

            public final boolean apply(int i)
            {
                return apply$mcZI$sp(i);
            }

            public boolean apply$mcZI$sp(int i)
            {
                return (num$1 >>> i & 1) != 0;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToInt(v1)));
            }

            public static final long serialVersionUID = 0L;
            private final int num$1;

                public 
                {
                    this.num$1 = num$1;
                    super();
                }
        }
, IndexedSeq$.MODULE$.canBuildFrom());
        }

        public static String bitString(Int $this, int num, String sep)
        {
            return ((TraversableOnce)$this.bits(num).map($this. new Serializable()         public class .anonfun.bitString._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final String apply(boolean b)
            {
                return b ? "1" : "0";
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToBoolean(v1));
            }

            public static final long serialVersionUID = 0L;

        }
, IndexedSeq$.MODULE$.canBuildFrom())).mkString(sep);
        }

        public static String bitString$default$2(Int $this)
        {
            return "";
        }

        public static int highestOneBit(Int $this, int j)
        {
            int i = j | j >> 1;
            i |= i >> 2;
            i |= i >> 4;
            i |= i >> 8;
            i |= i >> 16;
            return i - (i >>> 1);
        }

        public static void $init$(Int int1)
        {
        }
    }

    public static abstract class Long.class
    {

        public static boolean zero(Long $this, long i, long mask)
        {
            return (i & mask) == 0L;
        }

        public static long mask(Long $this, long i, long mask)
        {
            return i & ($this.complement(mask - 1L) ^ mask);
        }

        public static boolean hasMatch(Long $this, long key, long prefix, long m)
        {
            return $this.mask(key, m) == prefix;
        }

        public static boolean unsignedCompare(Long $this, long i, long j)
        {
            return (i < j) ^ (i < 0L) ^ (j < 0L);
        }

        public static boolean shorter(Long $this, long m1, long m2)
        {
            return $this.unsignedCompare(m2, m1);
        }

        public static long complement(Long $this, long i)
        {
            return -1L ^ i;
        }

        public static IndexedSeq bits(Long $this, long num)
        {
            Predef$ predef$ = Predef$.MODULE$;
            return (IndexedSeq)(new RichLong(63L)).to(BoxesRunTime.boxToLong(0L)).by(BoxesRunTime.boxToLong(-1L)).map($this. new Serializable(num)         public class .anonfun.bits._cls2 extends scala.runtime.AbstractFunction1.mcZJ.sp
            implements Serializable
        {

            public final boolean apply(long i)
            {
                return apply$mcZJ$sp(i);
            }

            public boolean apply$mcZJ$sp(long i)
            {
                return (num$2 >>> (int)i & 1L) != 0L;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToLong(v1)));
            }

            public static final long serialVersionUID = 0L;
            private final long num$2;

                public 
                {
                    this.num$2 = num$2;
                    super();
                }
        }
, IndexedSeq$.MODULE$.canBuildFrom());
        }

        public static String bitString(Long $this, long num, String sep)
        {
            return ((TraversableOnce)$this.bits(num).map($this. new Serializable()         public class .anonfun.bitString._cls2 extends AbstractFunction1
            implements Serializable
        {

            public final String apply(boolean b)
            {
                return b ? "1" : "0";
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToBoolean(v1));
            }

            public static final long serialVersionUID = 0L;

        }
, IndexedSeq$.MODULE$.canBuildFrom())).mkString(sep);
        }

        public static String bitString$default$2(Long $this)
        {
            return "";
        }

        public static long highestOneBit(Long $this, long j)
        {
            long i = j | j >> 1;
            i |= i >> 2;
            i |= i >> 4;
            i |= i >> 8;
            i |= i >> 16;
            i |= i >> 32;
            return i - (i >>> 1);
        }

        public static void $init$(Long long1)
        {
        }
    }

}
