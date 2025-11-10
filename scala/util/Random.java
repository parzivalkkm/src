// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Random.scala

package scala.util;

import scala.Predef$;
import scala.Serializable;
import scala.collection.IterableLike;
import scala.collection.SeqLike;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenTraversableFactory;
import scala.collection.immutable.List$;
import scala.collection.immutable.Range;
import scala.collection.immutable.Range$;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Stream$;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.Builder;
import scala.collection.mutable.ResizableArray;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.util:
//            Random$

public class Random
{

    public static Random javaRandomToRandom(java.util.Random random)
    {
        return Random$.MODULE$.javaRandomToRandom(random);
    }

    public java.util.Random self()
    {
        return self;
    }

    public boolean nextBoolean()
    {
        return self().nextBoolean();
    }

    public void nextBytes(byte bytes[])
    {
        self().nextBytes(bytes);
    }

    public double nextDouble()
    {
        return self().nextDouble();
    }

    public float nextFloat()
    {
        return self().nextFloat();
    }

    public double nextGaussian()
    {
        return self().nextGaussian();
    }

    public int nextInt()
    {
        return self().nextInt();
    }

    public int nextInt(int n)
    {
        return self().nextInt(n);
    }

    public long nextLong()
    {
        return self().nextLong();
    }

    public String nextString(int length)
    {
        return ((TraversableOnce)List$.MODULE$.fill(length, new Serializable() {

            public final char apply()
            {
                return $outer.scala$util$Random$$safeChar$1();
            }

            public char apply$mcC$sp()
            {
                return $outer.scala$util$Random$$safeChar$1();
            }

            public final volatile Object apply()
            {
                return BoxesRunTime.boxToCharacter(apply());
            }

            public static final long serialVersionUID = 0L;
            public final Random $outer;

            public 
            {
                if(Random.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Random.this;
                    super();
                    return;
                }
            }
        }
)).mkString();
    }

    public char nextPrintableChar()
    {
        return (char)(self().nextInt(127 - 33) + 33);
    }

    public void setSeed(long seed)
    {
        self().setSeed(seed);
    }

    public TraversableOnce shuffle(TraversableOnce xs, CanBuildFrom bf)
    {
        ArrayBuffer buf = (new ArrayBuffer()).$plus$plus$eq(xs);
        int i = buf.length();
        Predef$ predef$ = Predef$.MODULE$;
        Range$ range$ = Range$.MODULE$;
        Serializable serializable;
        Range range;
        Range range1 = (new scala.collection.immutable.Range.Inclusive(i, 2, 1)).by(-1);
        serializable = new Serializable(buf) {

            public final void apply(int n)
            {
                apply$mcVI$sp(n);
            }

            public void apply$mcVI$sp(int n)
            {
                int k = $outer.nextInt(n);
                $outer.scala$util$Random$$swap$1(n - 1, k, buf$1);
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToInt(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            public final Random $outer;
            public final ArrayBuffer buf$1;

            public 
            {
                if(Random.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Random.this;
                    this.buf$1 = buf$1;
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
                int k1 = nextInt(i1);
                scala$util$Random$$swap$1(i1 - 1, k1, buf);
            }

        }
        return (TraversableOnce)((Builder)bf.apply(xs).$plus$plus$eq(buf)).result();
    }

    public Stream alphanumeric()
    {
        Serializable serializable1;
        Stream rest1;
        Serializable serializable = new Serializable() {

            public final char apply()
            {
                return $outer.nextPrintableChar();
            }

            public char apply$mcC$sp()
            {
                return $outer.nextPrintableChar();
            }

            public final volatile Object apply()
            {
                return BoxesRunTime.boxToCharacter(apply());
            }

            public static final long serialVersionUID = 0L;
            public final Random $outer;

            public 
            {
                if(Random.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Random.this;
                    super();
                    return;
                }
            }
        }
;
        Stream$ stream$ = Stream$.MODULE$;
        scala.collection.immutable.Stream..anonfun.continually._cls1 _lcls1 = new scala.collection.immutable.Stream..anonfun.continually._cls1(serializable);
        Character character = BoxesRunTime.boxToCharacter(nextPrintableChar());
        scala.collection.immutable.Stream.cons. 1 = scala.collection.immutable.Stream.cons..MODULE$;
        serializable1 = new Serializable() {

            public final boolean apply(char c)
            {
                return $outer.scala$util$Random$$isAlphaNum$1(c);
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
            }

            public static final long serialVersionUID = 0L;
            public final Random $outer;

            public 
            {
                if(Random.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Random.this;
                    super();
                    return;
                }
            }
        }
;
        rest1 = new scala.collection.immutable.Stream.Cons(character, _lcls1);
_L8:
        if(rest1.isEmpty()) goto _L2; else goto _L1
_L1:
        char c = BoxesRunTime.unboxToChar(rest1.head());
        if(!scala$util$Random$$isAlphaNum$1(c)) goto _L3; else goto _L2
_L2:
        if(!rest1.nonEmpty()) goto _L5; else goto _L4
_L4:
        Object obj;
        scala.collection.immutable.Stream..anonfun.filteredTail._cls1 _lcls1_1;
        Stream$ stream$1 = Stream$.MODULE$;
        _lcls1_1 = new scala.collection.immutable.Stream..anonfun.filteredTail._cls1(rest1, serializable1);
        obj = rest1.head();
        scala.collection.immutable.Stream.cons. 2 = scala.collection.immutable.Stream.cons..MODULE$;
        new scala.collection.immutable.Stream.Cons(obj, _lcls1_1);
          goto _L6
_L5:
        scala.collection.immutable.Stream.Empty..MODULE$;
_L6:
        return;
_L3:
        rest1 = (Stream)rest1.tail();
        if(true) goto _L8; else goto _L7
_L7:
    }

    public final char scala$util$Random$$safeChar$1()
    {
        int res = nextInt(55296 - 1) + 1;
        return (char)res;
    }

    public final void scala$util$Random$$swap$1(int i1, int i2, ArrayBuffer buf$1)
    {
        Object tmp = buf$1.apply(i1);
        buf$1.update(i1, buf$1.apply(i2));
        buf$1.update(i2, tmp);
    }

    public final boolean scala$util$Random$$isAlphaNum$1(char c)
    {
        return c >= 'A' && c <= 'Z' || c >= 'a' && c <= 'z' || c >= '0' && c <= '9';
    }

    public Random(java.util.Random self)
    {
        this.self = self;
        super();
    }

    public Random(long seed)
    {
        this(new java.util.Random(seed));
    }

    public Random(int seed)
    {
        this(seed);
    }

    public Random()
    {
        this(new java.util.Random());
    }

    private final java.util.Random self;
}
