// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Random.scala

package scala.util;

import java.util.Random;
import scala.Serializable;
import scala.collection.mutable.ArrayBuffer;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.util:
//            Random

public final class Random$ extends scala.util.Random
{

    public scala.util.Random javaRandomToRandom(Random r)
    {
        return new scala.util.Random(r);
    }

    private Random$()
    {
    }

    public static final Random$ MODULE$ = this;

    static 
    {
        new Random$();
    }

    // Unreferenced inner class scala/util/Random$$anonfun$shuffle$1

/* anonymous class */
    public class anonfun.shuffle._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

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
        public final scala.util.Random $outer;
        public final ArrayBuffer buf$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.buf$1 = buf$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/Random$$anonfun$nextString$1

/* anonymous class */
    public class anonfun.nextString._cls1 extends scala.runtime.AbstractFunction0.mcC.sp
        implements Serializable
    {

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
        public final scala.util.Random $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/Random$$anonfun$alphanumeric$1

/* anonymous class */
    public class anonfun.alphanumeric._cls1 extends scala.runtime.AbstractFunction0.mcC.sp
        implements Serializable
    {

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
        public final scala.util.Random $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/Random$$anonfun$alphanumeric$2

/* anonymous class */
    public class anonfun.alphanumeric._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(char c)
        {
            return $outer.scala$util$Random$$isAlphaNum$1(c);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
        }

        public static final long serialVersionUID = 0L;
        public final scala.util.Random $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }

}
